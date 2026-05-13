package vip.xiaonuo.biz.modular.bizuservacation.param;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
public class BizUserVacationReduceParam {

    @NotBlank
    private  String userId;

    @NotNull
    @DecimalMin(value = "0",inclusive = false)
    private BigDecimal amount;

    @NotBlank
    private  String category;

}
