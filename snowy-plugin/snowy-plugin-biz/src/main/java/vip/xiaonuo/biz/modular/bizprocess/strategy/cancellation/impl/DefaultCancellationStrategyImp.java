package vip.xiaonuo.biz.modular.bizprocess.strategy.cancellation.impl;

import cn.hutool.core.util.ObjectUtil;
import jakarta.annotation.Resource;
import org.camunda.bpm.engine.HistoryService;
import org.camunda.bpm.engine.RuntimeService;
import org.camunda.bpm.engine.TaskService;
import org.camunda.bpm.engine.history.HistoricTaskInstance;
import org.camunda.bpm.engine.history.HistoricTaskInstanceQuery;
import org.camunda.bpm.engine.runtime.ProcessInstance;
import org.camunda.bpm.engine.task.Task;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.core.enums.BizBuildInEnum;
import vip.xiaonuo.biz.modular.bizprocess.enums.BizProcessActivityEnum;
import vip.xiaonuo.biz.modular.bizprocess.param.process.base.BizProcessCancelParam;
import vip.xiaonuo.biz.modular.bizprocess.strategy.cancellation.CancellationStrategy;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.dev.api.DevSseApi;

import java.util.List;
import java.util.Map;


/**
 * 默认流程取消策略
 */
@Component("default")
public class DefaultCancellationStrategyImp implements CancellationStrategy {

    @Resource
    TaskService taskService;

    @Resource
    RuntimeService runtimeService;

    @Resource
    HistoryService historyService;

    @Resource
    DevSseApi devSseApi;



    @Override
    @Transactional
    public void cancel(BizProcessCancelParam param) {


        ProcessInstance processInstance = runtimeService.createProcessInstanceQuery().processInstanceId(param.getId()).singleResult();
        if(ObjectUtil.isEmpty(processInstance)){
            throw  new CommonException("流程不存在无法取消！");
        }

        // 创建历史任务实例查询
        HistoricTaskInstanceQuery query = historyService.createHistoricTaskInstanceQuery()
                .processInstanceId(processInstance.getProcessInstanceId())
                .finished(); // 只查询已完成的任务
        // 执行查询并获取结果



        List<String> ROLE_CODE_LIST = StpLoginUserUtil.getLoginUser().getRoleCodeList();
        //
        boolean isSuperAdmin =    ROLE_CODE_LIST.contains(BizBuildInEnum.BUILD_IN_USER_ACCOUNT.getValue());

        //如果是超管直接跳过这一步
        if(!isSuperAdmin){
            List<HistoricTaskInstance> completedTasks = query.list();
            if(ObjectUtil.isNotEmpty(completedTasks)){
                throw  new CommonException("流程已经有人审批无法取消！");
            }

        }
        List<Task> list = taskService.createTaskQuery().processInstanceId(processInstance.getProcessInstanceId()).list();
        if(ObjectUtil.isEmpty(list)){
            throw  new CommonException("没有用户任务无法取消");
        }



        Map runVariables =  runtimeService.getVariables(param.getId());
        String uid =  (String) runVariables.get("treasurer");
        List<String> ids=   (List<String>) runVariables.get("approveUserIdList");
        runtimeService.createProcessInstanceModification(processInstance.getProcessInstanceId())
                .cancelAllForActivity(list.get(0).getTaskDefinitionKey()).
                startBeforeActivity(BizProcessActivityEnum.Activity_REJECT.getValue())
                .setVariable("approval",false).setVariable("cancel",true).
                setAnnotation("用户取消任务").execute();
        if(ObjectUtil.isNotEmpty(ids)){
            ids.forEach(v->{
                devSseApi.sendFlushProcessNoticeToClientByLoginId(v);
            });
        }
        if(ObjectUtil.isNotEmpty(uid)){
            devSseApi.sendFlushProcessNoticeToClientByLoginId(uid);
        }
    }
}
