package vip.xiaonuo.dev.modular.webpush.param;


import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.springframework.web.bind.annotation.GetMapping;

@Getter
@Setter
@AllArgsConstructor
@Accessors(chain = true)
public class DevPushParam
{
    public DevPushParam(){}
    @NotBlank(message = "用户id不能为空！")
    private  String userId;
    private  String title;
    private  String  body;
    private  String href;


}
