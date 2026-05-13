package vip.xiaonuo.biz.modular.bizprocess.strategy.activityparticipantquery.impl;


import cn.hutool.core.util.ObjectUtil;
import jakarta.annotation.Resource;
import org.camunda.bpm.engine.HistoryService;
import org.camunda.bpm.engine.history.HistoricVariableInstance;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.modular.bizprocess.result.base.UserActivity;
import vip.xiaonuo.biz.modular.bizprocess.strategy.activityparticipantquery.ActivityParticipantQueryStrategy;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.common.exception.CommonException;

import java.util.ArrayList;
import java.util.List;

@Component("Activity_pay_approval")
public class PayApprovalActivityParticipantQueryStrategy extends ActivityParticipantQueryStrategy {

    final  String key = "Activity_pay_approval";

    @Resource
    HistoryService historyService;

    @Resource
    BizUserService userService;
    @Override
    public UserActivity query(String processInstanceId) {
        UserActivity  userActivity = new UserActivity();
        userActivity.setTaskDetailList(new ArrayList<>());
        userActivity.setCategory(key);
        HistoricVariableInstance variableInstance = this.historyService
                .createHistoricVariableInstanceQuery()
                        .processInstanceId(processInstanceId).
                        variableName("treasurer")
                        .singleResult();
        if(ObjectUtil.isEmpty(variableInstance)){
            return  userActivity;
        }
        String id = (String) variableInstance.getValue();
        BizUser bizUser =   userService.queryEntity(id);
        if (ObjectUtil.isEmpty(bizUser)){
            throw  new CommonException("任务参与用户已删除 用户编号{} ,任务类型 {}",id,key);


        }
        userActivity.setTaskDetailList(
                List.of(this.createUserTaskDetail(historyService,processInstanceId,bizUser,key))
        );







        return userActivity;



    }
}
