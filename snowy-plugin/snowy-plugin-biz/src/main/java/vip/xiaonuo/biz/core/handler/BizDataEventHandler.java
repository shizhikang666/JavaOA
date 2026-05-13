package vip.xiaonuo.biz.core.handler;

import cn.hutool.json.JSONArray;

import java.util.List;

public interface BizDataEventHandler {
    /**
     * 处理数据变更
     *
     * @param jsonArray 数据列表
     */
    void addHandle(JSONArray jsonArray);

    void removeHandle(List<String> ids);


    void editHandle(JSONArray jsonArray);


}
