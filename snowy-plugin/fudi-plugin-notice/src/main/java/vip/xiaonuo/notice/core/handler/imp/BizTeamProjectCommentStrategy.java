package vip.xiaonuo.notice.core.handler.imp;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.api.BizTeamProjectApi;
import vip.xiaonuo.dev.api.DevMessageApi;
import vip.xiaonuo.notice.core.handler.NotificationStrategy;
import vip.xiaonuo.notice.modular.teamproject.entity.TeamProject;
import vip.xiaonuo.notice.modular.teamprojectcomment.entity.TeamProjectComment;
import vip.xiaonuo.notice.modular.teamprojectuser.entity.TeamProjectUser;

import java.util.List;


@Component("BIZ_TEAM_PROJECT_COMMENT_NOTIFY")
public class BizTeamProjectCommentStrategy implements NotificationStrategy {

    @Resource
    BizTeamProjectApi bizTeamProjectApi;
    @Resource
    DevMessageApi devMessageApi;
    final   String addContentTemplate = "{}在{}中@了你";
    final  String hrefTemplate = "/biz/bizteamprojectdetails?id={}";

    @Getter
    @Setter
     public static class TeamProjectCommentExtObj {
        private List<String> mentionableUsers;
    }

    @Override
    public void doAddWithDataList(JSONArray jsonArray) {
     JSONUtil.toList(jsonArray, TeamProjectComment.class).forEach(v->{
            List<String> list =  JSONUtil.toBean(v.getExtJson(),TeamProjectCommentExtObj.class).getMentionableUsers();
            TeamProject project =     JSONUtil.toBean( bizTeamProjectApi.queryTeamProjectEntity(v.getTeamProjectId()), TeamProject.class);
            String content = StrUtil.format(addContentTemplate, StpLoginUserUtil.getLoginUser().getName(), project.getName());
            String href = StrUtil.format(hrefTemplate,  project.getId());
            if(ObjectUtil.isNotEmpty(list)){
                devMessageApi.sendMessageWithContent(list,"待办事项",content,href);
            }
     });



    }

    @Override
    public void doUpdateWithDataList(JSONArray jsonArray) {

    }

    @Override
    public void doDeleteWithDataIdList(List<String> dataIdList) {

    }
}
