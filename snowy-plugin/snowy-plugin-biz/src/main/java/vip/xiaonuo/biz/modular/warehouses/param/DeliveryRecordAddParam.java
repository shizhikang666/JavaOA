package vip.xiaonuo.biz.modular.warehouses.param;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;


@Getter
@Setter
public class DeliveryRecordAddParam {

//    @Schema(description = "库存id", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotBlank(message = "库存id信息不能为空")
//    private String id;
    /** 仓库编号 */
    @Schema(description = "仓库编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "仓库编号不能为空")
    private String warehousesId;

//    /** 流程编号 */
//    @Schema(description = "流程编号", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotBlank(message = "processId不能为空")
//    private String processId;

    /** 产品编号 */
    @Schema(description = "产品编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "productId不能为空")
    private String productId;

    /** 出库数量 */
    @Schema(description = "出入库数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "amount不能为空")
    private BigDecimal amount;


//
//    /** 流程分类 */
//    @Schema(description = "流程分类", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotNull(message = "processCategory不能为空")
//    private String processCategory;

//    /** 经办人 */
//    @Schema(description = "经办人", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotBlank(message = "operator不能为空")
//    private String operator;



    /** 出库时间 */
    @Schema(description = "出入库时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "deliveryTime不能为空")
    private Date deliveryTime;



    /** 备注 */
    private String remark;
}
