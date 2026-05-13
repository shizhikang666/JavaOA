package vip.xiaonuo.biz.modular.bizpayroll.param;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Getter
@Setter
public class BizPayrollGenerateParam {
    @NotEmpty(message = "生成用户不能为空！")
    List<String> user;

    @NotNull(message = "所属月份不能为空！")
    Date salaryTime;

    @DecimalMin(value = "0",message = "社保扣款不能小于0")
    BigDecimal socialSecurity;


}
