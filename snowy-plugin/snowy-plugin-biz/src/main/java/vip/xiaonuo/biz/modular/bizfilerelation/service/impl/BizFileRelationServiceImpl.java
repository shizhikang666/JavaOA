/*
 * Copyright [2022] [https://www.xiaonuo.vip]
 *
 * Snowy采用APACHE LICENSE 2.0开源协议，您在使用过程中，需要注意以下几点：
 *
 * 1.请不要删除和修改根目录下的LICENSE文件。
 * 2.请不要删除和修改Snowy源码头部的版权声明。
 * 3.本项目代码可免费商业使用，商业使用请保留源码和相关描述文件的项目出处，作者声明等。
 * 4.分发源码时候，请注明软件出处 https://www.xiaonuo.vip
 * 5.不可二次分发开源参与同类竞品，如有想法可联系团队xiaonuobase@qq.com商议合作。
 * 6.若您的项目无法满足以上几点，需要更多功能代码，获取Snowy商业授权许可，请在官网购买授权，地址为 https://www.xiaonuo.vip
 */
package vip.xiaonuo.biz.modular.bizfilerelation.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.bizfilerelation.entity.BizFile;
import vip.xiaonuo.biz.modular.bizfilerelation.enums.BizFileRelationEnum;
import vip.xiaonuo.biz.modular.bizfilerelation.param.*;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.bizfilerelation.entity.BizFileRelation;
import vip.xiaonuo.biz.modular.bizfilerelation.mapper.BizFileRelationMapper;
import vip.xiaonuo.biz.modular.bizfilerelation.service.BizFileRelationService;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 业务文件关系Service接口实现类
 *
 * @author 李治磊
 * @date  2024/09/02 16:59
 **/
@Service
public class BizFileRelationServiceImpl extends ServiceImpl<BizFileRelationMapper, BizFileRelation> implements BizFileRelationService {


    @Resource
    BizFileServiceImpl bizFileService;
    @Override
    public Page<BizFileRelation> page(BizFileRelationPageParam bizFileRelationPageParam) {
        QueryWrapper<BizFileRelation> queryWrapper = new QueryWrapper<BizFileRelation>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizFileRelationPageParam.getObjectId())) {
            queryWrapper.lambda().eq(BizFileRelation::getObjectId, bizFileRelationPageParam.getObjectId());
        }
        if(ObjectUtil.isNotEmpty(bizFileRelationPageParam.getTargetId())) {
            queryWrapper.lambda().eq(BizFileRelation::getTargetId, bizFileRelationPageParam.getTargetId());
        }
        if(ObjectUtil.isNotEmpty(bizFileRelationPageParam.getCategory())) {
            queryWrapper.lambda().eq(BizFileRelation::getCategory, bizFileRelationPageParam.getCategory());
        }
        if(ObjectUtil.isNotEmpty(bizFileRelationPageParam.getFileName())) {
            queryWrapper.lambda().like(BizFileRelation::getFileName, bizFileRelationPageParam.getFileName());
        }
        if(ObjectUtil.isNotEmpty(bizFileRelationPageParam.getStartCreateTime()) && ObjectUtil.isNotEmpty(bizFileRelationPageParam.getEndCreateTime())) {
            queryWrapper.lambda().between(BizFileRelation::getCreateTime, bizFileRelationPageParam.getStartCreateTime(), bizFileRelationPageParam.getEndCreateTime());
        }
        if(ObjectUtil.isAllNotEmpty(bizFileRelationPageParam.getSortField(), bizFileRelationPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizFileRelationPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizFileRelationPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizFileRelationPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizFileRelation::getId);
        }

        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public List<BizFileRelation> list(BizFileRelationListParam param) {
        QueryWrapper<BizFileRelation> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BizFileRelation::getObjectId,param.getObjectId());
        queryWrapper.lambda().eq(BizFileRelation::getCategory,param.getCategory());
        return this.list(queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizFileRelationAddParam bizFileRelationAddParam) {
        BizFileRelationEnum.validate(bizFileRelationAddParam.getCategory());
        BizFile file =  bizFileService.queryEntry(bizFileRelationAddParam.getTargetId());
        BizFileRelation bizFileRelation = BeanUtil.toBean(bizFileRelationAddParam, BizFileRelation.class);
        bizFileRelation.setFileName(file.getName());
        this.save(bizFileRelation);

    }

    @Transactional
    @Override
    public void addBath(List<BizFileRelationAddParam> list) {

      List<BizFileRelation> fileRelations = list.stream().map(v->{
           // BizFileRelationEnum.validate(v.getCategory());
          return BeanUtil.toBean(v, BizFileRelation.class);
        }).collect(Collectors.toList());
      this.saveBatch(fileRelations);

    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizFileRelationEditParam bizFileRelationEditParam) {
        BizFileRelation bizFileRelation = this.queryEntity(bizFileRelationEditParam.getId());
        BeanUtil.copyProperties(bizFileRelationEditParam, bizFileRelation);
        this.updateById(bizFileRelation);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizFileRelationIdParam> bizFileRelationIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizFileRelationIdParamList, BizFileRelationIdParam::getId));
    }

    @Override
    public BizFileRelation detail(BizFileRelationIdParam bizFileRelationIdParam) {
        return this.queryEntity(bizFileRelationIdParam.getId());
    }

    @Override
    public BizFileRelation queryEntity(String id) {
        BizFileRelation bizFileRelation = this.getById(id);
        if(ObjectUtil.isEmpty(bizFileRelation)) {
            throw new CommonException("业务文件关系不存在，id值为：{}", id);
        }
        return bizFileRelation;
    }
}
