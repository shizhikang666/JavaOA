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
package vip.xiaonuo.biz.modular.ccrecords.service.impl;

import cn.dev33.satoken.stp.StpUtil;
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
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.ccrecords.entity.BizCcRecords;
import vip.xiaonuo.biz.modular.ccrecords.mapper.BizCcRecordsMapper;
import vip.xiaonuo.biz.modular.ccrecords.param.BizCcRecordsAddParam;
import vip.xiaonuo.biz.modular.ccrecords.param.BizCcRecordsEditParam;
import vip.xiaonuo.biz.modular.ccrecords.param.BizCcRecordsIdParam;
import vip.xiaonuo.biz.modular.ccrecords.param.BizCcRecordsPageParam;
import vip.xiaonuo.biz.modular.ccrecords.service.BizCcRecordsService;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 抄送记录表Service接口实现类
 *
 * @author 李治磊
 * @date  2024/08/12 11:08
 **/
@Service
public class BizCcRecordsServiceImpl extends ServiceImpl<BizCcRecordsMapper, BizCcRecords> implements BizCcRecordsService {



    @Resource
    BizUserService bizUserService;

    @Override
    public Page<BizCcRecords> page(BizCcRecordsPageParam bizCcRecordsPageParam) {
        QueryWrapper<BizCcRecords> queryWrapper = new QueryWrapper<BizCcRecords>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizCcRecordsPageParam.getTitle())) {
            queryWrapper.lambda().like(BizCcRecords::getTitle, bizCcRecordsPageParam.getTitle());
        }
        if(ObjectUtil.isNotEmpty(bizCcRecordsPageParam.getProcessId())) {
            queryWrapper.lambda().eq(BizCcRecords::getProcessId, bizCcRecordsPageParam.getProcessId());
        }
        if(ObjectUtil.isNotEmpty(bizCcRecordsPageParam.getPromoterId())) {
            queryWrapper.lambda().eq(BizCcRecords::getPromoterId, bizCcRecordsPageParam.getPromoterId());
        }
        if(ObjectUtil.isNotEmpty(bizCcRecordsPageParam.getInstanceId())) {
            queryWrapper.lambda().eq(BizCcRecords::getInstanceId, bizCcRecordsPageParam.getInstanceId());
        }
        if(ObjectUtil.isNotEmpty(bizCcRecordsPageParam.getCategory())) {
            queryWrapper.lambda().eq(BizCcRecords::getCategory, bizCcRecordsPageParam.getCategory());
        }
        if(ObjectUtil.isNotEmpty(bizCcRecordsPageParam.getStartCreateTime()) && ObjectUtil.isNotEmpty(bizCcRecordsPageParam.getEndCreateTime())) {
            queryWrapper.lambda().between(BizCcRecords::getCreateTime, bizCcRecordsPageParam.getStartCreateTime(), bizCcRecordsPageParam.getEndCreateTime());
        }
        if(ObjectUtil.isAllNotEmpty(bizCcRecordsPageParam.getSortField(), bizCcRecordsPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizCcRecordsPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizCcRecordsPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizCcRecordsPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizCcRecords::getId);
        }


        queryWrapper.lambda().eq(BizCcRecords::getUser, StpUtil.getLoginId());



        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public void batchCcRecords(List<BizCcRecordsAddParam> bizCcRecordsAddParamList) {

        if(ObjectUtil.isEmpty(bizCcRecordsAddParamList)){
            return;
        }
        List users =bizUserService.listByIds( bizCcRecordsAddParamList.stream().map(BizCcRecordsAddParam::getUser).toList());
        if(users.size()<bizCcRecordsAddParamList.size()){
            throw  new CommonException("抄送用户数量异常");
        }
        List<BizCcRecords> ccRecords =     bizCcRecordsAddParamList.stream().map(v-> BeanUtil.copyProperties(v,BizCcRecords.class )).toList();
        this.saveBatch(ccRecords);




    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizCcRecordsAddParam bizCcRecordsAddParam) {
        BizCcRecords bizCcRecords = BeanUtil.toBean(bizCcRecordsAddParam, BizCcRecords.class);
        this.save(bizCcRecords);
    }

    @Transactional(rollbackFor = Exception.class)

    public void edit(BizCcRecordsEditParam bizCcRecordsEditParam) {
        BizCcRecords bizCcRecords = this.queryEntity(bizCcRecordsEditParam.getId());
        BeanUtil.copyProperties(bizCcRecordsEditParam, bizCcRecords);
        this.updateById(bizCcRecords);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizCcRecordsIdParam> bizCcRecordsIdParamList) {

        QueryWrapper<BizCcRecords> queryWrapper = new QueryWrapper<BizCcRecords>().checkSqlInjection();
        queryWrapper.lambda().in(BizCcRecords::getId,bizCcRecordsIdParamList.stream().map(BizCcRecordsIdParam::getId).
                collect(Collectors.toList())).eq(BizCcRecords::getUser,StpUtil.getLoginId());
        // 执行删除
       this.remove(queryWrapper);
    }

    @Override
    public BizCcRecords detail(BizCcRecordsIdParam bizCcRecordsIdParam) {
        return this.queryEntity(bizCcRecordsIdParam.getId());
    }

    @Override
    public BizCcRecords queryEntity(String id) {
        BizCcRecords bizCcRecords = this.getById(id);

        if(ObjectUtil.isEmpty(bizCcRecords)) {
            throw new CommonException("抄送记录表不存在，id值为：{}", id);
        }
        return bizCcRecords;
    }
}
