package vip.xiaonuo.biz.modular.saleproject.param;

import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import com.fhs.core.trans.vo.TransPojo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.bizproduct.entity.BizProduct;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class BizProjectItemParam implements Serializable {

    @Serial
    private static final long serialVersionUID = 1528285381022220397L;

    @Schema(description = "产品编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "产品编号不能为空")
    private String productId;


    @Schema(description = "产品名称")
    private String productName;

    @Schema(description = "产品系统分类 单品 套件")
    private String productSysCategory;


    @Schema(description = "产品分类")
    private String productCategory;


    /** 数量 */
    @Schema(description = "数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "number不能为空")
    private BigDecimal number;

    /** 单价 */
    @Schema(description = "单价", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "unitPrice不能为空")
    private BigDecimal unitPrice;

    /** 优惠率 */
    @Schema(description = "优惠率", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "discountRate不能为空")
    private BigDecimal discountRate;

    /** 金额 */
    @Schema(description = "金额", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "price不能为空")
    private BigDecimal price;

    @Schema(description = "备注")
    private String remark;


    @Schema(description = "套件产品组成关系")
    private  List<BizProjectItemRelationParam> children;




}
