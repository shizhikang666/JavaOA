package vip.xiaonuo.biz.modular.bizteamprojectuser.param;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
public class BizTeamProjectUserQueryParam {

    private String teamProjectId;

    @Schema(description = "所属用户")
    private String userId;

}
