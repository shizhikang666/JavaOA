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
package vip.xiaonuo.biz.modular.saleprojectproductinfo.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.saleprojectproductinfo.entity.BizSaleProjectProductInfo;
import vip.xiaonuo.biz.modular.saleprojectproductinfo.mapper.BizSaleProjectProductInfoMapper;
import vip.xiaonuo.biz.modular.saleprojectproductinfo.param.BizSaleProjectProductInfoAddParam;
import vip.xiaonuo.biz.modular.saleprojectproductinfo.param.BizSaleProjectProductInfoEditParam;
import vip.xiaonuo.biz.modular.saleprojectproductinfo.param.BizSaleProjectProductInfoIdParam;
import vip.xiaonuo.biz.modular.saleprojectproductinfo.param.BizSaleProjectProductInfoPageParam;
import vip.xiaonuo.biz.modular.saleprojectproductinfo.service.BizSaleProjectProductInfoService;

import java.util.List;

/**
 * 软件打包表Service接口实现类
 *
 * @author 李治磊
 * @date  2025/01/22 11:02
 **/
@Service
public class BizSaleProjectProductInfoServiceImpl extends ServiceImpl<BizSaleProjectProductInfoMapper, BizSaleProjectProductInfo> implements BizSaleProjectProductInfoService {


    @Override
    public Page<BizSaleProjectProductInfo> page(BizSaleProjectProductInfoPageParam bizSaleProjectProductInfoPageParam) {
        QueryWrapper<BizSaleProjectProductInfo> queryWrapper = new QueryWrapper<BizSaleProjectProductInfo>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizSaleProjectProductInfoPageParam.getSortField(), bizSaleProjectProductInfoPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizSaleProjectProductInfoPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizSaleProjectProductInfoPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizSaleProjectProductInfoPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizSaleProjectProductInfo::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public List<BizSaleProjectProductInfo> list(BizSaleProjectProductInfoPageParam bizSaleProjectProductInfoPageParam) {

        QueryWrapper<BizSaleProjectProductInfo> queryWrapper = new QueryWrapper<BizSaleProjectProductInfo>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizSaleProjectProductInfoPageParam.getSortField(), bizSaleProjectProductInfoPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizSaleProjectProductInfoPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizSaleProjectProductInfoPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizSaleProjectProductInfoPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizSaleProjectProductInfo::getId);
        }

        if(ObjectUtil.isNotEmpty(bizSaleProjectProductInfoPageParam.getTargetIds())){
            queryWrapper.lambda().in(BizSaleProjectProductInfo::getTargetId,bizSaleProjectProductInfoPageParam.getTargetIds());
        }

        return this.list(queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizSaleProjectProductInfoAddParam bizSaleProjectProductInfoAddParam) {
        BizSaleProjectProductInfo bizSaleProjectProductInfo = BeanUtil.toBean(bizSaleProjectProductInfoAddParam, BizSaleProjectProductInfo.class);
        this.save(bizSaleProjectProductInfo);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizSaleProjectProductInfoEditParam bizSaleProjectProductInfoEditParam) {
        BizSaleProjectProductInfo bizSaleProjectProductInfo = this.queryEntity(bizSaleProjectProductInfoEditParam.getId());
        BeanUtil.copyProperties(bizSaleProjectProductInfoEditParam, bizSaleProjectProductInfo);
        this.updateById(bizSaleProjectProductInfo);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizSaleProjectProductInfoIdParam> bizSaleProjectProductInfoIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizSaleProjectProductInfoIdParamList, BizSaleProjectProductInfoIdParam::getId));
    }

    @Override
    public BizSaleProjectProductInfo detail(BizSaleProjectProductInfoIdParam bizSaleProjectProductInfoIdParam) {
        return this.queryEntity(bizSaleProjectProductInfoIdParam.getId());
    }

    @Override
    public BizSaleProjectProductInfo queryEntity(String id) {
        BizSaleProjectProductInfo bizSaleProjectProductInfo = this.getById(id);
        if(ObjectUtil.isEmpty(bizSaleProjectProductInfo)) {
            throw new CommonException("软件打包表不存在，id值为：{}", id);
        }
        return bizSaleProjectProductInfo;
    }
}
