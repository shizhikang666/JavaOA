package vip.xiaonuo.biz.modular.bizteamprojecttask.provide;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.api.BizTeamProjectTaskApi;
import vip.xiaonuo.biz.modular.bizteamprojecttask.entity.BizTeamProjectTask;
import vip.xiaonuo.biz.modular.bizteamprojecttask.service.BizTeamProjectTaskService;
import vip.xiaonuo.biz.modular.bizteamprojecttaskuser.entity.BizTeamProjectTaskUser;
import vip.xiaonuo.biz.modular.bizteamprojecttaskuser.service.BizTeamProjectTaskUserService;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class BizTeamProjectTaskProvide implements BizTeamProjectTaskApi {
    @Resource
    BizTeamProjectTaskUserService bizTeamProjectTaskUserService;

    @Resource
    BizTeamProjectTaskService bizTeamProjectTaskService;
    @Override
    public JSONArray queryTaskUser(String id) {
        return JSONUtil.parseArray( bizTeamProjectTaskUserService.queryWithTaskId(id));
    }

    @Override
    public List<String> queryTaskUserId(String id) {
        return bizTeamProjectTaskUserService.queryWithTaskId(id).stream().map(BizTeamProjectTaskUser::getUserId).collect(Collectors.toList());
    }

    @Override
    public JSONObject queryTask(String id) {
        return JSONUtil.parseObj(bizTeamProjectTaskService.queryEntity(id));
    }
}
