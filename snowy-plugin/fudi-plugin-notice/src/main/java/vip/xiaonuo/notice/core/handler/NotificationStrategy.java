package vip.xiaonuo.notice.core.handler;


import cn.hutool.json.JSONArray;

import java.util.List;

public interface NotificationStrategy {

    void doAddWithDataList(JSONArray jsonArray);

    void doUpdateWithDataList(JSONArray jsonArray);

    void doDeleteWithDataIdList(List<String> dataIdList);



}
