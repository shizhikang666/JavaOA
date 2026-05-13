package vip.xiaonuo.notice.core.handler.imp;

import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import jakarta.annotation.Resource;
import org.joda.time.DateTime;
import org.springframework.stereotype.Component;
import vip.xiaonuo.dev.api.DevMessageApi;
import vip.xiaonuo.notice.core.handler.NotificationStrategy;

import java.sql.Array;
import java.util.Date;
import java.util.List;
@Component("BIZ_PAYROLL_NOTIFY")
public class BizPayrollStrategy implements NotificationStrategy {
    @Resource
    DevMessageApi devMessageApi;
    final  String  addTemp = "你的{}的工资条更新了，请在个人中心查看";
    final  String href= "/usercenter?tab=userPayroll&time={}";
    final  String sub = "工资单";
    @Override
    public void doAddWithDataList(JSONArray jsonArray) {
        jsonArray.forEach(v->{
          String id =(String)  ((JSONObject) v).get("user");
          Date dateTime  =(Date)  ((JSONObject) v).get("salaryTime");
          String formatDate = DateUtil.format(dateTime,"yyyy年MM月");
          devMessageApi.sendMessageWithContentHref(
                  ListUtil.toList(id),sub,
                  StrUtil.format(addTemp,formatDate)
                  ,StrUtil.format(href,dateTime.getTime()));
        });
    }

    @Override
    public void doUpdateWithDataList(JSONArray jsonArray) {

    }

    @Override
    public void doDeleteWithDataIdList(List<String> dataIdList) {

    }
}
