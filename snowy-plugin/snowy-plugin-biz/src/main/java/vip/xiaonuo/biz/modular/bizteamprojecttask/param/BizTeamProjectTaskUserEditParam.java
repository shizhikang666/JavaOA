package vip.xiaonuo.biz.modular.bizteamprojecttask.param;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BizTeamProjectTaskUserEditParam {

    @NotNull
    private List<String> user;

    @NotBlank(message = "任务id不能为空")
    private  String id;



}
