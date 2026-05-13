package vip.xiaonuo.notice.core.listener;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONArray;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.api.BizTeamProjectTaskApi;
import vip.xiaonuo.common.listener.CommonDataChangeListener;
import vip.xiaonuo.notice.core.handler.NotificationStrategy;

import java.util.List;
import java.util.Map;

@Component
public class NoticeDataChangeListener implements CommonDataChangeListener {



    @Resource
    private Map<String, NotificationStrategy> notificationStrategyMap;

    @Override
    public void doAddWithDataIdList(String dataType, List<String> dataIdList) {

    }

    @Override
    public void doAddWithDataList(String dataType, JSONArray jsonArray) {
        String suffix = "_NOTIFY";
        String key = dataType+ suffix;
        if(ObjectUtil.isNotEmpty(notificationStrategyMap.get(key))){
            notificationStrategyMap.get(key).doAddWithDataList(jsonArray);
        }
    }

    @Override
    public void doUpdateWithDataIdList(String dataType, List<String> dataIdList) {

    }

    @Override
    public void doUpdateWithDataList(String dataType, JSONArray jsonArray) {

    }

    @Override
    public void doDeleteWithDataIdList(String dataType, List<String> dataIdList) {

    }
}
