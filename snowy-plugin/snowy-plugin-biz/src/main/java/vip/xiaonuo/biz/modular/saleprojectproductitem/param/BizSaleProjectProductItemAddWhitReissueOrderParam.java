package vip.xiaonuo.biz.modular.saleprojectproductitem.param;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.saleproject.enums.BizSaleProjectStateEnum;
import vip.xiaonuo.biz.modular.saleprojectproductitem.enums.BizSaleProjectProductItemCategoryEnum;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.entity.SaleProjectProductItemRelation;

import java.util.List;

@Getter
@Setter
public class BizSaleProjectProductItemAddWhitReissueOrderParam extends  BizSaleProjectProductItemAddParam{

    /** 类别 */
    @Schema(description = "类别")
    private String category = BizSaleProjectProductItemCategoryEnum.REISSUE_ORDER.getValue();

    /** 状态 */
    @Schema(description = "状态")
    private String state = BizSaleProjectStateEnum.WAIT_DELIVER.getValue();

    @Schema(description = "补货单编号")
    private String projectReissueOrderId;


    @NotBlank(message = "流程发起人不能为空")
    private  String createdUser;





}
