package vip.xiaonuo.biz.modular.bizprocess.strategy.activityparticipantquery;

import cn.hutool.core.util.ObjectUtil;
import jakarta.annotation.Resource;
import org.camunda.bpm.engine.HistoryService;
import org.camunda.bpm.engine.history.HistoricDetail;
import org.camunda.bpm.engine.history.HistoricTaskInstance;
import org.camunda.bpm.engine.impl.persistence.entity.HistoricFormPropertyEntity;
import vip.xiaonuo.biz.modular.bizprocess.result.base.UserActivity;
import vip.xiaonuo.biz.modular.bizprocess.result.base.UserTaskDetail;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.biz.modular.user.service.BizUserService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *活动查参与人查询策略
 */

public abstract class  ActivityParticipantQueryStrategy {

   public abstract UserActivity query(String processInstanceId);



   protected UserTaskDetail createUserTaskDetail(HistoryService historyService ,String processId, BizUser bizUser,String key) {

      HistoricTaskInstance      historicTaskInstance = historyService.createHistoricTaskInstanceQuery().taskAssignee(bizUser.getId()).
              processInstanceId(processId).taskDefinitionKey(key)
              .singleResult();



      UserTaskDetail userTaskDetail = new UserTaskDetail();
      Map<String, Object> formDataMap = new HashMap<>();
      userTaskDetail.setForm(formDataMap);
      userTaskDetail.setBizUser(bizUser);
      if (ObjectUtil.isNotEmpty(historicTaskInstance)) {
         List<HistoricDetail> historicDetails = historyService.createHistoricDetailQuery()
                 .taskId(historicTaskInstance.getId())
                 .formFields()
                 .list();

         for (HistoricDetail historicDetail : historicDetails) {
            if (historicDetail instanceof HistoricFormPropertyEntity formField) {
               formDataMap.put(formField.getFieldId(), formField.getFieldValue());
            }
         }

         userTaskDetail.setStartTime(historicTaskInstance.getStartTime());
         userTaskDetail.setEndTime(historicTaskInstance.getEndTime());
      }
      return userTaskDetail;
   }


}
