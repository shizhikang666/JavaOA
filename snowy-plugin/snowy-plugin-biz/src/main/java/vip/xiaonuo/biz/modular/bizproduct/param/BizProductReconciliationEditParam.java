package vip.xiaonuo.biz.modular.bizproduct.param;


import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class BizProductReconciliationEditParam {

    @NotEmpty(message = "产品id不能为空")
    private List<String> ids;

    @DecimalMin(value = "0")
    private BigDecimal reconciliationAmount;

    @NotBlank(message = "启用类型不能为空")
    private  String reconciliationType;




}
