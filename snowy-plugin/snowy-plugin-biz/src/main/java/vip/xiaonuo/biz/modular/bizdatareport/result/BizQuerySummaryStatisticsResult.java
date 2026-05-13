package vip.xiaonuo.biz.modular.bizdatareport.result;


import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.bizdebitnote.entity.BizDebitNote;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.entity.BizExpenditureRecord;
import vip.xiaonuo.biz.modular.bizpaymentrecord.entity.BizPaymentRecord;
import vip.xiaonuo.biz.modular.org.entity.BizOrg;
import vip.xiaonuo.biz.modular.saleproject.entity.BizSaleProject;
import vip.xiaonuo.biz.modular.settlementaccount.entity.SettlementAccount;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class BizQuerySummaryStatisticsResult {
    BizOrg org ;
    List<SettlementAccount> settlementAccounts = new ArrayList<>();
    List<BizPaymentRecord> paymentRecords = new ArrayList<>();
    List<BizExpenditureRecord> bizExpenditureRecords = new ArrayList<>();
    List<BizSaleProject> bizSaleProjects = new ArrayList<>();

    List<BizDebitNote> bizDebitNotes = new ArrayList<>();

}
