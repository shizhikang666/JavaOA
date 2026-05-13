package vip.xiaonuo.auth.modular.login.param;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthSafePasswordParam {
    @Schema(description = "二级会话标识",requiredMode = Schema.RequiredMode.REQUIRED )
    @NotBlank(message = "会话标记不能为空")
    private  String mark ;

    /** 密码 */
    @Schema(description = "密码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "密码不能为空")
    private String password;

}
