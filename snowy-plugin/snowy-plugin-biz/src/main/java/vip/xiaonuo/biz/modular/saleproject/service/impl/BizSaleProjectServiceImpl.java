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
package vip.xiaonuo.biz.modular.saleproject.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.base.MPJBaseServiceImpl;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import jakarta.annotation.Resource;
import org.simpleframework.xml.core.Validate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;

import vip.xiaonuo.biz.modular.bizexpenditurerecord.entity.BizExpenditureRecord;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.param.BizExpenditureRecordQueryParam;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.service.BizExpenditureRecordService;
import vip.xiaonuo.biz.modular.bizfilerelation.enums.BizFileRelationEnum;
import vip.xiaonuo.biz.modular.bizfilerelation.param.BizFileRelationAddParam;
import vip.xiaonuo.biz.modular.bizfilerelation.service.BizFileRelationService;
import vip.xiaonuo.biz.modular.bizpaymentrecord.entity.BizPaymentRecord;
import vip.xiaonuo.biz.modular.bizpaymentrecord.param.BizPaymentRecordQueryParam;
import vip.xiaonuo.biz.modular.bizpaymentrecord.service.BizPaymentRecordService;
import vip.xiaonuo.biz.modular.bizpurchaseorder.result.BizPurchaseProductCost;
import vip.xiaonuo.biz.modular.bizpurchaseorder.service.BizPurchaseOrderService;
import vip.xiaonuo.biz.modular.customer.entity.Customer;
import vip.xiaonuo.biz.modular.customer.param.BizHistoryCustomerAddParam;
import vip.xiaonuo.biz.modular.customer.param.CustomerQueryParam;
import vip.xiaonuo.biz.modular.customer.service.CustomerService;
import vip.xiaonuo.biz.modular.followup.service.SaleProjectFollowUpService;
import vip.xiaonuo.biz.modular.org.entity.BizOrg;
import vip.xiaonuo.biz.modular.org.enums.BizOrgCategoryEnum;
import vip.xiaonuo.biz.modular.org.service.BizOrgService;
import vip.xiaonuo.biz.modular.projectrate.entity.SaleProjectRate;
import vip.xiaonuo.biz.modular.returnorder.entity.ReturnOrder;
import vip.xiaonuo.biz.modular.returnorder.param.ReturnOrderQueryParam;
import vip.xiaonuo.biz.modular.returnorder.service.ReturnOrderService;
import vip.xiaonuo.biz.modular.saleproject.enums.*;
import vip.xiaonuo.biz.modular.saleproject.param.*;
import vip.xiaonuo.biz.modular.saleproject.result.BizSaleProjectCostItem;
import vip.xiaonuo.biz.modular.saleproject.result.BizSaleProjectCostResult;
import vip.xiaonuo.biz.modular.saleproject.result.BizSaleProjectDetail;
import vip.xiaonuo.biz.modular.saleprojectinvoice.service.BizSaleProjectInvoiceService;
import vip.xiaonuo.biz.modular.saleprojectinvoicing.entity.BizSaleProjectInvoicing;
import vip.xiaonuo.biz.modular.saleprojectinvoicing.param.BizSaleProjectInvoicingQueryParam;
import vip.xiaonuo.biz.modular.saleprojectinvoicing.service.BizSaleProjectInvoicingService;
import vip.xiaonuo.biz.modular.saleprojectproductitem.entity.BizSaleProjectProductItem;
import vip.xiaonuo.biz.modular.saleprojectproductitem.enums.BizSaleProjectProductItemCategoryEnum;
import vip.xiaonuo.biz.modular.saleprojectproductitem.enums.BizSaleProjectProductItemStateEnum;
import vip.xiaonuo.biz.modular.saleprojectproductitem.param.BizSaleProjectProductQueryParam;
import vip.xiaonuo.biz.modular.saleprojectproductitem.service.BizSaleProjectProductItemService;
import vip.xiaonuo.biz.modular.saleprojectreissueorder.entity.BizSaleProjectReissueOrder;
import vip.xiaonuo.biz.modular.saleprojectreissueorder.service.BizSaleProjectReissueOrderService;
import vip.xiaonuo.biz.modular.salesprojectfieldchangelog.entity.SalesProjectFieldChangeLog;
import vip.xiaonuo.biz.modular.salesprojectfieldchangelog.param.SalesProjectFieldChangeLogAddParam;
import vip.xiaonuo.biz.modular.salesprojectfieldchangelog.service.SalesProjectFieldChangeLogService;
import vip.xiaonuo.biz.modular.settlementaccount.enums.SettlementCategoryEnum;
import vip.xiaonuo.biz.modular.user.param.BizUserQueryParam;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.saleproject.entity.BizSaleProject;
import vip.xiaonuo.biz.modular.saleproject.mapper.BizSaleProjectMapper;
import vip.xiaonuo.biz.modular.saleproject.service.BizSaleProjectService;
import vip.xiaonuo.biz.modular.saleprojectproductitem.param.BizSaleProjectProductItemAddParam;
import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

/**
 * 销售项目Service接口实现类
 *
 * @author 李治磊
 * @date  2024/07/26 19:45
 **/
@Service
public class BizSaleProjectServiceImpl extends MPJBaseServiceImpl<BizSaleProjectMapper, BizSaleProject> implements BizSaleProjectService {


    @Resource
    private BizOrgService bizorgService;

    @Resource
    private SalesProjectFieldChangeLogService salesProjectFieldChangeLogService;

    @Resource
    private CustomerService customerService;


    @Resource
    private SaleProjectFollowUpService saleProjectFollowUpService;




    @Resource
    private BizSaleProjectProductItemService bizSaleProjectProductItemService;




    @Resource
    private BizPaymentRecordService bizPaymentRecordService;



    @Resource
    private BizSaleProjectReissueOrderService bizSaleProjectReissueOrderService;


    @Resource
    private BizFileRelationService bizFileRelationService;


    @Resource
    private BizSaleProjectInvoicingService bizSaleProjectInvoicingService;


    @Resource
    private  BizSaleProjectInvoiceService bizSaleProjectInvoiceService;


    @Resource
    private BizUserService bizUserService;


    @Resource
    private ReturnOrderService returnOrderService;


    @Resource
    private BizExpenditureRecordService bizExpenditureRecordService;

    @Resource
    private BizPurchaseOrderService bizPurchaseOrderService;

