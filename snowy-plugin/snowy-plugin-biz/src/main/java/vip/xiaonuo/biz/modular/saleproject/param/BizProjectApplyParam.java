package vip.xiaonuo.biz.modular.saleproject.param;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.saleprojectinvoicing.param.BizSaleProjectInvoicingAddParam;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Getter
@Setter
public class BizProjectApplyParam {



    @NotBlank(message = "项目编号不能为空")
    private    String bizSaleProjectId;



    @NotBlank(message = "流程编号不能为空")
    private String processId;

    @NotBlank(message = "收货联系人不能为空")
    private  String consignee;


    @NotBlank(message = "收获手机号不能为空")
    private  String phone;

    @NotBlank(message = "收货单位不能为空")
    private  String unit;

    @NotBlank(message = "收获地址不能为空")
    private  String  address;

    private  String logisticsCategory;

    @NotEmpty(message = "合同附件不能为空")
    private List<String> fileIdList;

    @Schema(description = "发货备注")
    private   String deliveryNote;

    @DecimalMin(value = "0",message = "运费金额不能为空")
    private BigDecimal freight;


    @NotBlank(message = "运费支付方式不能为空")
    private  String freightCategory;


    @NotBlank(message = "结算账户id不能为空")
    private  String accountId;

    @NotBlank(message = "结算方式不能为空")
    private String payerCategory;


    @NotNull
    @DecimalMin(value = "0",message = "订单金额不能为空")
    private  BigDecimal initPrice;





    @NotEmpty(message = "产品不能为空")
    @Schema(description = "关联子订单列表")
    private List<BizProjectItemParam> productList;



    @NotNull(message = "开票信息不能为空")
    private  Boolean isInvoicing;

    private BizSaleProjectInvoicingAddParam invoicingInfo;

    @NotNull(message = "成交日期不能为空")
    private Date completionDate;

    @NotNull
    @DecimalMin(value = "0",message = "回扣金额不能小于0")
    private  BigDecimal  rebateAmount;









}
