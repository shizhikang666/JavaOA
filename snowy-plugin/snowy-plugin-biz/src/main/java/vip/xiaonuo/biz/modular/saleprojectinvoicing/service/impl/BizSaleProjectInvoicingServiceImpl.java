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
package vip.xiaonuo.biz.modular.saleprojectinvoicing.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.base.MPJBaseServiceImpl;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.modular.org.entity.BizOrg;
import vip.xiaonuo.biz.modular.org.service.BizOrgService;
import vip.xiaonuo.biz.modular.saleproject.entity.BizSaleProject;
import vip.xiaonuo.biz.modular.saleproject.enums.BizSaleProjectStateEnum;
import vip.xiaonuo.biz.modular.saleproject.service.BizSaleProjectService;
import vip.xiaonuo.biz.modular.saleprojectinvoicing.enums.BizSaleProjectInvoicingEnum;
import vip.xiaonuo.biz.modular.saleprojectinvoicing.enums.BizSaleProjectInvoicingStateEnum;
import vip.xiaonuo.biz.modular.saleprojectinvoicing.param.*;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.saleprojectinvoicing.entity.BizSaleProjectInvoicing;
import vip.xiaonuo.biz.modular.saleprojectinvoicing.mapper.BizSaleProjectInvoicingMapper;
import vip.xiaonuo.biz.modular.saleprojectinvoicing.service.BizSaleProjectInvoicingService;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 开票信息表Service接口实现类
 *
 * @author 李治磊
 * @date  2024/09/25 09:55
 **/
@Service
public class BizSaleProjectInvoicingServiceImpl extends MPJBaseServiceImpl<BizSaleProjectInvoicingMapper, BizSaleProjectInvoicing> implements BizSaleProjectInvoicingService {


    @Resource
    BizSaleProjectService bizSaleProjectService;


    @Resource
    BizOrgService bizOrgService;

