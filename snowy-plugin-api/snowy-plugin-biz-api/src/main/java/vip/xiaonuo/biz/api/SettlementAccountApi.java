package vip.xiaonuo.biz.api;

public interface SettlementAccountApi {
    void fixSettlementAccountOrg();

    /**
     * 归档结算账户最近余额
     */
    void  settlementAccountArchiveAmount();

    void fixSettlementPaymentExpendituresOrgAndUser();

}
