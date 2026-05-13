package vip.xiaonuo.biz.modular.inventory.param;


import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class InventoryOutParam {

    @DecimalMin(value = "1",message = "出库数量不能小于1")
    private BigDecimal amount;

    @NotBlank(message = "产品编号不能为空")
    private  String productId;

    @NotBlank(message = "仓库编号不能为空")
    private  String warehousesId;
}
