package vip.xiaonuo.biz.modular.saleproject.param;


import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
public class BizSpecialProjectAddParam {

    @NotBlank(message = "项目名称不能为空")

    private  String projectName;

    @NotBlank(message = "客户单位名称不能为空")
    private  String customerName;


    @NotBlank(message = "所属组织不能为空！")
    private  String orgId;

    @NotNull
    @DecimalMin(value = "0",inclusive = true)
    private BigDecimal initPrice;





    @NotNull
    private Date completionDate;



}
