package vip.xiaonuo.tenant.core.listener;


import cn.hutool.json.JSONArray;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import vip.xiaonuo.common.cache.CommonCacheOperator;
import vip.xiaonuo.common.listener.CommonDataChangeListener;

import java.util.List;

@Component
public class TenantsDataChangeListener implements CommonDataChangeListener {
    @Resource
    private CommonCacheOperator commonCacheOperator;

    //新增租户逻辑
    @Override
    public void doAddWithDataIdList(String dataType, List<String> dataIdList) {

    }

    //批量新增
    @Override
    public void doAddWithDataList(String dataType, JSONArray jsonArray) {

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
