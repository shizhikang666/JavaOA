package vip.xiaonuo.biz.modular.inventory.result;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.bizproduct.entity.BizProduct;
import vip.xiaonuo.biz.modular.inventory.entity.Inventory;

import java.math.BigDecimal;

@Getter
@Setter

public class ProductInventory {


    /**
     * 产品名称
     */
    @Schema(description = "产品名称")
    private String productName;

    /**
     * 产品分类
     */
    @Schema(description = "产品分类")
    private String productCategory;

    /**
     * 安全库存
     */
    @Schema(description = "安全库存")
    private BigDecimal safetyStock;

    /**
     * 采购价格
     */
    @Schema(description = "采购价格")
    private BigDecimal purchasePrice;

    /**
     * 销售价格
     */
    @Schema(description = "销售价格")
    private BigDecimal salePrice;

    /**
     * 最低售价
     */
    @Schema(description = "最低售价")
    private BigDecimal minPrice;

    /**
     * 类别 单品 套件
     */
    @Schema(description = "类别 单品 套件")
    private String category;


    @Schema(description = "规格")
    private  String specs;


    @Schema(description = "产品仓库库存信息")
    Inventory inventory;


    @Schema(description = "仓库id")
    private String warehousesId;

    /** 产品Id */
    @Schema(description = "产品Id")
    private String productId;

    /** 当前库存 */
    @Schema(description = "当前库存")
    private BigDecimal currentCount;


}
