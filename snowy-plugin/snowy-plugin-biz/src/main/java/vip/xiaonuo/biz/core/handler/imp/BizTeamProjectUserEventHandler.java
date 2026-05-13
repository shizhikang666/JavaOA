package vip.xiaonuo.biz.core.handler.imp;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.core.handler.BizDataEventHandler;
import vip.xiaonuo.biz.modular.bizrelation.enums.BizRelationCategoryEnum;
import vip.xiaonuo.biz.modular.bizrelation.service.BizRelationService;
import vip.xiaonuo.biz.modular.bizteamprojectuser.entity.BizTeamProjectUser;
import vip.xiaonuo.biz.modular.bizteamprojectuser.enums.BizTeamProjectUserRoleEnum;
import vip.xiaonuo.dev.api.DevMessageApi;

import java.util.List;

@Component("BIZ_TEAM_PROJECT_USER")
public class BizTeamProjectUserEventHandler implements BizDataEventHandler {
    @Resource
    DevMessageApi devMessageApi;


    @Resource
    BizRelationService bizRelationService;




    @Override
    public void addHandle(JSONArray jsonArray) {
        List<BizTeamProjectUser> users= JSONUtil.toList(jsonArray, BizTeamProjectUser.class);
        //赋予权限
        users.forEach(v->{
            bizRelationService.saveRelationWithAppend(v.getTeamProjectId(),v.getUserId(), BizRelationCategoryEnum.TEAM_PROJECT_USER_HAS_RESOURCE_PERMISSION.getValue(),JSONUtil.toJsonStr(  BizTeamProjectUserRoleEnum.getEnum(v.getRoleType()).getPermission()));
        });
    }

    @Override
    public void removeHandle(List<String> ids) {

    }

    @Override
    public void editHandle(JSONArray jsonArray) {

    }
}
