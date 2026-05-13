package vip.xiaonuo.biz.modular.bizdatareport.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.fhs.core.trans.anno.IgnoreTrans;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.bizdatareport.param.BizDataReportQueryParam;
import vip.xiaonuo.biz.modular.bizdatareport.param.BizDataReportSettlementAccountIncomeQuery;
import vip.xiaonuo.biz.modular.bizdatareport.param.BizDataReportSettlementQueryParam;
import vip.xiaonuo.biz.modular.bizdatareport.param.QuerySummaryStatisticsParam;
import vip.xiaonuo.biz.modular.bizdatareport.result.*;
import vip.xiaonuo.biz.modular.bizdatareport.service.BizDataReportService;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.entity.BizExpenditureRecord;
import vip.xiaonuo.biz.modular.bizpaymentrecord.entity.BizPaymentRecord;
import vip.xiaonuo.biz.modular.saleproject.entity.BizSaleProject;
import vip.xiaonuo.common.pojo.CommonResult;

import java.util.List;


@Tag(name="数据统计")
@RestController
@Validated
public class BizDataReportController {
    @Resource
    BizDataReportService bizDataReportService;

    @Operation(summary = "大数据集合指定范围的成交项目总金额")
    @SaCheckPermission("/biz/bizdatareport/saleproject")
    @PostMapping("/biz/bizdatareport/saleproject")
    public CommonResult<BizQueryBigDataAmountResult> querySaleProjectAmount(@RequestBody @Valid BizDataReportQueryParam param) {
        return CommonResult.data(  bizDataReportService.queryBigDataReport(param));
    }


    @Operation(summary = "大数据集合成交数据统计")
    @SaCheckPermission("/biz/bizdatareport/saleproject/list")
    @PostMapping("/biz/bizdatareport/saleproject/list")
    public CommonResult<List<BizSaleProjectResult>> querySaleProjectList(@RequestBody @Valid BizDataReportQueryParam param) {
        return CommonResult.data(  bizDataReportService.queryBizSaleProject(param));
    }






    @Operation(summary = "大数据查询本月销售数据总览")
    @SaCheckPermission("/biz/bizdatareport/saleproject/report")
    @PostMapping("/biz/bizdatareport/saleproject/report")
    public CommonResult<BizSaleProjectDataResult> querySaleProjectReport(@RequestBody @Valid BizDataReportQueryParam param) {
        return CommonResult.data(  bizDataReportService.queryBigDataReportSaleProject(param));
    }










    @Operation(summary = "大数据集合查询账户收入数据统计")
    @SaCheckPermission("/biz/bizdatareport/settlement/income")
    @PostMapping("/biz/bizdatareport/settlement/income")
    public CommonResult<List<BizPaymentRecord>> querySettlementAccountIncome(@RequestBody @Valid BizDataReportSettlementAccountIncomeQuery param) {
        return CommonResult.data(  bizDataReportService.queryIncomeRecord(param));
    }


    @Operation(summary = "大数据集合查询销售项目未回款")
    @SaCheckPermission("/biz/bizdatareport/saleproject/UnpaidPayment")
    @PostMapping("/biz/bizdatareport/saleproject/UnpaidPayment")
    public CommonResult<BizQueryBigDataAmountResult> querySaleProjectUnpaidPaymentAmount(@RequestBody @Valid BizDataReportQueryParam param) {
        return CommonResult.data(  bizDataReportService.querySaleProjectUnpaidPayment(param));
    }


    @SaCheckPermission("/biz/bizdatareport/settlement/expenses")
    @Operation(summary = "大数据查询指定组织旗下的结算账户支出记录")
    @PostMapping("/biz/bizdatareport/settlement/expenses")
    public  CommonResult<List<BizExpenditureRecord>> queryExpensesData(@RequestBody @Valid BizDataReportSettlementQueryParam param) {
            return   CommonResult.data(bizDataReportService.queryExpenditureRecord(param));
    }


    @SaCheckPermission("/biz/bizdatareport/saleProfit")
    @Operation(summary = "大数据汇总统计利润率")
    @PostMapping("/biz/bizdatareport/saleProfit")
    @IgnoreTrans
    public  CommonResult<SaleProfitResult> querySaleProfitReport(@RequestBody @Valid BizDataReportQueryParam param){
        return   CommonResult.data(bizDataReportService.getSaleProfitResult(param));
    }

    @SaCheckPermission("/biz/bizdatareport/saleProjectList/details")
    @Operation(summary = "大数据汇总统计成交项目详情")
    @PostMapping("/biz/bizdatareport/saleProjectList/details")

    public  CommonResult<List<BizSaleProject>> querySaleProject(@RequestBody @Valid BizDataReportQueryParam param){
        return   CommonResult.data(bizDataReportService.getSaleProjectList(param));
    }

    @SaCheckPermission("/biz/bizdatareport/summary/statistics")
    @Operation(summary = "大数据汇总统计")
    @PostMapping("/biz/bizdatareport/summary/statistics")
    public  CommonResult<List<BizQuerySummaryStatisticsResult>> querySummaryStatistics(@RequestBody @Valid QuerySummaryStatisticsParam param){
        return   CommonResult.data(bizDataReportService.querySummaryStatistics(param));
    }









}
