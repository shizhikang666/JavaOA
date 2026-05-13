package vip.xiaonuo.biz.modular.bizprocess.param.process.project;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.bizprocess.param.process.base.BizBaseProcessParam;
import vip.xiaonuo.biz.modular.saleproject.param.BizProjectItemRelationParam;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class BizProcessProjectReissueProductParam  extends BizBaseProcessParam {

    @NotBlank(message = "项目编号不能为空")
    private  String projectId;

    @NotEmpty(message = "补发产品列表不能为空")
    private List<Product> productList;

    @NotNull
    @DecimalMin(value = "0",message = "金额不能小于0")
    private  BigDecimal amount;

    @Getter
    @Setter
    public static class Product implements Serializable {


        private static final long serialVersionUID = 8114742207313524803L;
        /** 产品编号 */
        @Schema(description = "产品编号", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "产品编号不能为空")
        private String productId;

        @NotBlank(message = "产品名称不能为空")
        @Schema(description = "名称")
        private String productName;

        /** 数量 */
        @Schema(description = "数量")
        private BigDecimal number;

        /** 单价 */
        @Schema(description = "单价")
        private BigDecimal unitPrice;

        /** 优惠率 */
        @Schema(description = "优惠率")
        private BigDecimal discountRate;

        /** 金额 */
        @Schema(description = "金额")
        @NotNull(message = "金额不能为空")
        private BigDecimal price;


        @Schema(description = "备注")
        private  String remark;

        @Schema(description = "套件产品组成关系")
        private  List<BizProjectItemRelationParam> children;

    }
}


