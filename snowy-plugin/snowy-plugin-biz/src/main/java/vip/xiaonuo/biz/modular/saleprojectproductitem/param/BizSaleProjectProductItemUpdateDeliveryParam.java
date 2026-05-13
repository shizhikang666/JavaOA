package vip.xiaonuo.biz.modular.saleprojectproductitem.param;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class BizSaleProjectProductItemUpdateDeliveryParam {

    @NotBlank(message = "子单id不能为空")
    String projectProductItemId;

    @NotNull(message = "数量不能为空")
    BigDecimal amount;
}
