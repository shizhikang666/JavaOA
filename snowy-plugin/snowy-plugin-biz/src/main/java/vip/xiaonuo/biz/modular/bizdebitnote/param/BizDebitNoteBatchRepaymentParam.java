package vip.xiaonuo.biz.modular.bizdebitnote.param;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Getter
@Setter
public class BizDebitNoteBatchRepaymentParam {


    @Schema(description = "收入账号编号")
    private  String accountId;

    @Schema(description = "备注")
    private  String remark;

    @Schema(description = "付款时间")
    @NotNull
    private Date payerTime;

    @Schema
    @NotBlank
    private  String payer;

    @NotEmpty(message = "单据不能为空！")
    private List<BatchRepaymentParamItem> items;
    @Getter
    @Setter
    public static class  BatchRepaymentParamItem{
            @NotNull
            @DecimalMin(value = "0",message = "收款金额不能小于0")
            private BigDecimal amount;

            @NotBlank(message = "借款单id不能为空!")
            private  String id;


        }

}
