package vip.xiaonuo.notice.core.handler.imp;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.api.BizTeamProjectApi;
import vip.xiaonuo.dev.api.DevMessageApi;
import vip.xiaonuo.notice.core.handler.NotificationStrategy;
import vip.xiaonuo.notice.modular.teamproject.entity.TeamProject;
import vip.xiaonuo.notice.modular.teamprojectuser.entity.TeamProjectUser;

import java.util.List;
import java.util.stream.Collectors;

@Component("BIZ_TEAM_PROJECT_USER_NOTIFY")
public class BizTeamProjectUserStrategy implements NotificationStrategy {
    @Resource
    BizTeamProjectApi bizTeamProjectApi;
    @Resource
    DevMessageApi devMessageApi;
    final  String hrefTemplate = "/biz/bizteamprojectdetails?id={}";

    @Override
    public void doAddWithDataList(JSONArray jsonArray) {
        List<TeamProjectUser> list = JSONUtil.toList(jsonArray, TeamProjectUser.class);
        TeamProject project = JSONUtil.toBean(     bizTeamProjectApi.queryTeamProjectEntity(list.get(0).getTeamProjectId()), TeamProject.class);
        List<String> userIds=   list.stream().map(TeamProjectUser::getUserId).collect(Collectors.toList());
        String addContentTemplate = "{}将你加入到了{}";
        String content = StrUtil.format(addContentTemplate, StpLoginUserUtil.getLoginUser().getName(), project.getName());
        String href = StrUtil.format(hrefTemplate, project.getId());
        devMessageApi.sendMessageWithContentHref(userIds,"待办事项",content,href);
    }

    @Override
    public void doUpdateWithDataList(JSONArray jsonArray) {

    }

    @Override
    public void doDeleteWithDataIdList(List<String> dataIdList) {

    }



}
