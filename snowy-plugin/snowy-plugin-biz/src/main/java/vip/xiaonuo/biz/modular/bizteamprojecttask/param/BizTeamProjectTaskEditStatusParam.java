package vip.xiaonuo.biz.modular.bizteamprojecttask.param;


import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BizTeamProjectTaskEditStatusParam {
    @NotBlank(message = "id不能为空")
    private  String id;


    @NotBlank(message = "状态不能为空！")
    private String status;

}
