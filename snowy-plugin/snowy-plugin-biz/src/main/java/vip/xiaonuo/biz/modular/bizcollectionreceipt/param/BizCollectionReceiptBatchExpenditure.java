package vip.xiaonuo.biz.modular.bizcollectionreceipt.param;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.bizdebitnote.param.BizDebitNoteBatchRepaymentParam;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Getter
@Setter
public class BizCollectionReceiptBatchExpenditure {
    @Schema(description = "支出编号")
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
    private List<BizCollectionReceiptBatchExpenditureItem> items;
    @Getter
    @Setter
    public static class  BizCollectionReceiptBatchExpenditureItem{
        @NotNull
        @DecimalMin(value = "0",message = "收款金额不能小于0")
        private BigDecimal amount;
        @NotBlank(message = "收款单id不能为空!")
        private  String id;


    }

}
