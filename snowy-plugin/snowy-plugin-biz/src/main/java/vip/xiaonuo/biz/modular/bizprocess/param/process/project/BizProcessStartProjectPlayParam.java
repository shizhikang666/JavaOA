package vip.xiaonuo.biz.modular.bizprocess.param.process.project;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.bizprocess.param.process.base.BizBaseProcessTreasurerParam;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Getter
@Setter
public class BizProcessStartProjectPlayParam  extends BizBaseProcessTreasurerParam {


    @Schema(description = "项目编号")
    @NotBlank(message = "项目编号不能为空")
    private  String projectId;


    @Schema(description = "打款人")
    private  String payer;


    @Schema(description = "打款时间")
    @NotNull(message = "打款时间不能为空")
    private Date payerTime;


    @Schema(description = "收款账户")
    @NotBlank(message = "收款账户Id不能为空")
    private  String accountId;


    @Schema(description =  "收款金额")
    @NotBlank
    private String amount;













}
