package vip.xiaonuo.biz.modular.bizprocess.param.process.project;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.bizprocess.param.process.base.BizBaseProcessParam;
import vip.xiaonuo.biz.modular.saleproject.param.BizProjectItemParam;
import vip.xiaonuo.biz.modular.saleproject.param.BizSaleProjectEditParam;
import vip.xiaonuo.biz.modular.saleprojectinvoicing.param.BizSaleProjectInvoicingAddParam;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Getter
@Setter
public class BizProcessStartProjectInitParam extends BizBaseProcessParam {

    @NotBlank(message = "项目编号不能为空")
    private    String bizSaleProjectId;




    private  String consignee;



    private  String phone;


    private  String unit;


    private  String  address;


    private  String logisticsCategory;


    @NotEmpty(message = "合同附件不能为空")
    private  List<String> fileIdList;


    @NotEmpty(message = "产品不能为空")
    @Schema(description = "关联子订单列表")
    private List<BizProjectItemParam> productList;


    @DecimalMin(value = "0",message = "运费金额不能为空")
    private  BigDecimal freight;



    @Schema(description = "发货备注")
    private   String deliveryNote;

    private  String freightCategory;


    @NotBlank(message = "账户id不能为空")
    private  String accountId;

    @NotBlank(message = "结算方式不能为空")
    @NotNull
    private String payerCategory;


    @NotNull
    @DecimalMin(value = "0",message = "订单金额不能为空",inclusive = true)
    private  BigDecimal initPrice;



    @NotNull(message = "开票信息不能为空")
    private  Boolean isInvoicing;

    private BizSaleProjectInvoicingAddParam invoicingInfo;

    private Date completionDate;

    @NotNull
    @DecimalMin(value = "0",message = "回扣金额不能小于0")
    private  BigDecimal  rebateAmount;






}