package vip.xiaonuo.biz.modular.warehouses.param;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OtherCompanyRecordsParam {


    @Schema(description = "出库开始时间")
    private String deliveryStartTime;
    @Schema(description = "出库结束时间")
    private String deliveryEndTime;


    @Schema(description = "组织编号")
    @NotBlank(message = "产品所属组织不能为空")
    private  String orgId;

    @Schema(description = "产品名称")
    private String productName;

    @NotBlank(message = "产品所属仓库不能为空")
    private  String warehousesId;

}
