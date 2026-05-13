package vip.xiaonuo.biz.modular.bizpurchaseorder.param;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.Date;

@Getter
@Setter

@Accessors(chain = true)
public class BizPurchaseOrderInWareHouseParam {

    @NotBlank(message = "采购单号不能为空")
    private String orderId;

    @NotBlank(message = "仓库编号不能为空")
    private String warehousesId;

    @NotBlank(message = "流程id不能为空")
    private  String processId;

    @NotBlank(message = "流程类型不能为空！")
    private  String processCategory;

    @NotBlank(message = "经办人不能为空")
    private  String operator;

    private String remark;

    @NotBlank(message = "对象编号")
    private  String objectId;

    /** 出库时间 */
    @Schema(description = "出入库时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "deliveryTime不能为空")
    private Date deliveryTime;

}
