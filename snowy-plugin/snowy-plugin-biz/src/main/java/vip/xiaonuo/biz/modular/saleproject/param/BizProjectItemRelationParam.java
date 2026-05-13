package vip.xiaonuo.biz.modular.saleproject.param;


import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.apache.poi.hpsf.Decimal;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
public class BizProjectItemRelationParam implements Serializable {


    @Serial
    private static final long serialVersionUID = 3450500293479435246L;

    @NotBlank(message = "组成关系产品Id不能为空")
    @NotNull
    private  String productId;

    private  String productName;


    @DecimalMin(message = "产品数量不能小于1",value = "1")
    @NotNull
    private BigDecimal number;

    private  String remark;



}
