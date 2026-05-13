package vip.xiaonuo.biz.modular.bizdatareport.service.impl;


import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.modular.bizdatareport.enmus.BizDataReportEnum;
import vip.xiaonuo.biz.modular.bizdatareport.param.BizDataReportQueryParam;
import vip.xiaonuo.biz.modular.bizdatareport.param.BizDataReportSettlementAccountIncomeQuery;
import vip.xiaonuo.biz.modular.bizdatareport.param.BizDataReportSettlementQueryParam;
import vip.xiaonuo.biz.modular.bizdatareport.param.QuerySummaryStatisticsParam;
import vip.xiaonuo.biz.modular.bizdatareport.result.*;
import vip.xiaonuo.biz.modular.bizdatareport.service.BizDataReportService;
import vip.xiaonuo.biz.modular.bizdebitnote.entity.BizDebitNote;
import vip.xiaonuo.biz.modular.bizdebitnote.service.BizDebitNoteService;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.entity.BizExpenditureRecord;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.service.BizExpenditureRecordService;
import vip.xiaonuo.biz.modular.bizpaymentrecord.entity.BizPaymentRecord;
import vip.xiaonuo.biz.modular.bizpaymentrecord.service.BizPaymentRecordService;
import vip.xiaonuo.biz.modular.bizproduct.entity.BizProduct;
import vip.xiaonuo.biz.modular.bizproduct.enums.BizProductCategoryEnum;
import vip.xiaonuo.biz.modular.bizproduct.service.BizProductService;
import vip.xiaonuo.biz.modular.bizpurchaseorder.entity.BizPurchaseOrder;
import vip.xiaonuo.biz.modular.bizpurchaseorder.entity.BizPurchaseOrderItem;
import vip.xiaonuo.biz.modular.bizpurchaseorder.enums.BizPurchaseOrderSettlementEnum;
import vip.xiaonuo.biz.modular.bizpurchaseorder.service.BizPurchaseOrderItemService;
import vip.xiaonuo.biz.modular.bizpurchaseorder.service.BizPurchaseOrderService;
import vip.xiaonuo.biz.modular.org.entity.BizOrg;
import vip.xiaonuo.biz.modular.org.enums.BizOrgCategoryEnum;
import vip.xiaonuo.biz.modular.org.param.BizOrgQueryParam;
import vip.xiaonuo.biz.modular.org.service.BizOrgService;
import vip.xiaonuo.biz.modular.returnorder.entity.ReturnOrder;
import vip.xiaonuo.biz.modular.returnorder.service.ReturnOrderService;
import vip.xiaonuo.biz.modular.saleproject.entity.BizSaleProject;
import vip.xiaonuo.biz.modular.saleproject.service.BizSaleProjectService;
import vip.xiaonuo.biz.modular.saleprojectproductitem.entity.BizSaleProjectProductItem;
import vip.xiaonuo.biz.modular.saleprojectproductitem.service.BizSaleProjectProductItemService;
import vip.xiaonuo.biz.modular.settlementaccount.entity.SettlementAccount;
import vip.xiaonuo.biz.modular.settlementaccount.service.SettlementAccountService;
import vip.xiaonuo.biz.modular.user.param.BizUserQueryParam;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.common.exception.CommonException;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

@Service
public class BizDataReportServiceImp  implements BizDataReportService {
    @Resource
    BizSaleProjectService bizSaleProjectService;

    @Resource
    BizPaymentRecordService bizPaymentRecordService;

    @Resource
    SettlementAccountService  settlementAccountService;

    @Resource
    BizExpenditureRecordService bizExpenditureRecordService;



    @Resource
    BizSaleProjectProductItemService bizSaleProjectProductItemService;


    @Resource
    BizPurchaseOrderService bizPurchaseOrderService;


    @Resource
    BizPurchaseOrderItemService bizPurchaseOrderItemService;


    @Resource
    BizDebitNoteService bizDebitNoteService;


    @Resource
    ReturnOrderService returnOrderService;


    @Resource
    BizOrgService bizOrgService;


    @Resource
    BizProductService bizProductService;


