package vip.xiaonuo.biz.modular.bizprocess.param.process.project;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import com.fhs.core.trans.vo.TransPojo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.bizprocess.param.process.base.BizBaseProcessParam;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Getter
@Setter
public class BizProcessProjectDeliveryParam extends BizBaseProcessParam {

    @NotBlank(message = "项目编号不能为空")
    @Schema(description = "项目编号")
    private  String projectId;

    @NotBlank(message = "收货人不能为空")
    @Schema(description = "收货人",requiredMode = Schema.RequiredMode .REQUIRED)
    private String consignee;


    @NotBlank(message =  "物流类型不能为空")
    @Schema(description = "物流类型",requiredMode = Schema.RequiredMode .REQUIRED)
    private  String logisticsCategory;

    @NotBlank(message = "联系电话不能为空")
    @Schema(description = "联系电话",requiredMode = Schema.RequiredMode .REQUIRED)
    private  String phone;

    @NotBlank(message = "物流编号不能为空")
    @Schema(description = "物流编号",requiredMode = Schema.RequiredMode .REQUIRED)
    private  String logisticsId;


    @NotNull(message = "运费不能为空")
    @Schema(description = "运费")
    private BigDecimal freight;

    @NotBlank(message = "运费结算方式不能为空")
    @Schema(description = "运费结算方式",requiredMode = Schema.RequiredMode .REQUIRED)
    private  String freightCategory;





    private  String remark;

    @NotNull(message = "出库时间不能为空")
    @Schema(description = "出库时间",requiredMode = Schema.RequiredMode .REQUIRED)
    private Date freightTime;


    @NotBlank(message = "收货单位不能为空")
    @Schema(description = "收货单位",requiredMode = Schema.RequiredMode .REQUIRED)
    private  String unit;

    @NotBlank(message = "收货地址不能为空")
    @Schema(description = "收货单位",requiredMode = Schema.RequiredMode .REQUIRED)
    private  String address;


    @NotEmpty(message = "发货子单不能为空")
    private List<projectProductItemParam> projectProductItemList;




    @Getter
    @Setter
    public static class  projectProductItemParam implements Serializable {
        @Serial
        private static final long serialVersionUID = 3724654292505419920L;

        @NotNull(message = "发货数量不能为空")
        private  BigDecimal  amount;

        private  String remark;


        @NotBlank(message = "产品子单编号")
        private   String projectProductItemId;


        @NotBlank(message = "产品编号不能为空！")
        private  String productId;


        private    String productName;


        @NotBlank(message = "仓库编号")
        private  String warehousesId;


    }


}
