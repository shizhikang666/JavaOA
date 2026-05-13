package vip.xiaonuo.biz.modular.bizprocess.param.process.payment;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.bizprocess.param.process.base.BizBaseProcessTreasurerParam;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
public class BizPaymentParam  extends BizBaseProcessTreasurerParam {

    @NotBlank
    private String amount;

    private  String objectId;

    @NotNull(message = "结算分类")
    private  String settlementCategory;
    @NotNull(message = "结算账户")
    private  String accountId;

    @NotNull
    private Date payerTime;

}
