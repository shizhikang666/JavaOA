package vip.xiaonuo.biz.modular.customer.param;


import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class BizHistoryCustomerAddParam {

    @NotBlank(message = "客户名称不能为空")
    private  String customerName;


    private Date createTime;

    @NotBlank(message = "所属用户不能为空")
    private  String user;
}
