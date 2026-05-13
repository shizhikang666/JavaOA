package vip.xiaonuo.biz.modular.settlementaccount.param;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
public class SettlementAccountCorrectParam {

    /** 对象编号 */
    @Schema(description = "对象编号")
    private String objectId;

    /** 支出账号编号 */
    @Schema(description = "支出账号编号")
    @NotBlank
    private String targetId;

    /** 流水编号 */
//    @Schema(description = "流水编号")
//    private String serialId;

    /** 流程实例编号 */
//    @Schema(description = "流程实例编号")
//    private String processId;

    /** 结算分类 */
    @Schema(description = "结算分类")
    @NotBlank
    private String settlementCategory;

    /** 收款人 */
    @Schema(description = "打款人")
    @NotBlank
    private String payer;

    /** 开户行 */
    @Schema(description = "开户行")
    private String bankName;

    /** 银行账户 */
    @Schema(description = "银行账户")
    private String bankAccount;

    /** 备注 */
    @Schema(description = "备注")
    private String remark;

    /** 付款时间 */
    @Schema(description = "付款时间")
    @NotNull
    private Date payerTime;

    /** 支出金额 */
    @Schema(description = "支出金额")
    @DecimalMin(value = "0", inclusive = false,message = "支出金额不能小于等于0")
    private BigDecimal amount;

}
