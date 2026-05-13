package vip.xiaonuo.biz.modular.settlementaccount.param;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.Date;

@Setter
@Getter
@Accessors(chain = true)
public class SettlementAccountTransferParam {

       @NotBlank
       String  expensesAccountId;

       @NotBlank
       String revenueAccountId;

       @NotNull
       @DecimalMin(value = "0",message = "转账金额不能小于等于0",inclusive = false)
       BigDecimal amount;

       @NotNull
       Date  payerTime;


       String remark;

}
