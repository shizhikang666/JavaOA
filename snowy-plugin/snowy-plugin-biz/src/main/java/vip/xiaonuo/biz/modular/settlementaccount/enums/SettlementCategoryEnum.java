package vip.xiaonuo.biz.modular.settlementaccount.enums;

import lombok.Getter;
import vip.xiaonuo.common.exception.CommonException;

@Getter
public enum SettlementCategoryEnum {


    HistoricalKickbacks("HistoricalKickbacks","历史回扣"),
    HistoricalBusinessTripReimbursement("HistoricalBusinessTripReimbursement","以往出差报销"),
    PROJECT_PLAY("PROJECT_PLAY","项目收款"),
    INTEREST_INCOME("INTEREST_INCOME","利息收入"),
    dealings("dealings","往来"),
    OTHER("OTHER","其他收入"),
    Collection("Collection","代收款"),
    LoanRepayment("LoanRepayment","(借款/代付)还款"),
    GOODS_EXPENDITURE("GOODS_EXPENDITURE","采购成本"),
    CUSTOMER_REBATE("CUSTOMER_REBATE","客户回扣"),
    WELFARE_EXPENSES("WELFARE_EXPENSES","福利费用"),
    TravelExpenses("TravelExpenses","出差费用"),
    promotionExpenses("promotionExpenses","推广费用"),
    EntertainmentExpenses("EntertainmentExpenses","招待费用"),
    Posting_fee("Posting-fee","过账费用"),
    Salary_expenses("Salary-expenses","工资费用"),
    ExpressLogistics("ExpressLogistics","快递物流"),
    R_D_expenses("R&D-expenses","研发费用"),
    providentFundSocialSecurity("providentFundSocialSecurity","社保/公积金"),
    maintenance("maintenance","维修费用"),
    brand_promotion_expenses("brand-promotion-expenses","品宣费用"),
    fixedAssets("fixedAssets","固定资产"),
    repayment("repayment","代收款还款"),
    loan("loan","借款"),
    proxyPayment("proxyPayment","代付款"),
    bankCharges("bankCharges","银行手续费"),
    Other_ategories("Other-ategories","其他类目"),
    ProjectSecurityDeposit("ProjectSecurityDeposit","项目保证金"),
    ReturnAndRefund("ReturnAndRefund","退货退款"),
    Tax_expenses("Tax-expenses","税务费用"),
    company_consulting_fee("company-consulting-fee","公司咨询费"),
    office_costs("office_costs","办公成本"),
    Rental_cost("Rental-cost","房租成本"),
    PreviousUnpaidPayments("PreviousUnpaidPayments","以往未回款回款"),
    ProcurementFreight("ProcurementFreight","采购运费"),
    ProductIncentiveFee("Product-Incentive-Fee","产品奖励费"),
    OTHERReconciliationIncome("OTHER/ReconciliationIncome","其他收入-对账收入"),
    OTHERCertifiedPayment("OTHER/CertifiedPayment","其他收入认证打款"),
    WithdrawTheBiBond("OTHER/WithdrawTheBiBond","收回投标保证金"),
    PurchaseRefunds("OTHER/purchaseRefunds","其他收入-采购退款"),
    PreviousRepaymentIOfPersonalLoans("PreviousRepaymentIOfPersonalLoans","以往个人借款回款");











    private final String value;
    private final String name;
    SettlementCategoryEnum(String value, String name) {
        this.value = value;
        this.name = name;
    }

    public static void validate(String value) {

    }

    public static String getNameByValue(String value) {
        for (SettlementCategoryEnum enumObj : SettlementCategoryEnum.values()) {
            if (enumObj.getValue().equals(value)) {
                return enumObj.getName();
            }

        }
        throw new CommonException("未找到对应的分类：{}", value);
    }


}
