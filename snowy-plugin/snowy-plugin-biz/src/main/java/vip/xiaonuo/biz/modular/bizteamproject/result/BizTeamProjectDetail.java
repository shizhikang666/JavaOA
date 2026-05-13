package vip.xiaonuo.biz.modular.bizteamproject.result;

import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.bizteamproject.entity.BizTeamProject;
import vip.xiaonuo.biz.modular.bizteamprojectuser.entity.BizTeamProjectUser;

import java.util.List;


@Getter
@Setter
public class BizTeamProjectDetail {
    //团队
    private BizTeamProject project;
    //当前登录用户所在团队身份
    private BizTeamProjectUser user;



}
