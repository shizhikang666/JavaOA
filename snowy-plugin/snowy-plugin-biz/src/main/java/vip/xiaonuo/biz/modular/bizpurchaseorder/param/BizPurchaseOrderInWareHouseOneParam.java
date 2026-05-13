package vip.xiaonuo.biz.modular.bizpurchaseorder.param;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class BizPurchaseOrderInWareHouseOneParam {

    @NotBlank(message = "仓库编号不能为空")
    private String warehousesId;

    @NotBlank(message = "采购单编号不能为空")
    private String orderId;


    private  String remark;

}
