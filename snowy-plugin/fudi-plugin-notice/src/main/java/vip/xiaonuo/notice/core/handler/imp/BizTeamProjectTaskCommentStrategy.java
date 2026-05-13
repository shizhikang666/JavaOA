package vip.xiaonuo.notice.core.handler.imp;


import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.api.BizTeamProjectTaskApi;
import vip.xiaonuo.dev.api.DevMessageApi;
import vip.xiaonuo.notice.core.handler.NotificationStrategy;
import vip.xiaonuo.notice.modular.teamprojecttaskcomment.entity.BizTeamProjectTaskComment;
import vip.xiaonuo.notice.modular.teamprojectuser.entity.TeamProjectUser;

import java.util.ArrayList;
import java.util.List;


@Component("BIZ_TEAM_PROJECT_TASK_COMMENT_NOTIFY")
public class BizTeamProjectTaskCommentStrategy implements NotificationStrategy {
    @Resource
    BizTeamProjectTaskApi bizTeamProjectTaskApi;

    @Resource
    DevMessageApi devMessageApi;

    final  String  contentTemplate = "{}评论了{}事项";
    final  String hrefTemplate = "/biz/bizteamprojectdetails?id={}&taskid={}&commentid={}";

    @Override
    public void doAddWithDataList(JSONArray jsonArray) {
        List<BizTeamProjectTaskComment> list = JSONUtil.toList(jsonArray, BizTeamProjectTaskComment.class);
        list.forEach(v->{
            String title =  (String) bizTeamProjectTaskApi.queryTask(v.getTeamProjectTaskId()).get("contentText");
            List<String> ids = new ArrayList<>();
            bizTeamProjectTaskApi.queryTaskUserId(v.getTeamProjectTaskId()).stream().forEach(userid->{
                if(!userid.equals(StpUtil.getLoginId())){
                        ids.add(userid);
                 }
            });
            String href = StrUtil.format(hrefTemplate, v.getTeamProjectId(),v.getTeamProjectTaskId(),v.getId());

            String content =  StrUtil.format(contentTemplate,StpLoginUserUtil.getLoginUser().getName(),title);
            if(!v.getCategory().equals("LOG")){
                devMessageApi.sendMessageWithContentHref(ids,"待办事项",content,href);
            }else {
                devMessageApi.sendMessageWithContentHref(ids,"待办事项",v.getContentText(),href);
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
