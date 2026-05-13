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
package vip.xiaonuo.biz.modular.bizleaveapplication.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.JAXBUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.yulichang.base.MPJBaseServiceImpl;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.core.enums.BizDataTypeEnum;
import vip.xiaonuo.biz.modular.org.entity.BizOrg;
import vip.xiaonuo.biz.modular.org.service.BizOrgService;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.listener.CommonDataChangeEventCenter;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.bizleaveapplication.entity.BizLeaveApplication;
import vip.xiaonuo.biz.modular.bizleaveapplication.mapper.BizLeaveApplicationMapper;
import vip.xiaonuo.biz.modular.bizleaveapplication.param.BizLeaveApplicationAddParam;
import vip.xiaonuo.biz.modular.bizleaveapplication.param.BizLeaveApplicationEditParam;
import vip.xiaonuo.biz.modular.bizleaveapplication.param.BizLeaveApplicationIdParam;
import vip.xiaonuo.biz.modular.bizleaveapplication.param.BizLeaveApplicationPageParam;
import vip.xiaonuo.biz.modular.bizleaveapplication.service.BizLeaveApplicationService;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 请假出差单Service接口实现类
 *
 * @author 李治磊
 * @date  2024/10/30 16:38
 **/
@Validated
@Service
public class BizLeaveApplicationServiceImpl extends MPJBaseServiceImpl<BizLeaveApplicationMapper, BizLeaveApplication> implements BizLeaveApplicationService {



    @Resource
    BizOrgService bizOrgService;