    /**
     * 此接口 对销售项目做了排查 未发货的销售项目不予显示
     */
    @Override
    public Page<BizSaleProjectInvoicing> page(BizSaleProjectInvoicingPageParam bizSaleProjectInvoicingPageParam) {


        MPJLambdaWrapper<BizSaleProjectInvoicing> queryWrapper = new MPJLambdaWrapper<BizSaleProjectInvoicing>();
        queryWrapper.checkSqlInjection();

        if(ObjectUtil.isNotEmpty(bizSaleProjectInvoicingPageParam.getProjectId())) {
            queryWrapper.eq(BizSaleProjectInvoicing::getProjectId, bizSaleProjectInvoicingPageParam.getProjectId());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectInvoicingPageParam.getInvoicingState())) {
            queryWrapper.eq(BizSaleProjectInvoicing::getInvoicingState, bizSaleProjectInvoicingPageParam.getInvoicingState());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectInvoicingPageParam.getCompanyName())){
                queryWrapper.like(BizSaleProjectInvoicing::getCompanyName,bizSaleProjectInvoicingPageParam.getCompanyName());
        }

        if(ObjectUtil.isNotEmpty(bizSaleProjectInvoicingPageParam.getInvoicingCategory())) {
            queryWrapper.eq(BizSaleProjectInvoicing::getInvoicingCategory, bizSaleProjectInvoicingPageParam.getInvoicingCategory());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectInvoicingPageParam.getStartCreateTime()) && ObjectUtil.isNotEmpty(bizSaleProjectInvoicingPageParam.getEndCreateTime())) {
            queryWrapper.between(BizSaleProjectInvoicing::getCreateTime, bizSaleProjectInvoicingPageParam.getStartCreateTime(), bizSaleProjectInvoicingPageParam.getEndCreateTime());
        }
        if(ObjectUtil.isAllNotEmpty(bizSaleProjectInvoicingPageParam.getSortField(), bizSaleProjectInvoicingPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizSaleProjectInvoicingPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizSaleProjectInvoicingPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizSaleProjectInvoicingPageParam.getSortField()));
        } else {
            queryWrapper.orderByAsc(BizSaleProjectInvoicing::getId);
        }



        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            queryWrapper.selectAll(BizSaleProjectInvoicing.class).leftJoin(BizSaleProject.class,BizSaleProject::getId,BizSaleProjectInvoicing::getProjectId).in(BizSaleProject::getOrg,loginUserDataScope);

        } else {
            //只能看到我负责的项目编号，不能看到我创建的
            queryWrapper.selectAll(BizSaleProjectInvoicing.class)
                    .leftJoin(BizSaleProject.class,BizSaleProject::getId,BizSaleProjectInvoicing::getProjectId)
                    .in(BizSaleProject::getUser,StpUtil.getLoginIdAsString());

        }


        if(ObjectUtil.isNotEmpty(bizSaleProjectInvoicingPageParam.getOrgId())){
          List<String> ids =  bizOrgService.getChildListById(bizOrgService.getAllOrgList(),bizSaleProjectInvoicingPageParam.getOrgId(),true).stream().map(BizOrg::getId).collect(Collectors.toList());

          if(ObjectUtil.isEmpty(ids)){
              return  CommonPageRequest.defaultPage();
          }

            queryWrapper .in(BizSaleProject::getOrg,ids);

        }
        queryWrapper.in(BizSaleProject::getProjectState, BizSaleProjectStateEnum.getInvoiceableStates());




        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add( @Validated BizSaleProjectInvoicingAddParam bizSaleProjectInvoicingAddParam) {

        if(ObjectUtil.isEmpty(bizSaleProjectInvoicingAddParam.getProjectId())){

            throw  new CommonException("项目编号不能为空！");
        }
        if(ObjectUtil.isEmpty(bizSaleProjectInvoicingAddParam.getProcessId())){

            throw  new CommonException("流程编号不能为空！");
        }
        BizSaleProjectInvoicingEnum.validate(bizSaleProjectInvoicingAddParam.getInvoicingCategory());
        BizSaleProjectInvoicing bizSaleProjectInvoicing = BeanUtil.toBean(bizSaleProjectInvoicingAddParam, BizSaleProjectInvoicing.class);
        bizSaleProjectInvoicing.setInvoicingState(BizSaleProjectInvoicingStateEnum.INVOICING_STATE_WAIT.getValue());
        this.save(bizSaleProjectInvoicing);
    }

    @Override
    public void complete(BizSaleProjectInvoicingIdParam bizSaleProjectInvoicingIdParam) {
         BizSaleProjectInvoicing invoicing =   this.queryEntity(bizSaleProjectInvoicingIdParam.getId());
            invoicing.setInvoicingState(BizSaleProjectInvoicingStateEnum.INVOICING_STATE_COMPLETE.getValue());
            this.updateById(invoicing);
    }

    @Override
    @Transactional
    public void deleteByProjectId(String id) {

        MPJLambdaWrapper<BizSaleProjectInvoicing> queryWrapper = new MPJLambdaWrapper<BizSaleProjectInvoicing>();

        queryWrapper.eq(BizSaleProjectInvoicing::getProjectId,id);

       List<BizSaleProjectInvoicing> list = this.list(queryWrapper);


       if(ObjectUtil.isNotEmpty(list)){
           this.removeBatchByIds(  list);
       }

    }


    @Override
    public BizSaleProjectInvoicing detail(BizSaleProjectInvoicingIdParam bizSaleProjectInvoicingIdParam) {
        return this.queryEntity(bizSaleProjectInvoicingIdParam.getId());
    }

    @Override
    public BizSaleProjectInvoicing queryEntity(String id) {
        BizSaleProjectInvoicing bizSaleProjectInvoicing = this.getById(id);
        if(ObjectUtil.isEmpty(bizSaleProjectInvoicing)) {
            throw new CommonException("开票信息表不存在，id值为：{}", id);
        }
        return bizSaleProjectInvoicing;
    }

    @Override
    public List<BizSaleProjectInvoicing> queryList(BizSaleProjectInvoicingQueryParam param) {
        QueryWrapper<BizSaleProjectInvoicing> queryWrapper = new QueryWrapper<>();
        if(ObjectUtil.isNotEmpty(param.getProjectId())){

            queryWrapper.lambda().eq(BizSaleProjectInvoicing::getProjectId, param.getProjectId());
        }
        if(ObjectUtil.isNotEmpty(param.getProjectIds())){

            queryWrapper.lambda().in(BizSaleProjectInvoicing::getProjectId,param.getProjectIds());

        }

        return this.list(queryWrapper);
    }

    @Override
    public BizSaleProjectInvoicing findLastEntityByCustomerId(String customerId) {

        MPJLambdaWrapper<BizSaleProjectInvoicing> queryWrp = new MPJLambdaWrapper<BizSaleProjectInvoicing>();
        queryWrp.selectAll(BizSaleProjectInvoicing.class)
                .leftJoin(BizSaleProject.class,BizSaleProject::getId,BizSaleProjectInvoicing::getProjectId)
                .eq(BizSaleProject::getCustomer,customerId);
        return  this.getOne(queryWrp,false);

    }
}
