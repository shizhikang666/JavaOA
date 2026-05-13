package vip.xiaonuo.biz.modular.bizteamproject.provider;

import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.api.BizTeamProjectApi;
import vip.xiaonuo.biz.modular.bizteamproject.service.BizTeamProjectService;


@Component
public class BizTeamProjectApiProvider implements BizTeamProjectApi {

    @Resource
    BizTeamProjectService bizTeamProjectService;


    @Override
    public JSONObject queryTeamProjectEntity(String id) {
        return JSONUtil.parseObj(bizTeamProjectService.queryEntity(id));
    }
}
