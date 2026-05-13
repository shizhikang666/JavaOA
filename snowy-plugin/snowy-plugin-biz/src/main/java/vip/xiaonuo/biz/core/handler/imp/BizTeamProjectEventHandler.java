package vip.xiaonuo.biz.core.handler.imp;


import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.core.handler.BizDataEventHandler;
import vip.xiaonuo.biz.modular.bizteamproject.entity.BizTeamProject;
import vip.xiaonuo.biz.modular.bizteamprojectuser.service.BizTeamProjectUserService;

import java.util.List;


@Component("BIZ_TEAM_PROJECT")
public class BizTeamProjectEventHandler implements BizDataEventHandler {
   @Resource
    BizTeamProjectUserService bizTeamProjectUserService;

    @Override
    public void addHandle(JSONArray jsonArray) {
        JSONUtil.toList(jsonArray, BizTeamProject.class).forEach(v->{
            bizTeamProjectUserService.addLeader(v.getId());
        });



    }



    @Override
    public void removeHandle(List<String> ids) {

    }

    @Override
    public void editHandle(JSONArray jsonArray) {

    }
}
