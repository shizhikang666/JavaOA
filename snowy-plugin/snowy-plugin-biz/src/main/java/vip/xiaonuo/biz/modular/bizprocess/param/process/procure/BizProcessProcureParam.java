package vip.xiaonuo.biz.modular.bizprocess.param.process.procure;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.bizprocess.param.process.base.BizBaseProcessParam;
import vip.xiaonuo.biz.modular.supplier.param.SupplierAddParam;

import java.util.Date;
import java.util.List;

@Getter
@Setter
public class BizProcessProcureParam  extends BizBaseProcessParam {

    @NotNull(message = "供应商信息不能为空！")
    private SupplierAddParam supplier;


    @NotNull(message = "期望采购日期不能为空")
    private Date desirePurchaseDate;


    @NotBlank(message = "采购人员不能为空！")
    private  String procure;



    private List<String> approvesGeneralOffice;


    private List<BizProcessProcureProductParam> productInfoList;
//
//    @DecimalMin(value = "0",message = "采购金额不能小于0")
//    private BigDecimal amount;




    private  String remark;
}
