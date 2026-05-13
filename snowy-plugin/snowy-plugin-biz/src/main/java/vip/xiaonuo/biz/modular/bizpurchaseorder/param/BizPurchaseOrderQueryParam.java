package vip.xiaonuo.biz.modular.bizpurchaseorder.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Getter
@Setter
@Accessors(chain = true)
public class BizPurchaseOrderQueryParam {


    @Schema(description = "供应商名字")
    private String supplierName;

    /** 关键词 */
    @Schema(description = "关键词")
    private String searchKey;

    /** 结算状态 */
    @Schema(description = "结算状态")
    private String settlementStatus;

    /** 入库状态 */
    @Schema(description = "入库状态")
    private String storageStatus;

    /** 供应商编号 */
    @Schema(description = "供应商编号")
    private String supplierId;




    /** 创建时间开始 */
    @Schema(description = "创建时间开始")
    private String startCreateTime;

    /** 创建时间结束 */
    @Schema(description = "创建时间结束")
    private String endCreateTime;

    @Schema(description = "采购产品名称")
    private  String productName;

    /** 排序方式 */
    @Schema(description = "排序方式，升序：ASCEND；降序：DESCEND")
    private String sortOrder;
    /** 最小金额 */
    @Schema(description = "最小金额")
    private BigDecimal minAmount;

    /** 最大金额 */
    @Schema(description = "最大金额")
    private BigDecimal maxAmount;

    @Schema(description = "组织编号")
    private String orgId;
    /** 排序字段 */
    @Schema(description = "排序字段，字段驼峰名称，如：userName")
    private String sortField;

}
