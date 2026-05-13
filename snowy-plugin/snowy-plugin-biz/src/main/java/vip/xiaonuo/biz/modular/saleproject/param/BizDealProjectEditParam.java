package vip.xiaonuo.biz.modular.saleproject.param;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class BizDealProjectEditParam {

    @NotBlank(message = "项目id不能为空！")
    private String id;

    @Schema(description = "收货单位")
    private  String unit;

    @Schema(description = "收货地址")
    private  String  address;


    @Schema(description = "指定物流信息")
    private  String logisticsCategory;

    @Schema(description = "收货联系人")
    private  String consignee;


    @Schema(description = "收货电话")
    private  String phone;

    /** 备注 */
    @Schema(description = "备注")
    private String remark;

    @Schema(description = "运费")
    private BigDecimal freight;

    @Schema(description = "运费支付方式")
    private  String freightCategory;


    @Schema(description = "发货备注")
    private  String deliveryNote;



}
