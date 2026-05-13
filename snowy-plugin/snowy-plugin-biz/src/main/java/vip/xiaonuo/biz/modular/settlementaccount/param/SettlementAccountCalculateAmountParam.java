package vip.xiaonuo.biz.modular.settlementaccount.param;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonTenantEntity;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
public class SettlementAccountCalculateAmountParam extends CommonTenantEntity {
    /** 账户编号 */
    @Schema(description = "账户编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "accountId不能为空")
    private String accountId;

    /** 操作编号，存储关联的流水编号 */
    @Schema(description = "操作编号，存储关联的流水编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "流程实例不能为空")
    private String processId;


    @Schema(description = "流程分类", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "流程分类必填")
    private String processCategory;


    @Schema(description = "收支类型")
    private String    settlementType;

    @NotBlank(message = "结算分类")
    @Schema(description = "结算分类必填")
    private String    settlementCategory;



    /** 变更金额 */
    @Schema(description = "变更金额", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "金额不能为空")
    @DecimalMin(value = "0",message = "金额不能小于等于0")
    private BigDecimal amount;

    /** 支付转账日期 */
    @Schema(description = "支付转账日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "playTime不能为空")
    private Date payerTime;



    @Schema(description = "发起人")
    private String createUser;



}
