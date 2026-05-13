package vip.xiaonuo.biz.modular.bizprocess.param.process.project;



import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.bizprocess.param.process.base.BizBaseProcessParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.base.BizBaseProcessTreasurerParam;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class BizProcessProjectReturnParam extends BizBaseProcessParam {


    @NotBlank(message = "销售项目编号")
    String projectId;


    private List<BizProcessProjectReturnProductParam> productList;

    @DecimalMin(value = "0",message = "变更金额不能小于0")
    private BigDecimal amount;

    @NotBlank(message = "退回仓库不能为空！")
    private  String warehousesId;

    private  String logisticsCategory;


    private  String logisticsId;









}
