package vip.xiaonuo.biz.modular.supplier.param;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SupplierQueryParam {
    @NotBlank(message = "供应商名字不能为空！")
    String name;
}