    @Resource
    BizUserService bizUserService;


    @Override
    public BizQueryBigDataAmountResult queryBigDataReport(BizDataReportQueryParam param) {

        QueryWrapper<BizSaleProject> queryWrapper = new QueryWrapper<>();
        queryWrapper.checkSqlInjection();
        // 校验数据范围
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            //关联项目负责人所属机构
            queryWrapper.lambda().in(BizSaleProject::getOrg,loginUserDataScope);
        } else {
            //只能看到我负责的客户id，不能看到我创建的
            queryWrapper.lambda().eq(BizSaleProject::getUser, StpUtil.getLoginIdAsString());
        }
        if(ObjectUtil.isNotEmpty(param.getStartCreateTime()) && ObjectUtil.isNotEmpty(param.getEndCreateTime())) {
            queryWrapper.lambda().between(BizSaleProject::getCompletionDate, param.getStartCreateTime(), param.getEndCreateTime());
        }
        queryWrapper.lambda().notIn(BizSaleProject::getProjectState, BizDataReportEnum.SALE_PROJECT_NOT_DEAL_STATE.getValue());
        queryWrapper.lambda().select(BizSaleProject::getTotalPrice);


        if(ObjectUtil.isNotEmpty(param.getOrgId())){

         List<String> queryIds=   bizOrgService.getChildListById(bizOrgService.getAllOrgList(),param.getOrgId(),true).stream().map(BizOrg::getId).collect(Collectors.toList());
         queryWrapper.lambda().in(BizSaleProject::getOrg,queryIds);
        }

        BizQueryBigDataAmountResult result = new BizQueryBigDataAmountResult();
        AtomicReference<BigDecimal> totalAmount = new AtomicReference<>(BigDecimal.ZERO);

        try {
            // 使用parallelStream并行处理
            bizSaleProjectService.list(queryWrapper).parallelStream().forEach(v -> {
                totalAmount.updateAndGet(current -> current.add(v.getTotalPrice()));
            });
        } catch (Exception e) {
            // 异常处理逻辑
            e.printStackTrace();
        }

        result.setAmount(totalAmount.get());

