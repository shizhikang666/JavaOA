package vip.xiaonuo.biz.modular.saleprojectproductitem.param;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class BizSaleProjectProductEditMarkParam {

    @NotBlank(message = "id不能为空")
    private  String id;

    private  String mark;

}
