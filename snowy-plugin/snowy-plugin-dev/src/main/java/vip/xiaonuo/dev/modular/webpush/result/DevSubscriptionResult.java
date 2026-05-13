package vip.xiaonuo.dev.modular.webpush.result;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.dev.modular.webpush.param.DevSubscriptionAddParam;


@Getter
@Setter
public class DevSubscriptionResult {
    @NotBlank(message = "端点!不能为空")
    private String endpoint;

    @NotEmpty
    private DevSubscriptionAddParam.Keys keys;

    private  String tokenValue;

    private  String userId;


    @Getter
    @Setter
    public static class Keys {
        private String p256dh;
        private String auth;

        // Getters and Setters
        // ...
    }
}
