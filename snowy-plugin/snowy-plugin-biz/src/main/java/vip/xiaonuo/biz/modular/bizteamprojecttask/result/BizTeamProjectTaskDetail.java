package vip.xiaonuo.biz.modular.bizteamprojecttask.result;

import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.bizteamprojecttask.entity.BizTeamProjectTask;
import vip.xiaonuo.biz.modular.bizteamprojecttaskuser.entity.BizTeamProjectTaskUser;
import vip.xiaonuo.biz.modular.user.entity.BizUser;

import java.util.List;

@Getter
@Setter
public class BizTeamProjectTaskDetail extends BizTeamProjectTask
{


    private List<BizTeamProjectTaskUser> users;

}
