package vip.xiaonuo.biz.modular.saleproject.param;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class BizProjectEditAmountParam {

    @NotNull(message = "项目编号不能为空")
    String id;



    private  String remark;

    @NotNull
    @DecimalMin(value = "0",message = "合同金额不能为空")
    private BigDecimal initPrice;



}
