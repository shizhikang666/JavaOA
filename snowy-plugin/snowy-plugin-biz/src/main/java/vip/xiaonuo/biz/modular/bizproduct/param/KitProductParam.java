package vip.xiaonuo.biz.modular.bizproduct.param;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class KitProductParam
{
    @NotBlank(message = "产品编号不能为空")
    @Schema(description = "产品id")
    private String id;

    @NotBlank(message = "数量不能为空")
    @Schema(description = "组装套件数量")
    private Integer number;
}
