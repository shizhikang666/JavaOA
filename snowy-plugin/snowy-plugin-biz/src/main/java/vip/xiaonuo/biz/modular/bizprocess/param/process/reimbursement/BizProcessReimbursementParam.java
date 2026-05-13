package vip.xiaonuo.biz.modular.bizprocess.param.process.reimbursement;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.bizprocess.param.process.base.BizBaseProcessTreasurerParam;

import java.math.BigDecimal;


@Getter
@Setter
public class BizProcessReimbursementParam extends BizBaseProcessTreasurerParam {




    private  String objectId;

    @NotBlank
    private String amount;

    @NotBlank(message = "银行卡号不能为空")
    private String bankAccount;

    @NotBlank(message = "开户行不能为空")
    private  String bankName;


    @NotBlank(message = "收款人不能为空")
    private  String payer;


    @NotNull(message = "请选择是否使用预支款项")
    private Boolean useAdvancePayment;



}
