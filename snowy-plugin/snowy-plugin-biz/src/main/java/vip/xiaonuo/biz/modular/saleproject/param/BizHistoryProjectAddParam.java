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
public class BizHistoryProjectAddParam {

    @NotBlank(message = "项目名称不能为空")

    private  String projectName;

    @NotBlank(message = "客户单位名称不能为空")
    private  String customerName;


    @NotBlank(message = "负责用户不能为空！")
    private  String user;

    @NotNull
    @DecimalMin(value = "0",inclusive = false)
    private BigDecimal initPrice;



    @NotNull
    @DecimalMin(value = "0")
    private  BigDecimal historyAmount;


    @NotNull
    private Date completionDate;



}