        return result;




    }

    @Override
    public BizQueryBigDataAmountResult queryBigDataReport(BizDataReportSettlementAccountIncomeQuery param) {
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        QueryWrapper<SettlementAccount> settlementAccountQueryWrapper = new QueryWrapper<>();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            //关联项目负责人所属机构
            settlementAccountQueryWrapper.lambda().in(SettlementAccount::getOrg,loginUserDataScope);
        } else {
            //只能看到我负责的客户id，不能看到我创建的
            settlementAccountQueryWrapper.lambda().eq(SettlementAccount::getCreateUser, StpUtil.getLoginIdAsString());
        }
        settlementAccountQueryWrapper.lambda().select(SettlementAccount::getId);
        List<String>  settlementAccountIds =       settlementAccountService.list(settlementAccountQueryWrapper).stream().map(SettlementAccount::getId).collect(Collectors.toList());

        QueryWrapper<BizPaymentRecord> bizPaymentRecordQueryWrapper = new QueryWrapper<>();
        if(ObjectUtil.isNotEmpty(param.getCategory())){
            bizPaymentRecordQueryWrapper.lambda().eq(BizPaymentRecord::getSettlementCategory,param.getCategory());
        }
        if(ObjectUtil.isNotEmpty(param.getStartCreateTime()) && ObjectUtil.isNotEmpty(param.getEndCreateTime())) {
            bizPaymentRecordQueryWrapper.lambda().between(BizPaymentRecord::getCreateTime, param.getStartCreateTime(), param.getEndCreateTime());
         }
        bizPaymentRecordQueryWrapper.lambda().in(BizPaymentRecord::getTargetId,settlementAccountIds);
        bizPaymentRecordQueryWrapper.lambda().select(BizPaymentRecord::getAmount);
        BizQueryBigDataAmountResult result = new BizQueryBigDataAmountResult();
        AtomicReference<BigDecimal> totalAmount = new AtomicReference<>(BigDecimal.ZERO);
        try {
            // 使用parallelStream并行处理
            bizPaymentRecordService.list(bizPaymentRecordQueryWrapper).parallelStream().forEach(v -> {
                totalAmount.updateAndGet(current -> current.add(v.getAmount()));
            });
        } catch (Exception e) {
            // 异常处理逻辑
            e.printStackTrace();
        }

        result.setAmount(totalAmount.get());

        return result;

    }

    @Override
    public List<BizSaleProjectResult> queryBizSaleProject(BizDataReportQueryParam param) {
        QueryWrapper<BizSaleProject> queryWrapper = new QueryWrapper<>();
        queryWrapper.checkSqlInjection();
        // 校验数据范围
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            //关联项目负责人所属机构
            queryWrapper.lambda().in(BizSaleProject::getOrg,loginUserDataScope);
        } else {
            //只能看到我负责的客户id，不能看到我创建的
            queryWrapper.lambda().eq(BizSaleProject::getUser, StpUtil.getLoginIdAsString());
        }
        if(ObjectUtil.isNotEmpty(param.getStartCreateTime()) && ObjectUtil.isNotEmpty(param.getEndCreateTime())) {
            queryWrapper.lambda().between(BizSaleProject::getCompletionDate, param.getStartCreateTime(), param.getEndCreateTime());
        }
        queryWrapper.lambda().notIn(BizSaleProject::getProjectState, BizDataReportEnum.SALE_PROJECT_NOT_DEAL_STATE.getValue());
        queryWrapper.lambda().
                select(BizSaleProject::getTotalPrice,
                        BizSaleProject::getTotalReturnAmount,
                        BizSaleProject::getTotalRefundAmount,
                        BizSaleProject::getCreateTime,
                        BizSaleProject::getAmountCollected,
                        BizSaleProject::getRebateAmount,
                        BizSaleProject::getCompletionDate,
                        BizSaleProject::getUser
                );

        if(ObjectUtil.isNotEmpty(param.getOrgId())){
            List<String> queryIds=   bizOrgService.getChildListById(bizOrgService.getAllOrgList(),param.getOrgId(),true).stream().map(BizOrg::getId).collect(Collectors.toList());
            queryWrapper.lambda().in(BizSaleProject::getOrg,queryIds);
        }



        if(ObjectUtil.isNotEmpty(param.getHeadName())){
              List<String> userIds=   bizUserService.queryUser(new BizUserQueryParam().setName(param.getHeadName()));


              if(ObjectUtil.isEmpty(userIds)){
                  return  ListUtil.empty();
              }

                queryWrapper.lambda().in(BizSaleProject::getUser,userIds);
        }

       List<BizSaleProject> list = bizSaleProjectService.list(queryWrapper);

        if(ObjectUtil.isEmpty(list)){
            return ListUtil.empty();
        }




        return   BeanUtil.copyToList(list,BizSaleProjectResult.class);
    }

    @Override
    public BizQueryBigDataAmountResult querySaleProjectUnpaidPayment(BizDataReportQueryParam param) {
        QueryWrapper<BizSaleProject> queryWrapper = new QueryWrapper<>();
        queryWrapper.checkSqlInjection();
        // 校验数据范围
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            //关联项目负责人所属机构
            queryWrapper.lambda().in(BizSaleProject::getOrg,loginUserDataScope);
        } else {
            //只能看到我负责的客户id，不能看到我创建的
            queryWrapper.lambda().eq(BizSaleProject::getUser, StpUtil.getLoginIdAsString());
        }
        if(ObjectUtil.isNotEmpty(param.getStartCreateTime()) && ObjectUtil.isNotEmpty(param.getEndCreateTime())) {
            queryWrapper.lambda().between(BizSaleProject::getCompletionDate, param.getStartCreateTime(), param.getEndCreateTime());
        }

        if(ObjectUtil.isNotEmpty(param.getOrgId())){
            List<String> queryIds=   bizOrgService.getChildListById(bizOrgService.getAllOrgList(),param.getOrgId(),true).stream().map(BizOrg::getId).collect(Collectors.toList());
            queryWrapper.lambda().in(BizSaleProject::getOrg,queryIds);
        }


        queryWrapper.lambda().notIn(BizSaleProject::getProjectState, BizDataReportEnum.SALE_PROJECT_NOT_DEAL_STATE.getValue());
        //查询已成交未回款的项目
        queryWrapper.lambda().in(BizSaleProject::getPlayState,BizDataReportEnum.SALE_PROJECT_NOT_PLAY.getValue());
        
        queryWrapper.lambda().select(BizSaleProject::getTotalPrice,BizSaleProject::getAmountCollected,BizSaleProject::getTotalReturnAmount);
        BizQueryBigDataAmountResult result = new BizQueryBigDataAmountResult();
        AtomicReference<BigDecimal> totalAmount = new AtomicReference<>(BigDecimal.ZERO);

        try {
            // 使用parallelStream并行处理
            bizSaleProjectService.list(queryWrapper).parallelStream().forEach(v -> {
                totalAmount.updateAndGet(current -> current.add(v.getTotalPrice().subtract(v.getAmountCollected().subtract(v.getTotalReturnAmount()))));
            });
        } catch (Exception e) {
            // 异常处理逻辑
            e.printStackTrace();
        }

        result.setAmount(totalAmount.get());

        return result;


    }

    @Override
    public BizSaleProjectDataResult queryBigDataReportSaleProject(BizDataReportQueryParam param) {
        QueryWrapper<BizSaleProject> queryWrapper = new QueryWrapper<>();
        queryWrapper.checkSqlInjection();
        // 校验数据范围
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            //关联项目负责人所属机构
            queryWrapper.lambda().in(BizSaleProject::getOrg,loginUserDataScope);
        } else {
            //只能看到我负责的客户id，不能看到我创建的
            queryWrapper.lambda().eq(BizSaleProject::getUser, StpUtil.getLoginIdAsString());
        }
        if(ObjectUtil.isNotEmpty(param.getStartCreateTime()) && ObjectUtil.isNotEmpty(param.getEndCreateTime())) {
            queryWrapper.lambda().and(v -> {
                v.between(BizSaleProject::getCreateTime, param.getStartCreateTime(), param.getEndCreateTime())
                        .or(o -> o.between(BizSaleProject::getCompletionDate, param.getStartCreateTime(), param.getEndCreateTime()));
            });


        }
        if(ObjectUtil.isNotEmpty(param.getOrgId())){
            queryWrapper.lambda().in(BizSaleProject::getOrg, bizOrgService.getChildListById(bizOrgService.getAllOrgList(),param.getOrgId(),true).stream().map(BizOrg::getId).collect(Collectors.toList()));
        }
        queryWrapper.lambda().select(BizSaleProject::getPlayState,BizSaleProject::getProjectState,BizSaleProject::getCompletionDate,BizSaleProject::getCreateTime);
        BizSaleProjectDataResult result = new BizSaleProjectDataResult();
        result.setList(BeanUtil.copyToList(bizSaleProjectService.list(queryWrapper), BizSaleProjectDataResult.BizDataReportSaleProjectItem.class));
        return result ;
    }

    @Override
    public List<BizExpenditureRecord> queryExpenditureRecord(BizDataReportSettlementQueryParam param) {

        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        QueryWrapper<BizExpenditureRecord> expenditureRecordQueryWrapper = new QueryWrapper<>();
        if(ObjectUtil.isNotEmpty(param.getOrgId())){
            expenditureRecordQueryWrapper.lambda().in(BizExpenditureRecord::getOrg,bizOrgService.
                    getChildListById(bizOrgService.getAllOrgList(),param.getOrgId(),true)
                    .stream().map(BizOrg::getId).collect(Collectors.toList()));
        }
        if(ObjectUtil.isNotEmpty(loginUserDataScope)){
            expenditureRecordQueryWrapper.lambda().in(BizExpenditureRecord::getOrg,loginUserDataScope);
        }else {
            expenditureRecordQueryWrapper.lambda().eq(BizExpenditureRecord::getUser,StpLoginUserUtil.getLoginUser().getId());
        }

        if(ObjectUtil.isNotEmpty(param.getStartCreateTime()) && ObjectUtil.isNotEmpty(param.getEndCreateTime())) {
            expenditureRecordQueryWrapper.lambda().between(BizExpenditureRecord::getPayerTime, param.getStartCreateTime(), param.getEndCreateTime());
        }
       return bizExpenditureRecordService.list(expenditureRecordQueryWrapper);
    }

    @Override
    public List<BizPaymentRecord> queryIncomeRecord(BizDataReportSettlementAccountIncomeQuery param) {

        QueryWrapper<BizPaymentRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BizPaymentRecord::getSettlementCategory, param.getCategory());

        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        QueryWrapper<BizPaymentRecord> paymentRecordQueryWrapper = new QueryWrapper<>();

        if(ObjectUtil.isNotEmpty(param.getCategory())){
            paymentRecordQueryWrapper.lambda().eq(BizPaymentRecord::getSettlementCategory,param.getCategory());
        }
       if(ObjectUtil.isNotEmpty(param.getOrgId())){
            paymentRecordQueryWrapper.lambda().
                    in(BizPaymentRecord::getOrg,bizOrgService.
                            getChildListById(bizOrgService.getAllOrgList(),param.getOrgId(),true)
                            .stream().map(BizOrg::getId).collect(Collectors.toList()));

        }

       if(ObjectUtil.isNotEmpty(loginUserDataScope)){
           paymentRecordQueryWrapper.lambda().in(BizPaymentRecord::getOrg,loginUserDataScope);
       }else {
            paymentRecordQueryWrapper.lambda().eq(BizPaymentRecord::getUser,StpLoginUserUtil.getLoginUser().getId());
       }



        if(ObjectUtil.isNotEmpty(param.getStartCreateTime()) && ObjectUtil.isNotEmpty(param.getEndCreateTime())) {
            paymentRecordQueryWrapper.lambda().between(BizPaymentRecord::getPayerTime, param.getStartCreateTime(), param.getEndCreateTime());
        }
        return bizPaymentRecordService.list(paymentRecordQueryWrapper);



    }

    @Override
    public List<BizQuerySummaryStatisticsResult> querySummaryStatistics(QuerySummaryStatisticsParam param) {
        List<String> orgIds =   StpLoginUserUtil.getLoginUserDataScope();
        BizOrgQueryParam param1 =    new BizOrgQueryParam();
        param1.setIds(orgIds);
        List<BizOrg> bizOrgs =    bizOrgService.queryList(param1).stream().filter(v->{
             return v.getCategory().equals(BizOrgCategoryEnum.COMPANY.getValue());
        }).collect(Collectors.toList());
        if(ObjectUtil.isEmpty(bizOrgs)){
             throw  new CommonException("没有权限查看数据汇总!");
        }
       List<BizOrg> allOrg = bizOrgService.getAllOrgList();
        return bizOrgs.stream().map(v->{
                   //返回个个公司的数据汇总全部交由前端处理
                    List<String> dataScope = bizOrgService.getChildListById(allOrg, v.getId(), true).stream().map(BizOrg::getId).collect(Collectors.toList());
                    QueryWrapper<BizSaleProject> queryWrapper = new QueryWrapper<>();
                 //   Date startDate = DateUtil.beginOfYear(param.getYear());
                    Date endDate =  DateUtil.endOfYear(param.getYear());
                    queryWrapper.lambda().
                            in(BizSaleProject::getProjectState,BizDataReportEnum.SALE_PROJECT_DEAL_STATE.getValue()).
                            in(BizSaleProject::getOrg,dataScope).le(BizSaleProject::getCompletionDate,endDate);
                    List<BizSaleProject> bizSaleProjects =    bizSaleProjectService.list(queryWrapper);
                    QueryWrapper<SettlementAccount> settlementAccountQueryWrapper = new QueryWrapper<>();
                    settlementAccountQueryWrapper.lambda().in(SettlementAccount::getOrg,dataScope);
                    List<SettlementAccount> settlementAccounts = settlementAccountService.list(settlementAccountQueryWrapper);
                    BizQuerySummaryStatisticsResult bizQuerySummaryStatisticsResult = new BizQuerySummaryStatisticsResult();
                    if(ObjectUtil.isNotEmpty(settlementAccounts)){
                        QueryWrapper<BizExpenditureRecord> bizExpenditureRecordQueryWrapper = new QueryWrapper<>();
                        bizExpenditureRecordQueryWrapper.lambda().in(BizExpenditureRecord::getTargetId,settlementAccounts.stream().map(SettlementAccount::getId).collect(Collectors.toList()));
                        bizExpenditureRecordQueryWrapper.lambda().le(BizExpenditureRecord::getPayerTime,endDate)
                                .orderByAsc(BizExpenditureRecord::getPayerTime);
                        QueryWrapper<BizPaymentRecord> bizPaymentRecordQueryWrapper = new QueryWrapper<>();
                        bizPaymentRecordQueryWrapper.lambda().in(BizPaymentRecord::getTargetId,settlementAccounts.stream().map(SettlementAccount::getId).collect(Collectors.toList()));
                        bizPaymentRecordQueryWrapper.lambda().le(BizPaymentRecord::getPayerTime,endDate)
                                .orderByAsc(BizPaymentRecord::getPayerTime);
                        bizQuerySummaryStatisticsResult.setBizExpenditureRecords(  bizExpenditureRecordService.list(bizExpenditureRecordQueryWrapper));
                        bizQuerySummaryStatisticsResult.setPaymentRecords(bizPaymentRecordService.list(bizPaymentRecordQueryWrapper));
                        bizQuerySummaryStatisticsResult.setSettlementAccounts(settlementAccounts);
                    }
                    QueryWrapper<BizDebitNote> bizDebitNoteQueryWrapper = new QueryWrapper<>();
                    bizDebitNoteQueryWrapper.lambda().in(BizDebitNote::getOrg,dataScope).le(BizDebitNote::getCreateTime,endDate);
                    List<BizDebitNote> bizDebitNotes = bizDebitNoteService.list(bizDebitNoteQueryWrapper);
                    if(ObjectUtil.isNotEmpty(bizDebitNotes)){
                        bizQuerySummaryStatisticsResult.setBizDebitNotes(bizDebitNotes);
                    }



                    bizQuerySummaryStatisticsResult.setBizSaleProjects(bizSaleProjects);
                    bizQuerySummaryStatisticsResult.setOrg(v);



                    return  bizQuerySummaryStatisticsResult;



        }).collect(Collectors.toList());
    }

    @Override
    public SaleProfitResult getSaleProfitResult(BizDataReportQueryParam param) {
        // 查询销售项目
        List<BizSaleProject> projectList = querySaleProjects(param);
        // 查询采购订单
        List<BizPurchaseOrder> bizPurchaseOrders = queryPurchaseOrders();


        //查询所有产品
        List<BizProduct> bizProducts = queryProducts();

        // 封装结果
        SaleProfitResult result = new SaleProfitResult();
        result.setProjectlist(projectList);
        result.setBizProducts(bizProducts);
        result.setOrderList(bizPurchaseOrders);
        return result;
    }

    @Override
    public List<BizSaleProject> getSaleProjectList(BizDataReportQueryParam param) {
        // 查询销售项目
        return querySaleProjects(param);
    }

    private List<BizSaleProject> querySaleProjects(BizDataReportQueryParam param) {
        LambdaQueryWrapper<BizSaleProject> queryWrapper = new LambdaQueryWrapper<>();

        // 根据组织 ID 过滤
        if (ObjectUtil.isNotEmpty(param.getOrgId())) {
            List<String> orgIds = bizOrgService.getChildListById(bizOrgService.getAllOrgList(), param.getOrgId(), true).
                    stream().map(BizOrg::getId).collect(Collectors.toList());
            queryWrapper.in(BizSaleProject::getOrg, orgIds);
        }

        // 根据数据权限过滤
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if (ObjectUtil.isNotEmpty(loginUserDataScope)) {
            queryWrapper.in(BizSaleProject::getOrg, loginUserDataScope);
        } else {
            queryWrapper.eq(BizSaleProject::getUser, StpUtil.getLoginIdAsString());
        }

        // 根据创建时间范围过滤
        if (ObjectUtil.isNotEmpty(param.getStartCreateTime()) && ObjectUtil.isNotEmpty(param.getEndCreateTime())) {
            queryWrapper.between(BizSaleProject::getCompletionDate, param.getStartCreateTime(), param.getEndCreateTime());
        }

        // 过滤项目状态
        queryWrapper.in(BizSaleProject::getProjectState, BizDataReportEnum.SALE_PROJECT_DEAL_STATE.getValue());

        // 查询销售项目
        List<BizSaleProject> projectList = bizSaleProjectService.list(queryWrapper);

        // 批量查询关联数据
        List<String> projectIds = projectList.stream().map(BizSaleProject::getId).collect(Collectors.toList());
        Map<String, List<BizSaleProjectProductItem>> productMap = bizSaleProjectProductItemService.listInProjectId(projectIds)
                .stream()
                .collect(Collectors.groupingBy(BizSaleProjectProductItem::getProjectId));



        Map<String, List<ReturnOrder>> returnOrderMap = returnOrderService.queryByProjectIds(projectIds)
                .stream()
                .collect(Collectors.groupingBy(ReturnOrder::getProjectId));

        // 设置关联数据
        projectList.forEach(project -> {
            project.setProductList(productMap.getOrDefault(project.getId(), Collections.emptyList()));
            project.setReturnOrders(returnOrderMap.getOrDefault(project.getId(), Collections.emptyList()));
        });

        return projectList;
    }

    private List<BizPurchaseOrder> queryPurchaseOrders() {
        LambdaQueryWrapper<BizPurchaseOrder> queryWrapper = new LambdaQueryWrapper<>();
        // 根据数据权限过滤
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if (ObjectUtil.isNotEmpty(loginUserDataScope)) {
            queryWrapper.in(BizPurchaseOrder::getOrg, loginUserDataScope);
        } else {
            queryWrapper.eq(BizPurchaseOrder::getCreateUser, StpUtil.getLoginIdAsString());
        }

        // 过滤结算状态
        queryWrapper.eq(BizPurchaseOrder::getSettlementStatus, BizPurchaseOrderSettlementEnum.COMPLETED.getValue());

        // 查询采购订单
        List<BizPurchaseOrder> bizPurchaseOrders = bizPurchaseOrderService.list(queryWrapper);

        // 批量查询关联数据
        Set<String> orderIds = bizPurchaseOrders.stream().map(BizPurchaseOrder::getId).collect(Collectors.toSet());

        QueryWrapper<BizPurchaseOrderItem> queryWrapper1 = new QueryWrapper<>();
        queryWrapper1.lambda().in(BizPurchaseOrderItem::getPurchaseOrderId,orderIds);

        Map<String, List<BizPurchaseOrderItem>> orderItemMap = bizPurchaseOrderItemService.list(queryWrapper1)
                .stream()
                .collect(Collectors.groupingBy(BizPurchaseOrderItem::getPurchaseOrderId));

        // 设置关联数据
        bizPurchaseOrders.forEach(order -> {
            order.setOrderItems(orderItemMap.getOrDefault(order.getId(), Collections.emptyList()));
        });

        return bizPurchaseOrders;
    }

    private List<BizProduct> queryProducts() {
        LambdaQueryWrapper<BizProduct> queryWrapper = new LambdaQueryWrapper<>();
//        // 根据数据权限过滤
//        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
//        if (ObjectUtil.isNotEmpty(loginUserDataScope)) {
//            queryWrapper.in(BizProduct::getOrg, loginUserDataScope);
//        } else {
//            queryWrapper.eq(BizProduct::getCreateUser, StpUtil.getLoginIdAsString());
//        }
        queryWrapper.eq(BizProduct::getProductCategory, BizProductCategoryEnum.SINGLE_PRODUCT.getValue());
        return bizProductService.list();
    }

}