    // 提取公共方法：获取公司及其下属机构ID列表
    private List<String> getCompanyOrgIds() {
        List<BizOrg> allOrg = bizorgService.getAllOrgList();
        List<BizOrg> companyOrg = bizorgService.getParentListById(
                allOrg,
                StpLoginUserUtil.getLoginUser().getOrgId(),
                true
        );

        // 找到公司级别的组织
        Optional<BizOrg> companyOpt = companyOrg.stream()
                .filter(v -> v.getCategory().equals(BizOrgCategoryEnum.COMPANY.getValue()))
                .findFirst();

        if (!companyOpt.isPresent()) {
            return Collections.emptyList();
        }

        BizOrg company = companyOpt.get();
        return bizorgService.getChildListById(allOrg, company.getId(), true)
                .stream()
                .map(BizOrg::getId)
                .collect(Collectors.toList());
    }

    @Override
    public Page<BizSaleProject> page(BizSaleProjectPageParam bizSaleProjectPageParam) {
        MPJLambdaWrapper<BizSaleProject> queryWrapper = new MPJLambdaWrapper<BizSaleProject>().checkSqlInjection();


        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getShowDiscard())&&!bizSaleProjectPageParam.getShowDiscard()){
            queryWrapper.ne(BizSaleProject::getProjectState,BizSaleProjectStateEnum.DISCARD.getValue());
        }

        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getCustomer())) {
            queryWrapper.eq(BizSaleProject::getCustomer, bizSaleProjectPageParam.getCustomer());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getProjectName())) {
            queryWrapper.like(BizSaleProject::getProjectName, bizSaleProjectPageParam.getProjectName());
        }

        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getProjectCode())) {
            queryWrapper.like(BizSaleProject::getProjectCode, bizSaleProjectPageParam.getProjectCode());
        }

        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getProjectState())) {
            queryWrapper.in(BizSaleProject::getProjectState, bizSaleProjectPageParam.getProjectState());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getPlayState())) {
            queryWrapper.in(BizSaleProject::getPlayState, bizSaleProjectPageParam.getPlayState());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getVisibility())) {
            queryWrapper.eq(BizSaleProject::getVisibility, bizSaleProjectPageParam.getVisibility());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getTotalPrice())) {
            queryWrapper.like(BizSaleProject::getTotalPrice, bizSaleProjectPageParam.getTotalPrice());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getAmountCollected())) {
            queryWrapper.like(BizSaleProject::getAmountCollected, bizSaleProjectPageParam.getAmountCollected());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getProjectCategory())) {
            queryWrapper.eq(BizSaleProject::getProjectCategory, bizSaleProjectPageParam.getProjectCategory());
        }


        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getKickback())){
                if(bizSaleProjectPageParam.getKickback()){
                        queryWrapper.ge(BizSaleProject::getRebateAmount,1);
                }else {
                    queryWrapper.le(BizSaleProject::getRebateAmount,0);
                }


        }


        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getOrgId())){
           List<String> org = bizorgService.getChildListById(bizorgService.getAllOrgList(),bizSaleProjectPageParam.getOrgId(),true).stream().map(BizOrg::getId).collect(Collectors.toList());
           queryWrapper.in(BizSaleProject::getOrg,org);

        }




        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getUser())) {
            List<String> userIds =    bizUserService.queryUser( new BizUserQueryParam().setName(bizSaleProjectPageParam.getUser()));

            if(ObjectUtil.isNotEmpty(userIds)) {
                queryWrapper.in(BizSaleProject::getUser, userIds);
            }else {
                queryWrapper.in(BizSaleProject::getUser, bizSaleProjectPageParam.getUser());
            }




        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getStartCreateTime()) && ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getEndCreateTime())) {
            queryWrapper.between(BizSaleProject::getCreateTime, bizSaleProjectPageParam.getStartCreateTime(), bizSaleProjectPageParam.getEndCreateTime());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getStartCompletionTime()) && ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getEndCompletionTime())) {
            queryWrapper.between(BizSaleProject::getCompletionDate, bizSaleProjectPageParam.getStartCompletionTime(), bizSaleProjectPageParam.getEndCompletionTime());
        }






        if(ObjectUtil.isAllNotEmpty(bizSaleProjectPageParam.getSortField(), bizSaleProjectPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizSaleProjectPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizSaleProjectPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizSaleProjectPageParam.getSortField()));
        } else {
            queryWrapper.orderByAsc(BizSaleProject::getId);
        }

        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getCustomerName())){
            List<String> ids =  customerService.queryCustomerIdList(new CustomerQueryParam().setName(bizSaleProjectPageParam.getCustomerName()));
            if(ObjectUtil.isNotEmpty(ids)) {
                queryWrapper.in(BizSaleProject::getCustomer, ids);
            }else {
                queryWrapper.eq(BizSaleProject::getCustomer, bizSaleProjectPageParam.getCustomerName());
            }
        }


        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getCustomerSourceType())){
               List<String> ids =   customerService.queryCustomerIdList(new CustomerQueryParam().setCustomerSourceType(bizSaleProjectPageParam.getCustomerSourceType()));
               if(ObjectUtil.isNotEmpty(ids)) {
                   queryWrapper.in(BizSaleProject::getCustomer, ids);
               }else {
                   queryWrapper.eq(BizSaleProject::getCustomer, bizSaleProjectPageParam.getCustomerSourceType());
               }
        }

        //有无案例

        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getIsCase())&&bizSaleProjectPageParam.getIsCase()){
            queryWrapper.innerJoin(SaleProjectRate.class, SaleProjectRate::getProjectId, BizSaleProject::getId).distinct();
        }





        // 校验数据范围
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();




        // 重构后的主逻辑
        if (ObjectUtil.isNotEmpty(loginUserDataScope)) {
            // 构建嵌套条件
            queryWrapper.and(wrapper -> {
                // 第一个OR分支：org在loginUserDataScope中
                wrapper.or(w1 -> w1.in(BizSaleProject::getOrg, loginUserDataScope));

                // 如果有特殊类型，添加第二个OR分支
                if (ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getSpecialType())) {
                    List<String> companyOrgIds = getCompanyOrgIds();
                    if (ObjectUtil.isNotEmpty(companyOrgIds)) {
                        wrapper.or(w2 -> w2
                                .eq(BizSaleProject::getSpecialType, bizSaleProjectPageParam.getSpecialType())
                                .in(BizSaleProject::getOrg, companyOrgIds)
                        );
                    }
                }
            });
        } else {
            // 只能看到我负责的客户id，不能看到我创建的
            queryWrapper.and(wrapper -> {
                wrapper.eq(BizSaleProject::getUser, StpUtil.getLoginIdAsString());

                // 如果有特殊类型，添加OR分支
                if (ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getSpecialType())) {
                    List<String> companyOrgIds = getCompanyOrgIds();
                    if (ObjectUtil.isNotEmpty(companyOrgIds)) {
                        wrapper.or(w2 -> w2
                                .eq(BizSaleProject::getSpecialType, bizSaleProjectPageParam.getSpecialType())
                                .in(BizSaleProject::getOrg, companyOrgIds)
                        );
                    }
                }
            });
        }





        Page<BizSaleProject> bizSaleProjectPage =    this.page(CommonPageRequest.defaultPage(), queryWrapper);

        //关联退货单
        if(ObjectUtil.isNotEmpty(bizSaleProjectPage.getRecords())){
               List<String> ids = bizSaleProjectPage.getRecords().stream().map(BizSaleProject::getId).collect(Collectors.toList());
              Map<String,List<ReturnOrder>> map = returnOrderService.queryListByProjectId(ids).stream().collect(Collectors.toMap(ReturnOrder::getProjectId,v->{
                  List<ReturnOrder> list = new ArrayList<ReturnOrder>();
                  list.add(v);
                  return  list;
               },(v1,v)->{
                    v1.addAll(v);
                   return   v1;
               }));

               bizSaleProjectPage.getRecords().forEach(v->{
                   v.setReturnOrders(map.getOrDefault(v.getId(),new ArrayList<>()));
               });

        }




        return bizSaleProjectPage;
    }

    @Override
    public Page<BizSaleProject> publicPage(BizSaleProjectPageParam bizSaleProjectPageParam) {
        MPJLambdaWrapper<BizSaleProject> queryWrapper = new MPJLambdaWrapper<BizSaleProject>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getCustomer())) {
            queryWrapper.like(BizSaleProject::getCustomer, bizSaleProjectPageParam.getCustomer());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getProjectCode())) {
            queryWrapper.like(BizSaleProject::getProjectCode, bizSaleProjectPageParam.getProjectCode());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getProjectName())) {
            queryWrapper.like(BizSaleProject::getProjectName, bizSaleProjectPageParam.getProjectName());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getProjectState())) {
            queryWrapper.in(BizSaleProject::getProjectState, bizSaleProjectPageParam.getProjectState());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getPlayState())) {
            queryWrapper.in(BizSaleProject::getPlayState, bizSaleProjectPageParam.getPlayState());
        }

        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getTotalPrice())) {
            queryWrapper.like(BizSaleProject::getTotalPrice, bizSaleProjectPageParam.getTotalPrice());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getAmountCollected())) {
            queryWrapper.like(BizSaleProject::getAmountCollected, bizSaleProjectPageParam.getAmountCollected());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getProjectCategory())) {
            queryWrapper.eq(BizSaleProject::getProjectCategory, bizSaleProjectPageParam.getProjectCategory());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getUser())) {
            List<String> userIds =    bizUserService.queryUser( new BizUserQueryParam().setName(bizSaleProjectPageParam.getUser()));
            if(ObjectUtil.isNotEmpty(userIds)) {
                queryWrapper.in(BizSaleProject::getUser, userIds);
            }else {
                queryWrapper.in(BizSaleProject::getUser, bizSaleProjectPageParam.getUser());
            }
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getStartCreateTime()) && ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getEndCreateTime())) {
            queryWrapper.between(BizSaleProject::getCreateTime, bizSaleProjectPageParam.getStartCreateTime(), bizSaleProjectPageParam.getEndCreateTime());
        }
        if(ObjectUtil.isAllNotEmpty(bizSaleProjectPageParam.getSortField(), bizSaleProjectPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizSaleProjectPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizSaleProjectPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizSaleProjectPageParam.getSortField()));
        } else {
            queryWrapper.orderByAsc(BizSaleProject::getId);
        }

        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getStartCompletionTime()) && ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getEndCompletionTime())) {
            queryWrapper.between(BizSaleProject::getCompletionDate, bizSaleProjectPageParam.getStartCompletionTime(), bizSaleProjectPageParam.getEndCompletionTime());
        }
        // 校验数据范围
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();


        queryWrapper.eq(BizSaleProject::getVisibility,BizSaleProjectVisibilityEnum.PUBLIC.getValue());

        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            //关联项目负责人所属机构
            queryWrapper.in(BizSaleProject::getOrg,loginUserDataScope);
        } else {
            //只能看到我负责的客户id，不能看到我创建的
            queryWrapper.eq(BizSaleProject::getUser, StpUtil.getLoginIdAsString());
        }

        return this.page(CommonPageRequest.defaultPage(), queryWrapper);

    }

    @Override
    public List<BizSaleProjectDetail> listDetails(BizProjectListParam bizSaleProjectPageParam) {

        MPJLambdaWrapper<BizSaleProject> queryWrapper = new MPJLambdaWrapper<BizSaleProject>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getCustomer())) {
            queryWrapper.eq(BizSaleProject::getCustomer, bizSaleProjectPageParam.getCustomer());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getProjectName())) {
            queryWrapper.like(BizSaleProject::getProjectName, bizSaleProjectPageParam.getProjectName());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getProjectCode())) {
            queryWrapper.like(BizSaleProject::getProjectCode, bizSaleProjectPageParam.getProjectCode());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getProjectState())) {
            queryWrapper.in(BizSaleProject::getProjectState, bizSaleProjectPageParam.getProjectState());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getPlayState())) {
            queryWrapper.in(BizSaleProject::getPlayState, bizSaleProjectPageParam.getPlayState());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getVisibility())) {
            queryWrapper.eq(BizSaleProject::getVisibility, bizSaleProjectPageParam.getVisibility());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getTotalPrice())) {
            queryWrapper.like(BizSaleProject::getTotalPrice, bizSaleProjectPageParam.getTotalPrice());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getAmountCollected())) {
            queryWrapper.like(BizSaleProject::getAmountCollected, bizSaleProjectPageParam.getAmountCollected());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getProjectCategory())) {
            queryWrapper.eq(BizSaleProject::getProjectCategory, bizSaleProjectPageParam.getProjectCategory());
        }


        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getUser())) {
            List<String> userIds =    bizUserService.queryUser( new BizUserQueryParam().setName(bizSaleProjectPageParam.getUser()));
            if(ObjectUtil.isNotEmpty(userIds)) {
                queryWrapper.in(BizSaleProject::getUser, userIds);
            }else {
                queryWrapper.in(BizSaleProject::getUser, bizSaleProjectPageParam.getUser());
            }
        }

        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getOrgId())){
            List<String> org = bizorgService.getChildListById(bizorgService.getAllOrgList(),bizSaleProjectPageParam.getOrgId(),true).stream().map(BizOrg::getId).collect(Collectors.toList());
            queryWrapper.in(BizSaleProject::getOrg,org);

        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getStartCreateTime()) && ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getEndCreateTime())) {
            queryWrapper.between(BizSaleProject::getCreateTime, bizSaleProjectPageParam.getStartCreateTime(), bizSaleProjectPageParam.getEndCreateTime());
        }


        if(ObjectUtil.isAllNotEmpty(bizSaleProjectPageParam.getSortField(), bizSaleProjectPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizSaleProjectPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizSaleProjectPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizSaleProjectPageParam.getSortField()));
        } else {
            queryWrapper.orderByAsc(BizSaleProject::getId);
        }

        if(ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getStartCompletionTime()) && ObjectUtil.isNotEmpty(bizSaleProjectPageParam.getEndCompletionTime())) {
            queryWrapper.between(BizSaleProject::getCompletionDate, bizSaleProjectPageParam.getStartCompletionTime(), bizSaleProjectPageParam.getEndCompletionTime());
        }


        // 校验数据范围
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            //关联项目负责人所属机构
            queryWrapper.in(BizSaleProject::getOrg,loginUserDataScope);
        } else {
            //只能看到我负责的客户id，不能看到我创建的
            queryWrapper.eq(BizSaleProject::getUser, StpUtil.getLoginIdAsString());
        }



        List<BizSaleProject> bizSaleProjectList = this.list(queryWrapper);

        // 使用 Stream API 优化集合操作
        Map<String, BizSaleProjectDetail> map = bizSaleProjectList.stream()
                .collect(Collectors.toMap(
                        BizSaleProject::getId,
                        v -> new BizSaleProjectDetail()
                                .setBizSaleProject(v)
                                .setProductItems(new ArrayList<>())
                                .setInvoiceList(new ArrayList<>())
                                .setSaleProjectFollowUps(new ArrayList<>())
                ));

        List<String> projectIds = new ArrayList<>(map.keySet());
        if(!ObjectUtil.isNotEmpty(projectIds)){
                return  new ArrayList<>();
        }

        // 并行流处理
        bizSaleProjectProductItemService.listInProjectId(projectIds).forEach(v ->
                map.get(v.getProjectId()).getProductItems().add(v)
        );

        bizSaleProjectInvoiceService.queryListInProjectId(projectIds).forEach(v ->
                map.get(v.getProjectId()).getInvoiceList().add(v)
        );

        saleProjectFollowUpService.queryListInProjectId(projectIds).forEach(v->{
            map.get(v.getProjectId()).getSaleProjectFollowUps().add(v);
        });


        Map<String, List<BizSaleProjectInvoicing>> invoicingList = bizSaleProjectInvoicingService.queryList(
                new BizSaleProjectInvoicingQueryParam().setProjectIds(projectIds)
        ).stream().collect(Collectors.groupingBy(BizSaleProjectInvoicing::getProjectId));

        Map<String, List<BizPaymentRecord>> paymentRecord = bizPaymentRecordService.queryList(
                new BizPaymentRecordQueryParam()
                        .setObjectIds(projectIds)
                        .setSettlementCategory(SettlementCategoryEnum.PROJECT_PLAY.getValue())
        ).stream().collect(Collectors.groupingBy(BizPaymentRecord::getObjectId));

        // 设置 invoicingList 和 paymentRecords
        map.values().forEach(v -> {
            v.setInvoicingList(invoicingList.getOrDefault(v.getBizSaleProject().getId(), new ArrayList<>()));
            v.setPaymentRecords(paymentRecord.getOrDefault(v.getBizSaleProject().getId(), new ArrayList<>()));
        });

        return new ArrayList<>(map.values());


    }

    @Override
    public List<BizSaleProject> queryList(BizSaleProjectQueryParam param) {
        QueryWrapper<BizSaleProject> bizSaleProjectQueryWrapper = new QueryWrapper<>();


        if(ObjectUtil.isNotEmpty(param.getCustomerId())){
            bizSaleProjectQueryWrapper.lambda().eq(BizSaleProject::getCustomer,param.getCustomerId());

        }

        if(ObjectUtil.isNotEmpty(param.getCustomerList())){
            bizSaleProjectQueryWrapper.lambda().in(BizSaleProject::getCustomer,param.getCustomerList());

        }
        return this.list(bizSaleProjectQueryWrapper);
    }




    private void  checkParams(BizSaleProjectAddParam param){

        QueryWrapper<Customer> queryWrapper = new QueryWrapper<>();
        // 校验数据范围
        //新增的时候判断客户是否属于所在组织的
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            queryWrapper.lambda().in(Customer::getOrg,loginUserDataScope);
        } else {

            queryWrapper.lambda().eq(Customer::getUser, StpUtil.getLoginIdAsString());
        }
        queryWrapper.lambda().eq(Customer::getId,param.getCustomer());
        if(ObjectUtil.isEmpty( customerService.getOne(queryWrapper))) {
              throw  new CommonException("客户不存在或客户编号{}没有权限", param.getCustomer());
        }
    }

    private void  checkParams(BizSaleProjectEditParam param){

        BizSaleProject bizSaleProject = this.queryEntity(param.getId());
        if(ObjectUtil.isEmpty(bizSaleProject))
        {
            throw  new CommonException("订单不存在！");
        }

        String orgId =   bizSaleProject.getOrg();
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();

        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            if(!loginUserDataScope.contains(orgId)) {
                throw new CommonException("您没有权限编辑该机构下的项目，机构id：{}", bizSaleProject.getOrg());
            }
        } else {
            if(!StpUtil.getLoginIdAsString().equals(bizSaleProject.getUser())) {
                throw new CommonException("您没有权限编辑项目");
            }
        }

    }

    private void  checkParams(String id){

        BizSaleProject bizSaleProject = this.queryEntity(id);
        if(ObjectUtil.isEmpty(bizSaleProject))
        {
            throw  new CommonException("订单不存在！");
        }

        String orgId =   bizSaleProject.getOrg();
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();

        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            if(!loginUserDataScope.contains(orgId)) {
                throw new CommonException("您没有权限编辑该机构下的项目，机构id：{}", bizSaleProject.getOrg());
            }
        } else {
            if(!StpUtil.getLoginIdAsString().equals(bizSaleProject.getUser())) {
                throw new CommonException("您没有权限编辑项目");
            }
        }

    }




    private  void  checkParams(List<BizSaleProjectIdParam> bizSaleProjectIdParam){
      List<BizSaleProject>  projects = listByIds(bizSaleProjectIdParam.stream().map(BizSaleProjectIdParam::getId).toList());
        List<String> orgIds = projects.stream().map(BizSaleProject::getOrg).toList();
        // 校验数据范围
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            if(!loginUserDataScope.containsAll(orgIds)) {
                throw new CommonException("您没有权限操作该机构数据，机构id：{}", CollectionUtil.subtract(orgIds, loginUserDataScope));
            }
        } else {
            boolean  success =   projects.stream().allMatch(v->v.getUser().equals(StpUtil.getLoginIdAsString()));
            if(!success){
                throw  new CommonException("您没有权限操作该数据");
            }
        }


    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizSaleProjectAddParam bizSaleProjectAddParam) {
        checkParams(bizSaleProjectAddParam);
        BizSaleProject bizSaleProject = BeanUtil.toBean(bizSaleProjectAddParam, BizSaleProject.class);
        bizSaleProject.setPlayState(BizSaleProjectPlayStateEnum.UNPAID.getValue());
        bizSaleProject.setVisibility(BizSaleProjectVisibilityEnum.PRIVATE.getValue());
        bizSaleProject.setProjectState(BizSaleProjectStateEnum.FOLLOW.getValue());
        bizSaleProject.setAmountCollected(new BigDecimal(0));
        bizSaleProject.setTotalPrice(bizSaleProject.getInitPrice());
        this.save(bizSaleProject);





    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizHistoryProjectAddParam addParam) {

        BizHistoryCustomerAddParam param =     BeanUtil.copyProperties(addParam,BizHistoryCustomerAddParam.class);
        param.setCreateTime(addParam.getCompletionDate());
        Customer customer =    customerService.addHistoryCustomer(param);
        BizSaleProject project =  BeanUtil.copyProperties(addParam,BizSaleProject.class);
        project.setProjectState(BizSaleProjectStateEnum.SHIPPED.getValue());
        project.setVisibility(BizSaleProjectVisibilityEnum.PRIVATE.getValue());
        project.setPlayState(BizSaleProjectPlayStateEnum.UNPAID.getValue());
        project.setHistoryAmount(addParam.getHistoryAmount());
        project.setProjectCategory(BizSaleProjectCategoryEnum.DIRECT.getValue());
        project.setCustomer(customer.getId());
        project.setCreateTime(addParam.getCompletionDate());
        project.setTotalPrice(addParam.getInitPrice());
        project.setOrg(bizUserService.queryEntity(addParam.getUser()).getOrgId());
        this.save(project);
        this.projectPaymentStatusCorrector(project.getId());





    }

    @Override
    public void add(BizSpecialProjectAddParam addParam) {
        BizHistoryCustomerAddParam param =     BeanUtil.copyProperties(addParam,BizHistoryCustomerAddParam.class);
        param.setCreateTime(addParam.getCompletionDate());
        param.setUser(StpLoginUserUtil.getLoginUser().getId());
        Customer customer =    customerService.addHistoryCustomer(param);
        BizSaleProject project =  BeanUtil.copyProperties(addParam,BizSaleProject.class);
        project.setProjectState(BizSaleProjectStateEnum.SHIPPED.getValue());
        project.setVisibility(BizSaleProjectVisibilityEnum.PRIVATE.getValue());
        project.setPlayState(BizSaleProjectPlayStateEnum.UNPAID.getValue());
        project.setProjectCategory(BizSaleProjectCategoryEnum.DIRECT.getValue());
        project.setCustomer(customer.getId());
        project.setCreateTime(addParam.getCompletionDate());
        project.setTotalPrice(addParam.getInitPrice());
        project.setSpecialType(BizSaleProjectSpecialTypeEnum.PUBLIC_FOR_REIMBURSEMENT.getValue());
        project.setOrg(addParam.getOrgId());
        this.save(project);
        this.projectPaymentStatusCorrector(project.getId());




    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizSaleProjectEditParam bizSaleProjectEditParam) {
        checkParams(bizSaleProjectEditParam);
        BizSaleProject bizSaleProject = this.queryEntity(bizSaleProjectEditParam.getId());
        BeanUtil.copyProperties(bizSaleProjectEditParam, bizSaleProject);
        if(!BizSaleProjectStateEnum.FOLLOW.getValue().equals(bizSaleProject.getProjectState())) {
            throw new CommonException("不能修改非跟进中的项目！");
        }

        this.updateById(bizSaleProject);
    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void editDealBizSaleProject(BizDealProjectEditParam bizSaleProjectEditParam) {
        checkParams(bizSaleProjectEditParam.getId());
        BizSaleProject bizSaleProject =  this.queryEntity(bizSaleProjectEditParam.getId());
        BeanUtil.copyProperties(bizSaleProjectEditParam, bizSaleProject);
        this.updateById(bizSaleProject);

    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizSaleProjectIdParam> bizSaleProjectIdParamList) {
        checkParams(bizSaleProjectIdParamList);
        List<BizSaleProject>  projects = listByIds(bizSaleProjectIdParamList.stream().map(BizSaleProjectIdParam::getId).toList());
        projects.stream().forEach(v->{
            if(!v.getProjectState().equals(BizSaleProjectStateEnum.FOLLOW.getValue())){
                throw  new CommonException("项目{}，非跟进状态禁止删除作废！",v.getProjectName());
            }
        });

        LambdaUpdateWrapper<BizSaleProject> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(BizSaleProject::getProjectState,BizSaleProjectStateEnum.DISCARD);
        updateWrapper.in(BizSaleProject::getId,CollStreamUtil.toList(bizSaleProjectIdParamList, BizSaleProjectIdParam::getId));
        updateWrapper.eq(BizSaleProject::getProjectState,BizSaleProjectStateEnum.FOLLOW.getValue());
        this.remove(updateWrapper);
    }

    @Override
    public void repeal(List<BizSaleProjectRepealParam> bizSaleProjectIdParamList) {
        checkParams(BeanUtil.copyToList(bizSaleProjectIdParamList,BizSaleProjectIdParam.class));
        List<BizSaleProject>  projects = listByIds(bizSaleProjectIdParamList.stream().map(BizSaleProjectIdParam::getId).toList());
        projects.stream().forEach(v->{
            if(!v.getProjectState().equals(BizSaleProjectStateEnum.FOLLOW.getValue())){
                throw  new CommonException("项目{}，非跟进状态禁止删除作废！",v.getProjectName());
            }
        });
        LambdaUpdateWrapper<BizSaleProject> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(BizSaleProject::getProjectState,BizSaleProjectStateEnum.DISCARD);
        updateWrapper.set(BizSaleProject::getRepealContent,bizSaleProjectIdParamList.get(0).getRepealContent());
        updateWrapper.in(BizSaleProject::getId,CollStreamUtil.toList(bizSaleProjectIdParamList, BizSaleProjectIdParam::getId));
        updateWrapper.eq(BizSaleProject::getProjectState,BizSaleProjectStateEnum.FOLLOW.getValue());
        this.update(updateWrapper);
    }

    @Override
    public BizSaleProjectDetail detail(BizSaleProjectIdParam bizSaleProjectIdParam) {
        checkParams(CollectionUtil.newArrayList(bizSaleProjectIdParam));
        BizSaleProjectDetail   saleProjectDetail =   new BizSaleProjectDetail();
        //项目基本信息
        saleProjectDetail.setBizSaleProject( this.queryEntity(bizSaleProjectIdParam.getId()));
        BizSaleProjectProductQueryParam queryParam = new  BizSaleProjectProductQueryParam();
        queryParam.setCategory(BizSaleProjectProductItemCategoryEnum.INIT.getValue());
        queryParam.setProjectId(saleProjectDetail.getBizSaleProject().getId());
        //项目关联产品
        saleProjectDetail.setProductItems(
                bizSaleProjectProductItemService.queryList(queryParam)
        );
        BizSaleProjectInvoicingQueryParam param =  new BizSaleProjectInvoicingQueryParam();
        param.setProjectId(bizSaleProjectIdParam.getId());
        saleProjectDetail.setInvoicingList(  bizSaleProjectInvoicingService.queryList(param));

     List<SalesProjectFieldChangeLog> salesProjectFieldChangeLogs =    salesProjectFieldChangeLogService.queryListWithObjectId(bizSaleProjectIdParam.getId());

        saleProjectDetail.setChangeLogs(salesProjectFieldChangeLogs);


        return saleProjectDetail;
    }

    @Override
    public BizSaleProject queryEntity(String id) {


        BizSaleProject bizSaleProject = this.getById(id);
        if(ObjectUtil.isEmpty(bizSaleProject)) {
            throw new CommonException("销售项目不存在，id值为：{}", id);
        }
        return bizSaleProject;
    }

    @Override
    public BizSaleProject queryEntityWithPermissionCheck(BizSaleProjectIdParam bizSaleProjectIdParam) {
        checkParams(CollectionUtil.newArrayList(bizSaleProjectIdParam));
        return this.queryEntity(bizSaleProjectIdParam.getId());
    }


    @Transactional
    @Override
    public void editProjectState(BizSaleProjectEditStateParam param) {
        if(ObjectUtil.isEmpty(param.getId())){
            throw  new CommonException("id参数不能为空！");
        }
        BizSaleProjectStateEnum.validate(param.getState());
        LambdaUpdateWrapper<BizSaleProject> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(BizSaleProject::getProjectState,param.getState());
        updateWrapper.eq(BizSaleProject::getId,param.getId());
        this.update(updateWrapper);


    }

    @Transactional
    @Override
    public void applyProject(@Validate BizProjectApplyParam param) {
        BizSaleProject bizSaleProject =   queryEntity(param.getBizSaleProjectId());
        List<BizSaleProjectProductItemAddParam> projectProductItemAddParams =
                BeanUtil.copyToList(param.getProductList(),BizSaleProjectProductItemAddParam.class);
        BeanUtil.copyProperties(param,bizSaleProject);
        projectProductItemAddParams.forEach(v->v.setProjectId(bizSaleProject.getId()));
        bizSaleProjectProductItemService.unbindAndAddBatch(param.getBizSaleProjectId(),projectProductItemAddParams);
        if(ObjectUtil.isEmpty(param.getProductList())){
            bizSaleProject.setProjectState(BizSaleProjectStateEnum.SHIPPED.getValue());
        }else {
            bizSaleProject.setProjectState(BizSaleProjectStateEnum.WAIT_DELIVER.getValue());
        }
        List<BizFileRelationAddParam> fileRelationAddParams =   param.getFileIdList().stream().map(v->{

            BizFileRelationAddParam fileRelationAddParam =   new BizFileRelationAddParam();
            fileRelationAddParam.setCategory(BizFileRelationEnum.SALE_PROJECT.getValue());
            fileRelationAddParam.setObjectId(bizSaleProject.getId());
            fileRelationAddParam.setTargetId(v);
            return fileRelationAddParam;
        }).collect(Collectors.toList());
        bizFileRelationService.addBath(fileRelationAddParams);
        bizSaleProject.setTotalPrice(bizSaleProject.getInitPrice());
        if(param.getIsInvoicing()){
            if(ObjectUtil.isEmpty(param.getInvoicingInfo())){
                throw  new CommonException("开票信息不能为空");
            }
            param.getInvoicingInfo().setProjectId(bizSaleProject.getId());
            param.getInvoicingInfo().setProcessId(param.getProcessId());
            bizSaleProjectInvoicingService.add(param.getInvoicingInfo());
        }
        //记录项目是客户第几次成交的
        bizSaleProject.setDealAmount( customerService.addDealAmount(bizSaleProject.getCustomer()));
        this.updateById(bizSaleProject);


        //修正状态
       // this.projectPaymentStatusCorrector(bizSaleProject.getId());

    }

//    }

    @Override
    @Transactional
    public void rejectProject(BizSaleProjectIdParam param) {
        if(ObjectUtil.isEmpty(param.getId())){
            throw  new CommonException("id参数不能为空！");
        }
        BizSaleProjectEditStateParam editStateParam = new BizSaleProjectEditStateParam();
        editStateParam.setId(param.getId());
        editStateParam.setState(BizSaleProjectStateEnum.FOLLOW.getValue());
        editProjectState(editStateParam);
    }

    @Transactional
    @Override
    public void projectPaymentStatusCorrector(String param) {
        BizSaleProject bizSaleProject = this.queryEntity(param);

        bizSaleProject.setAmountCollected(calculateTotalCollected(bizSaleProject.getId()).add(bizSaleProject.getHistoryAmount()));


        if(bizSaleProject.getAmountCollected().compareTo(bizSaleProject.getTotalPrice())>0){
            throw  new CommonException("累计收款金额已大于项目总金额!");
        }

        if (bizSaleProject.getTotalPrice().compareTo(bizSaleProject.getAmountCollected()) > 0) {
            //是否有收款的，没有的话就是未付款，有的话就是部分收款
            bizSaleProject.setPlayState(ObjectUtil.isEmpty(bizPaymentRecordService
                    .queryListByObjectIdAndCategory(bizSaleProject.getId(), SettlementCategoryEnum.PROJECT_PLAY.getValue()))
                    ? BizSaleProjectPlayStateEnum.UNPAID.getValue() :
                    BizSaleProjectPlayStateEnum.PARTIALLY_PAID.getValue());

        } else {
            //设置收款状态为已完成
            bizSaleProject.setPlayState(BizSaleProjectPlayStateEnum.PAID.getValue());
        }
        boolean allShipped = bizSaleProjectProductItemService
                .listByProjectId(param).stream()
                .allMatch(v -> BizSaleProjectProductItemStateEnum.SHIPPED.getValue()
                        .equals(v.getState()));
        if (allShipped) {
            if (BizSaleProjectPlayStateEnum.PAID.getValue().equals(bizSaleProject.getPlayState())) {
                bizSaleProject.setProjectState(BizSaleProjectStateEnum.COMPLETED.getValue());
            } else {
                bizSaleProject.setProjectState(BizSaleProjectStateEnum.SHIPPED.getValue());
            }
        }
        this.updateById(bizSaleProject);
    }





    @Transactional
    @Override
    public void projectStatusCorrector(String id) {
        BizSaleProject bizSaleProject = this.queryEntity(id);
        boolean allShipped =      bizSaleProjectProductItemService.listByProjectId(id).stream().allMatch(v -> BizSaleProjectProductItemStateEnum.SHIPPED.getValue().equals(v.getState()));
        if (allShipped&&BizSaleProjectPlayStateEnum.PAID.getValue().equals(bizSaleProject.getPlayState())) {
            bizSaleProject.setProjectState(BizSaleProjectStateEnum.COMPLETED.getValue());
        }else  if(allShipped){
            bizSaleProject.setProjectState(BizSaleProjectStateEnum.SHIPPED.getValue());
        }else {
            bizSaleProject.setProjectState(BizSaleProjectStateEnum.PARTIALLY_SHIPPED.getValue());
        }
        this.updateById(bizSaleProject);
    }


    @Transactional
    @Override
    public void projectTotalPriceCollectedCorrector(String id) {
        BizSaleProject bizSaleProject = this.queryEntity(id);
          List<BizSaleProjectReissueOrder> orders =  bizSaleProjectReissueOrderService.queryListByProjectId(id);
          BigDecimal amount =  bizSaleProject.getInitPrice();
          BigDecimal totalRefundAmount  = bizSaleProject.getTotalRefundAmount();
          BigDecimal totalReturnAmount = bizSaleProject.getTotalReturnAmount();

          if(ObjectUtil.isNotEmpty(orders)){
              BigDecimal totalAmount = orders.stream().map(BizSaleProjectReissueOrder::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
              amount =    amount.add(totalAmount);
          }
          List<ReturnOrder> list =returnOrderService.queryListByProjectId(id);
          if(ObjectUtil.isNotEmpty(list)){
                totalRefundAmount =list.stream().map(ReturnOrder::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
                amount =    amount.subtract(totalRefundAmount);
                 BizExpenditureRecordQueryParam bizExpenditureRecordQueryParam =    new BizExpenditureRecordQueryParam()
                      .setSettlementCategory(SettlementCategoryEnum.ReturnAndRefund.getValue())
                      .setObjectIds(list.stream().map(ReturnOrder::getId).collect(Collectors.toList()));

                 List<BizExpenditureRecord> bizExpenditureRecords = bizExpenditureRecordService.queryEntityList(bizExpenditureRecordQueryParam);
                 totalReturnAmount =  bizExpenditureRecords.stream().map(BizExpenditureRecord::getAmount).reduce(BigDecimal.ZERO,BigDecimal::add);

          }
          bizSaleProject.setTotalReturnAmount(totalReturnAmount);
          bizSaleProject.setTotalRefundAmount(totalRefundAmount);
          bizSaleProject.setTotalPrice(amount);
          this.updateById(bizSaleProject);
    }


    @Transactional
    @Override
    public void projectTotalRebateAmount(String id) {
        BizSaleProject saleProject = this.queryEntity(id);
        BigDecimal amount = bizExpenditureRecordService.countAmount(
                new BizExpenditureRecordQueryParam()
                        .setObjectId(id)
                        .setSettlementCategory(SettlementCategoryEnum.CUSTOMER_REBATE.getValue())
        );

        // 添加空值检查
        BigDecimal currentRebateAmount = saleProject.getRebateAmount();
        if (currentRebateAmount == null) {
            currentRebateAmount = BigDecimal.ZERO;
        }

        if (currentRebateAmount.compareTo(amount) < 0) {
            saleProject.setRebateAmount(amount);
            this.updateById(saleProject);
        }
    }


    @Override
    public List<BizSaleProjectProductItem> projectProductItemList(BizSaleProjectIdParam idParam) {
             queryEntityWithPermissionCheck(idParam);

        return   bizSaleProjectProductItemService.listByProjectId(idParam.getId());
    }


    @Override
    public void editProjectVisibility(BizProjectEditVisibilityParam param) {
        BizSaleProjectIdParam param1 = new BizSaleProjectIdParam();
        BizSaleProjectVisibilityEnum.validate(param.getVisibilityState());
        param1.setId(param.getProjectId());
        BizSaleProject bizSaleProject =  this.queryEntityWithPermissionCheck(param1);
        bizSaleProject.setVisibility(param.getVisibilityState());
        bizSaleProject.setSpecimenCategory(param.getSpecimenCategory());
        bizSaleProject.setSpecimenName(param.getSpecimenName());
        this.updateById(bizSaleProject);


    }

    @Override
    @Transactional
    public void editProjectAmount(BizProjectEditAmountParam param) {
        checkParams(param.getId());
        SalesProjectFieldChangeLogAddParam p = new SalesProjectFieldChangeLogAddParam();

        BizSaleProject bizSaleProject = this.queryEntity(param.getId());
        p.setObjectId(param.getId());
        p.setBeforeValue(bizSaleProject.getInitPrice().toString());
        p.setFieldName("INIT_PRICE");
        p.setChangeReason(param.getRemark());
        p.setFieldLabel("成交金额");
        p.setAfterValue(param.getInitPrice().toString());
        bizSaleProject.setInitPrice(param.getInitPrice());
        this.updateById(bizSaleProject);
        this.projectStatusCorrector(bizSaleProject.getId());
        this.projectPaymentStatusCorrector(bizSaleProject.getId());
        this.projectTotalPriceCollectedCorrector(bizSaleProject.getId());
        salesProjectFieldChangeLogService.add(p);


    }

    @Override
    @Transactional
    public void cancel(BizSaleProjectIdParam idParam) {

            BizSaleProject bizSaleProject =    this.queryEntityWithPermissionCheck(idParam);
            if(!bizSaleProject.getProjectState().equals(BizSaleProjectStateEnum.WAIT_DELIVER.getValue())){
                  throw  new CommonException("项目状态不属于待发货无法回退!");
            }
            bizSaleProject.setProjectState(BizSaleProjectStateEnum.FOLLOW.getValue());
            bizSaleProjectInvoicingService.deleteByProjectId(idParam.getId());
            this.updateById(bizSaleProject);

    }

    @Override
    public BigDecimal calculateSaleItemCostByWeightedAverage(BizSaleProjectIdParam param) {

             return this.calculateSaleItemCostByWeightedAverageDetail(param).getItems().stream()
                .reduce(BigDecimal.ZERO, (a, b) -> a.add(b.getAmount().multiply(b.getAmount())), BigDecimal::add);
    }

    public BizSaleProjectCostResult calculateSaleItemCostByWeightedAverageDetail(BizSaleProjectIdParam param) {

        BizSaleProjectCostResult result = new BizSaleProjectCostResult();
        // 查询销售项目
        this.queryEntityWithPermissionCheck(param);
        // 查询发货单产品明细
        List<BizSaleProjectProductItem> list = bizSaleProjectProductItemService.listByProjectId(param.getId());
        // 初始化结果映射
        HashMap<String, BigDecimal> productAmountMap = new HashMap<>();
        HashMap<String, BizSaleProjectProductItem> projectProductItemMap = new HashMap<>();
        // 处理发货单
        processDeliveryOrder(list, productAmountMap, projectProductItemMap);
        // 处理退货单

       List<ReturnOrder> returnOrders = returnOrderService.query(new ReturnOrderQueryParam().setProjectId(param.getId()));
       processReturnOrder(returnOrders, productAmountMap, projectProductItemMap);
       Map<String,BigDecimal> map =  bizPurchaseOrderService.calcProductCost(new ArrayList<>(productAmountMap.keySet())).stream().collect(Collectors.toMap(BizPurchaseProductCost::getProductId, v->v.getAmount()));

        result.setItems(productAmountMap.entrySet().stream().map(v->

                new BizSaleProjectCostItem()
                        .setAmount(v.getValue())
                        .setProductId(v.getKey())
                        .setAvgUnitAmount(
                                map.getOrDefault(v.getKey(),BigDecimal.ZERO)
                        )).collect(Collectors.toList())
        );

        result.setProductItems(list);
        result.setReturnOrders(returnOrders);




    return  result;

    }





    private void processDeliveryOrder(List<BizSaleProjectProductItem> list,
                                      HashMap<String, BigDecimal> productAmountMap,
                                      HashMap<String, BizSaleProjectProductItem> projectProductItemMap) {
        list.forEach(item -> {
            // 将产品明细存入映射
            projectProductItemMap.put(item.getId(), item);

            if (ObjectUtil.isEmpty(item.getChildren())) {
                // 普通产品，直接累加数量
                BigDecimal amount = productAmountMap.getOrDefault(item.getProductId(), BigDecimal.ZERO).add(item.getNumber());
                productAmountMap.put(item.getProductId(), amount);
            } else {
                // 组合产品，处理子产品
                item.getChildren().forEach(child -> {
                    BigDecimal amount = productAmountMap.getOrDefault(child.getTargetId(), BigDecimal.ZERO)
                            .add(child.getNumber().multiply(item.getNumber()));
                    productAmountMap.put(child.getTargetId(), amount);
                });
            }
        });
    }

    private void processReturnOrder(List<ReturnOrder> returnOrders,
                                    HashMap<String, BigDecimal> productAmountMap,
                                    HashMap<String, BizSaleProjectProductItem> projectProductItemMap) {
        // 查询退货单
        returnOrders.stream().forEach(returnOrder->{
            returnOrder.getProductList().forEach(product -> {
                // 获取对应的发货单产品明细
                BizSaleProjectProductItem item = projectProductItemMap.get(product.getProjectProductItemId());
                if (item == null) {
                    throw new RuntimeException("退货单中的产品明细不存在: " + product.getProjectProductItemId());
                }

                if (ObjectUtil.isEmpty(item.getChildren())) {
                    // 普通产品，减去数量
                    BigDecimal amount = productAmountMap.getOrDefault(item.getProductId(), BigDecimal.ZERO).subtract(item.getNumber());
                    productAmountMap.put(item.getProductId(), amount);
                } else {
                    // 组合产品，处理子产品
                    item.getChildren().forEach(child -> {
                        BigDecimal amount = productAmountMap.getOrDefault(child.getTargetId(), BigDecimal.ZERO)
                                .subtract(child.getNumber().multiply(item.getNumber()));
                        productAmountMap.put(child.getTargetId(), amount);
                    });
                }
            });
        });


    }


    //获取项目总收款
    private BigDecimal calculateTotalCollected(String projectId) {
        BigDecimal total = BigDecimal.ZERO;
        //查找项目收款记录 返回总收款
        List<BizPaymentRecord> payments = bizPaymentRecordService.queryListByObjectIdAndCategory(projectId,SettlementCategoryEnum.PROJECT_PLAY.getValue());
        for (BizPaymentRecord p : payments) {
            total = total.add(p.getAmount());
        }
        return total;
    }







}
