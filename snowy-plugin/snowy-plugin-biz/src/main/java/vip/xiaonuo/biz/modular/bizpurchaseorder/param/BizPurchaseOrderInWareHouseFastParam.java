package vip.xiaonuo.biz.modular.bizpurchaseorder.param;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BizPurchaseOrderInWareHouseFastParam {
    @NotBlank(message = "仓库编号不能为空")
    private String warehousesId;

}
