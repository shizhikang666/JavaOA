package vip.xiaonuo.sys.modular.generate.param;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SysGenerateDataParams {
    @Schema(description = "租户编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "租户编码不能为空")
    private String tenantId;

    @Schema(description = "租户名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "租户名称为空")
    private String tenantName;
}
