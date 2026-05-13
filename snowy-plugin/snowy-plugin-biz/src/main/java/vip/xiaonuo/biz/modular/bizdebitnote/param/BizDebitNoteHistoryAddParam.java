package vip.xiaonuo.biz.modular.bizdebitnote.param;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class BizDebitNoteHistoryAddParam {
    @NotNull
    private  String accountId;
    @NotNull
    private  String remark;
    @NotNull
    private  String createTime;



    @Schema(description = "借款金额金额")
    @NotNull
    @DecimalMin(value = "0",inclusive = false)
    private BigDecimal amount;
    @NotNull
    @Schema(description = "历史收款金额")
    @DecimalMin(value = "0")
    private BigDecimal historyAmount;

}
