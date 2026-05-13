package vip.xiaonuo.biz.modular.bizdatareport.service;

import vip.xiaonuo.biz.modular.bizdatareport.param.BizDataReportQueryParam;
import vip.xiaonuo.biz.modular.bizdatareport.param.BizDataReportSettlementAccountIncomeQuery;
import vip.xiaonuo.biz.modular.bizdatareport.param.BizDataReportSettlementQueryParam;
import vip.xiaonuo.biz.modular.bizdatareport.param.QuerySummaryStatisticsParam;
import vip.xiaonuo.biz.modular.bizdatareport.result.*;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.entity.BizExpenditureRecord;
import vip.xiaonuo.biz.modular.bizpaymentrecord.entity.BizPaymentRecord;
import vip.xiaonuo.biz.modular.bizpurchaseorder.result.BizPurchaseOrderDetail;
import vip.xiaonuo.biz.modular.saleproject.entity.BizSaleProject;

import java.util.List;

public interface BizDataReportService {

     BizQueryBigDataAmountResult queryBigDataReport(BizDataReportQueryParam param);

     BizQueryBigDataAmountResult queryBigDataReport(BizDataReportSettlementAccountIncomeQuery param);
     List<BizSaleProjectResult> queryBizSaleProject(BizDataReportQueryParam param);
     BizQueryBigDataAmountResult   querySaleProjectUnpaidPayment(BizDataReportQueryParam param);

     BizSaleProjectDataResult  queryBigDataReportSaleProject(BizDataReportQueryParam param);

     List<BizExpenditureRecord> queryExpenditureRecord(BizDataReportSettlementQueryParam param);


     List<BizPaymentRecord> queryIncomeRecord(BizDataReportSettlementAccountIncomeQuery param);

      List<BizQuerySummaryStatisticsResult>  querySummaryStatistics(QuerySummaryStatisticsParam param);

     SaleProfitResult getSaleProfitResult(BizDataReportQueryParam param);
     List<BizSaleProject> getSaleProjectList(BizDataReportQueryParam param);


}
