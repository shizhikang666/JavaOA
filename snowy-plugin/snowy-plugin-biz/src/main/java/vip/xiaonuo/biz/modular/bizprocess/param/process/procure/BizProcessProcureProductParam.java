package vip.xiaonuo.biz.modular.bizprocess.param.process.procure;


import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
public class BizProcessProcureProductParam  implements Serializable {

    @Serial
    private static final long serialVersionUID = -252599941698378244L;

    @NotBlank(message = "产品名称不能为空")
    private  String productName;

    @NotBlank(message = "产品数量不能小于1")
    @DecimalMin(value = "1")
    private  BigDecimal number;


    private  String specs;

    private  String model;

    private  String link;


    private  String remark;



}
