package vip.xiaonuo.auth.modular.login.param;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthSubscriptionAddParam
{


    @NotBlank(message = "端点!不能为空")
    private String endpoint;

    @NotNull
    private Keys keys;


    @Getter
    @Setter
    public static class Keys {
        private String p256dh;
        private String auth;

        // Getters and Setters
        // ...
    }
}
