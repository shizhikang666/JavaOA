package vip.xiaonuo.biz.modular.bizprocess.strategy.activityparticipantquery.impl;


import cn.hutool.core.util.ObjectUtil;
import jakarta.annotation.Resource;
import org.camunda.bpm.engine.HistoryService;
import org.camunda.bpm.engine.history.HistoricDetail;
import org.camunda.bpm.engine.history.HistoricTaskInstance;
import org.camunda.bpm.engine.history.HistoricVariableInstance;
import org.camunda.bpm.engine.impl.persistence.entity.HistoricFormPropertyEntity;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.modular.bizprocess.result.base.UserActivity;
import vip.xiaonuo.biz.modular.bizprocess.result.base.UserTaskDetail;
import vip.xiaonuo.biz.modular.bizprocess.strategy.activityparticipantquery.ActivityParticipantQueryStrategy;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.biz.modular.user.service.BizUserService;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component("Activity_approval")
public class BaseApprovalActivityParticipantQueryStrategy  extends ActivityParticipantQueryStrategy {

    final  String key = "Activity_approval";
    @Resource
    HistoryService historyService;

    @Resource
    BizUserService userService;

    @Override
    public UserActivity query(String processInstanceId) {
      UserActivity  userActivity = new UserActivity();

      userActivity.setTaskDetailList(new ArrayList<>());
      userActivity.setCategory(key);
      HistoricVariableInstance  variableInstance = historyService.createHistoricVariableInstanceQuery().processInstanceId(processInstanceId).variableName("approveUserIdList").singleResult();
      if(ObjectUtil.isEmpty(variableInstance)){
          return  userActivity;
      }
      List<String> list = (List<String>) variableInstance.getValue();
      if(ObjectUtil.isEmpty(list)){
          return  userActivity;
      }

        List<BizUser> bizUsers = userService.queryEntityList(list);
        Map<String, BizUser> userMap = bizUsers.stream()
                .collect(Collectors.toMap(BizUser::getId, Function.identity(), (v1, v2) -> v1));

        List<UserTaskDetail> list1 = list.stream()
                .map(userId -> {
                    BizUser user = userMap.get(userId);
                    if (user == null) return null;
                    return this.createUserTaskDetail(historyService, processInstanceId, user, key);
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        userActivity.setTaskDetailList(list1);




        return userActivity;
    }
}
