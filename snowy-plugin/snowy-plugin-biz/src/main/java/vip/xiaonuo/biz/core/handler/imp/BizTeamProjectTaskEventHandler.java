package vip.xiaonuo.biz.core.handler.imp;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import com.fhs.trans.service.impl.DictionaryTransService;
import com.fhs.trans.service.impl.TransService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.core.handler.BizDataEventHandler;
import vip.xiaonuo.biz.modular.bizteamproject.entity.BizTeamProject;
import vip.xiaonuo.biz.modular.bizteamproject.service.BizTeamProjectService;
import vip.xiaonuo.biz.modular.bizteamprojecttask.entity.BizTeamProjectTask;
import vip.xiaonuo.biz.modular.bizteamprojecttask.service.BizTeamProjectTaskService;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.enums.BizTeamProjectTaskCommentEnum;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.enums.BizTeamProjectTaskCommentLogTypeEnum;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.param.BizTeamProjectTaskCommentAddParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.service.BizTeamProjectTaskCommentService;

import java.util.List;
import java.util.Objects;


@Component("BIZ_TEAM_PROJECT_TASK")
public class BizTeamProjectTaskEventHandler implements BizDataEventHandler {


    @Resource
    BizTeamProjectTaskService bizTeamProjectTaskService;

    @Resource
    BizTeamProjectTaskCommentService bizTeamProjectTaskCommentService;




    @Override
    public void addHandle(JSONArray jsonArray) {

    }

    @Override
    public void removeHandle(List<String> ids) {

    }

    @Override
    @Transactional
    public void editHandle(JSONArray jsonArray) {
        JSONUtil.toList(jsonArray, BizTeamProjectTask.class).forEach(v->{
             BizTeamProjectTask task =  bizTeamProjectTaskService.queryEntity(v.getId());
             String exjson =  JSONUtil.createObj().set("type",
             BizTeamProjectTaskCommentLogTypeEnum.EDIT_ATTR.getValue())
            .set("before",v).set("after",task)
            .toJSONString(0);


             String context ="";
            if(!Objects.equals(v.getProgress(), task.getProgress())){
                    context = StrUtil.format( "{}更新了{}进度",StpLoginUserUtil.getLoginUser().getName(),v.getContentText());
            }


            if(!Objects.equals(v.getStatus(), task.getStatus())){
                context = StrUtil.format( "{}更新了{}状态",StpLoginUserUtil.getLoginUser().getName(),v.getContentText());
            }



            if(!Objects.equals(v.getContentText(), task.getContentText())){
                context = StrUtil.format( "{}更新了{}内容",StpLoginUserUtil.getLoginUser().getName(),task.getContentText());
            }


            bizTeamProjectTaskCommentService.addLog(new BizTeamProjectTaskCommentAddParam().setContentText(context).setTeamProjectTaskId(task.getId()),exjson);

        });



    }
}