    @Override
    public Page<BizLeaveApplication> page(BizLeaveApplicationPageParam bizLeaveApplicationPageParam) {

        MPJLambdaWrapper<BizLeaveApplication> queryWrapper = new MPJLambdaWrapper<BizLeaveApplication>().checkSqlInjection()
                .selectAll(BizLeaveApplication.class)//查询user表全部字段
                .select(BizUser::getOrgId,BizUser::getName)
                .leftJoin(BizUser.class, BizUser::getId, BizLeaveApplication::getUserId);
        if(ObjectUtil.isNotEmpty(StpLoginUserUtil.getLoginUserDataScope())){
            queryWrapper.in(BizUser::getOrgId,StpLoginUserUtil.getLoginUserDataScope());
        }else {
            queryWrapper.eq(BizLeaveApplication::getUserId, StpUtil.getLoginId());
        }

        if(ObjectUtil.isNotEmpty(bizLeaveApplicationPageParam.getOrgId())){
           List<String> ids= bizOrgService.getChildListById( bizOrgService.getAllOrgList(),bizLeaveApplicationPageParam.getOrgId(),true).stream().map(BizOrg::getId).collect(Collectors.toList());
           if(ObjectUtil.isNotEmpty(ids)){
               queryWrapper.in(BizUser::getOrgId,ids);
           }else {
               return  CommonPageRequest.defaultPage();
           }


        }


        if (ObjectUtil.isNotEmpty(bizLeaveApplicationPageParam.getName())){
            queryWrapper.like(BizUser::getName,bizLeaveApplicationPageParam.getName());
        }

        if(ObjectUtil.isNotEmpty(bizLeaveApplicationPageParam.getCategory())) {
            queryWrapper.in(BizLeaveApplication::getCategory, bizLeaveApplicationPageParam.getCategory());
        }
        if(ObjectUtil.isNotEmpty(bizLeaveApplicationPageParam.getAmount())) {
            queryWrapper.like(BizLeaveApplication::getAmount, bizLeaveApplicationPageParam.getAmount());
        }
        if(ObjectUtil.isNotEmpty(bizLeaveApplicationPageParam.getRemark())) {
            queryWrapper.like(BizLeaveApplication::getRemark, bizLeaveApplicationPageParam.getRemark());
        }
        if(ObjectUtil.isNotEmpty(bizLeaveApplicationPageParam.getStartStartTime()) && ObjectUtil.isNotEmpty(bizLeaveApplicationPageParam.getEndStartTime())) {
            queryWrapper.between(BizLeaveApplication::getStartTime, bizLeaveApplicationPageParam.getStartStartTime(), bizLeaveApplicationPageParam.getEndStartTime());
        }
        if(ObjectUtil.isNotEmpty(bizLeaveApplicationPageParam.getStartEndTime()) && ObjectUtil.isNotEmpty(bizLeaveApplicationPageParam.getEndEndTime())) {
            queryWrapper.between(BizLeaveApplication::getEndTime, bizLeaveApplicationPageParam.getStartEndTime(), bizLeaveApplicationPageParam.getEndEndTime());
        }
        if(ObjectUtil.isAllNotEmpty(bizLeaveApplicationPageParam.getSortField(), bizLeaveApplicationPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizLeaveApplicationPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizLeaveApplicationPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizLeaveApplicationPageParam.getSortField()));
        } else {
            queryWrapper.orderByAsc(BizLeaveApplication::getId);
        }

        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public Page<BizLeaveApplication> myPage(BizLeaveApplicationPageParam bizLeaveApplicationPageParam) {
        MPJLambdaWrapper<BizLeaveApplication> queryWrapper = new MPJLambdaWrapper<BizLeaveApplication>().checkSqlInjection()
                .selectAll(BizLeaveApplication.class)//查询user表全部字段
                .select(BizUser::getOrgId,BizUser::getName)
                .leftJoin(BizUser.class, BizUser::getId, BizLeaveApplication::getUserId);

        queryWrapper.eq(BizLeaveApplication::getUserId, StpUtil.getLoginId());
        if(ObjectUtil.isNotEmpty(bizLeaveApplicationPageParam.getOrgId())){
            List<String> ids= bizOrgService.getChildListById( bizOrgService.getAllOrgList(),bizLeaveApplicationPageParam.getOrgId(),true).stream().map(BizOrg::getId).collect(Collectors.toList());
            if(ObjectUtil.isNotEmpty(ids)){
                queryWrapper.in(BizUser::getOrgId,ids);
            }else {
                return  CommonPageRequest.defaultPage();
            }


        }


        if (ObjectUtil.isNotEmpty(bizLeaveApplicationPageParam.getName())){
            queryWrapper.like(BizUser::getName,bizLeaveApplicationPageParam.getName());
        }

        if(ObjectUtil.isNotEmpty(bizLeaveApplicationPageParam.getCategory())) {
            queryWrapper.in(BizLeaveApplication::getCategory, bizLeaveApplicationPageParam.getCategory());
        }
        if(ObjectUtil.isNotEmpty(bizLeaveApplicationPageParam.getAmount())) {
            queryWrapper.like(BizLeaveApplication::getAmount, bizLeaveApplicationPageParam.getAmount());
        }
        if(ObjectUtil.isNotEmpty(bizLeaveApplicationPageParam.getRemark())) {
            queryWrapper.like(BizLeaveApplication::getRemark, bizLeaveApplicationPageParam.getRemark());
        }
        if(ObjectUtil.isNotEmpty(bizLeaveApplicationPageParam.getStartStartTime()) && ObjectUtil.isNotEmpty(bizLeaveApplicationPageParam.getEndStartTime())) {
            queryWrapper.between(BizLeaveApplication::getStartTime, bizLeaveApplicationPageParam.getStartStartTime(), bizLeaveApplicationPageParam.getEndStartTime());
        }
        if(ObjectUtil.isNotEmpty(bizLeaveApplicationPageParam.getStartEndTime()) && ObjectUtil.isNotEmpty(bizLeaveApplicationPageParam.getEndEndTime())) {
            queryWrapper.between(BizLeaveApplication::getEndTime, bizLeaveApplicationPageParam.getStartEndTime(), bizLeaveApplicationPageParam.getEndEndTime());
        }
        if(ObjectUtil.isAllNotEmpty(bizLeaveApplicationPageParam.getSortField(), bizLeaveApplicationPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizLeaveApplicationPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizLeaveApplicationPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizLeaveApplicationPageParam.getSortField()));
        } else {
            queryWrapper.orderByAsc(BizLeaveApplication::getId);
        }

        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(@Valid BizLeaveApplicationAddParam bizLeaveApplicationAddParam) {


        QueryWrapper<BizLeaveApplication> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BizLeaveApplication::getUserId, bizLeaveApplicationAddParam.getUserId())
                .and(wrapper -> wrapper.between(BizLeaveApplication::getStartTime, bizLeaveApplicationAddParam.getStartTime(), bizLeaveApplicationAddParam.getEndTime()).or()
                        .between(BizLeaveApplication::getEndTime,   bizLeaveApplicationAddParam.getStartTime(),
                                bizLeaveApplicationAddParam.getEndTime())
                        .or()
                        .and(w -> w.le(BizLeaveApplication::getStartTime, bizLeaveApplicationAddParam.getStartTime())
                                .ge(BizLeaveApplication::getEndTime, bizLeaveApplicationAddParam.getEndTime())));
       List<BizLeaveApplication> bizLeaveApplications = this.list(queryWrapper);
       if(ObjectUtil.isNotEmpty(bizLeaveApplications)) {
           throw  new CommonException("用户在该范围内已有请假记录");
       }
        BizLeaveApplication bizLeaveApplication = BeanUtil.toBean(bizLeaveApplicationAddParam, BizLeaveApplication.class);
        this.save(bizLeaveApplication);

        CommonDataChangeEventCenter.doAddWithData(BizDataTypeEnum.BizLeaveApplication.getValue(), JSONUtil.createArray().put(bizLeaveApplication));


    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizLeaveApplicationEditParam bizLeaveApplicationEditParam) {
        BizLeaveApplication bizLeaveApplication = this.queryEntity(bizLeaveApplicationEditParam.getId());
        BeanUtil.copyProperties(bizLeaveApplicationEditParam, bizLeaveApplication);
        this.updateById(bizLeaveApplication);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizLeaveApplicationIdParam> bizLeaveApplicationIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizLeaveApplicationIdParamList, BizLeaveApplicationIdParam::getId));
    }

    @Override
    public BizLeaveApplication detail(BizLeaveApplicationIdParam bizLeaveApplicationIdParam) {
        return this.queryEntity(bizLeaveApplicationIdParam.getId());
    }

    @Override
    public BizLeaveApplication queryEntity(String id) {
        BizLeaveApplication bizLeaveApplication = this.getById(id);
        if(ObjectUtil.isEmpty(bizLeaveApplication)) {
            throw new CommonException("请假出差单不存在，id值为：{}", id);
        }
        return bizLeaveApplication;
    }
}
