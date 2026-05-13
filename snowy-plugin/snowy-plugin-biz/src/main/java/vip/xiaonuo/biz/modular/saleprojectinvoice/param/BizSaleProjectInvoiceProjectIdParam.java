package vip.xiaonuo.biz.modular.saleprojectinvoice.param;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class BizSaleProjectInvoiceProjectIdParam {

    @NotBlank(message = "项目编号不能为空！")
    private String projectId;
}
