package vip.xiaonuo.biz.api;


import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;

import java.util.List;

public interface BizTeamProjectTaskApi {
    JSONArray queryTaskUser(String id);
    List<String> queryTaskUserId(String id);

    JSONObject queryTask(String id);
}
