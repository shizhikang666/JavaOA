package vip.xiaonuo.biz.modular.bizprocess.param.process.project;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
public class BizProcessProjectReturnProductParam  implements Serializable {


   @Serial
   private static final long serialVersionUID = 4720490479918049964L;

   @NotBlank
   String projectProductItemId;


   @DecimalMin(value = "0",message = "数量不能为0",inclusive = false)
   BigDecimal amount;



   @NotBlank(message = "产品编号不能为空！！！")
   String productId;


   @NotBlank
   String productName;


   String remark;


}
