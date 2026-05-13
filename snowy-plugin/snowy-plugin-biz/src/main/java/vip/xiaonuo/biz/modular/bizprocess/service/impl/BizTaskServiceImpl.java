package vip.xiaonuo.biz.modular.bizprocess.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Dict;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import org.camunda.bpm.engine.*;
import org.camunda.bpm.engine.form.TaskFormData;
import org.camunda.bpm.engine.history.HistoricTaskInstance;
import org.camunda.bpm.engine.history.HistoricTaskInstanceQuery;
import org.camunda.bpm.engine.history.HistoricVariableInstance;
import org.camunda.bpm.engine.history.HistoricVariableInstanceQuery;
import org.camunda.bpm.engine.impl.form.type.DateFormType;
import org.camunda.bpm.engine.task.Task;
import org.camunda.bpm.engine.task.TaskQuery;
import org.springframework.stereotype.Service;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.modular.bizprocess.enums.BizProcessTaskStateEnum;

import vip.xiaonuo.biz.modular.bizprocess.param.task.base.BizTaskCompleteParam;
import vip.xiaonuo.biz.modular.bizprocess.param.task.base.BizTaskIdParam;
import vip.xiaonuo.biz.modular.bizprocess.param.task.base.BizTaskRejectParam;

import vip.xiaonuo.biz.modular.bizprocess.param.task.base.BizTaskPageParam;
import vip.xiaonuo.biz.modular.bizprocess.result.base.Activity;
import vip.xiaonuo.biz.modular.bizprocess.result.base.UserTask;
import vip.xiaonuo.biz.modular.bizprocess.service.BizTaskService;
import vip.xiaonuo.biz.modular.org.entity.BizOrg;
import vip.xiaonuo.biz.modular.org.param.BizOrgIdParam;
import vip.xiaonuo.biz.modular.org.service.BizOrgService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.dev.api.DevSseApi;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class BizTaskServiceImpl  implements BizTaskService {


    @Resource
    TaskService taskService;

    @Resource
    RuntimeService runtimeService;


    @Resource
    HistoryService historyService;


    @Resource
    FormService formService;


    @Resource
    RepositoryService repositoryService;


    @Resource
    DevSseApi devSseApi;

    @Resource
    BizOrgService bizOrgService;


    @Override
    public Page<UserTask> page(BizTaskPageParam taskPageParam)  {

        Page<UserTask> page = new  Page<UserTask>();
        TaskQuery query =  taskService.createTaskQuery().taskAssignee((String) StpUtil.getLoginId());
        if(ObjectUtil.isNotEmpty(taskPageParam.getCategory())){
            query.processDefinitionKey(taskPageParam.getCategory());
        }

        if(ObjectUtil.isNotEmpty(taskPageParam.getStartCreateTime())){
            query.taskCreatedAfter(taskPageParam.getStartCreateTime());
        }
        if(ObjectUtil.isNotEmpty(taskPageParam.getEndCreateTime())){
            query.taskCreatedBefore(taskPageParam.getEndCreateTime());
        }
        if(ObjectUtil.isNotEmpty( taskPageParam.getSortOrder())){
            if(taskPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue())){
                query.orderByTaskCreateTime().asc();
            }else {
                query.orderByTaskCreateTime().desc();
            }
        }else {
            query.orderByTaskCreateTime().desc();
        }
        if(ObjectUtil.isNotEmpty(taskPageParam.getOrgId())){
            query = query.or();
            // 使用 or() 拼接多个条件
            for (BizOrg org : bizOrgService.getChildListById(bizOrgService.getAllOrgList(),taskPageParam.getOrgId(),true)) {
                query.processVariableValueEquals("org", org.getId());
            }
            query = query.endOr();
        }
        //设置总条数
        page.setTotal(query.count());
        if(ObjectUtil.isEmpty(taskPageParam.getSize())||taskPageParam.getSize()<=0){
            taskPageParam.setSize((int) page.getSize());
        }
        if(ObjectUtil.isEmpty(taskPageParam.getCurrent())||taskPageParam.getCurrent()<=0){
            taskPageParam.setCurrent(1);
        }
        long totalPages = (page.getTotal() + page.getSize() - 1) / page.getSize();
        if(taskPageParam.getCurrent()>totalPages&&totalPages>0){
            taskPageParam.setCurrent((int) totalPages);
        }
        int firstResult = ( taskPageParam.getCurrent() - 1) * taskPageParam.getSize();
        List<Task> tasks =  query.listPage(firstResult,taskPageParam.getSize());

        List<UserTask> userTasks =    tasks.stream().map(v->{
            UserTask userTask =   new UserTask();
            Map<String,Object> params =   runtimeService.getVariables(  v.getProcessInstanceId());
            userTask.setInstanceId( v.getProcessInstanceId());
            userTask.setId(v.getId());
            userTask.setCategory(v.getTaskDefinitionKey());
            userTask.setTitle((String) params.get("title"));
            userTask.setRemark((String) params.get("remark"));
            userTask.setPromoterId((String) params.get("initiator"));
            userTask.setCreateTime(v.getCreateTime());
            userTask.setVariable(params);
            if(ObjectUtil.isNotEmpty(params.get("org"))){
                userTask.setStartOrgTree(bizOrgService.queryOrgTreeById(new BizOrgIdParam().setId((String) params.get("org"))));
            }



            return userTask;

        }).collect(Collectors.toList());

        page.setPages(totalPages);
        page.setCurrent(taskPageParam.getCurrent());
        page.setSize(taskPageParam.getSize());
        page.setRecords(userTasks);


        return page;
    }

    @Override
    public Page<UserTask> list(BizTaskPageParam taskPageParam) {

        Page<UserTask> page = new  Page<UserTask>();
        TaskQuery query =  taskService.createTaskQuery().taskAssignee((String) StpUtil.getLoginId());

        if(ObjectUtil.isNotEmpty(taskPageParam.getCategory())){
            query.processDefinitionKey(taskPageParam.getCategory());
        }

        if(ObjectUtil.isNotEmpty(taskPageParam.getStartCreateTime())){
            query.taskCreatedAfter(taskPageParam.getStartCreateTime());
        }
        if(ObjectUtil.isNotEmpty(taskPageParam.getEndCreateTime())){
            query.taskCreatedBefore(taskPageParam.getEndCreateTime());
        }
        if(ObjectUtil.isNotEmpty( taskPageParam.getSortOrder())){
            if(taskPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue())){
                query.orderByTaskCreateTime().asc();
            }else {
                query.orderByTaskCreateTime().desc();
            }
        }else {
            query.orderByTaskCreateTime().desc();
        }
        //设置总条数
        page.setTotal(query.count());




        List<Task> tasks =  query.list();
        List<UserTask> userTasks =    tasks.stream().map(v->{
            UserTask userTask =   new UserTask();
            Map<String,Object> params =  runtimeService.getVariables(  v.getProcessInstanceId(), ListUtil.of("title","initiator"));
            userTask.setInstanceId( v.getProcessInstanceId());
            userTask.setId(v.getId());
            userTask.setCategory(v.getTaskDefinitionKey());
            userTask.setTitle((String) params.get("title"));
            userTask.setPromoterId((String) params.get("initiator"));
            userTask.setCreateTime(v.getCreateTime());

            return userTask;

        }).collect(Collectors.toList());
        page.setRecords(userTasks);


        return page;
    }


    @Override
    public Long count() {
        TaskQuery query =  taskService.createTaskQuery().taskAssignee((String) StpUtil.getLoginId());
        return query.count();
    }


    @Override
    public Page<UserTask> historyPage(BizTaskPageParam taskPageParam) {

        Page<UserTask> page = new  Page<UserTask>();


        HistoricTaskInstanceQuery query =   historyService.createHistoricTaskInstanceQuery().taskAssignee((String) StpUtil.getLoginId());

        if(ObjectUtil.isNotEmpty(taskPageParam.getCategory())){
            query.processDefinitionKey(taskPageParam.getCategory());
        }

        if(ObjectUtil.isNotEmpty(taskPageParam.getTitle())){
                query.processVariableValueLike("title","%"+taskPageParam.getTitle()+"%");
        }

        if(ObjectUtil.isNotEmpty(taskPageParam.getAmount())){
            query.processVariableValueLike("amount","%"+taskPageParam.getAmount()+"%");
       //     query.processVariableValueLike("amount",taskPageParam.getAmount());
        }




        if(ObjectUtil.isNotEmpty(taskPageParam.getStartCreateTime())){
            query.finishedAfter(taskPageParam.getStartCreateTime());
        }
        if(ObjectUtil.isNotEmpty(taskPageParam.getEndCreateTime())){
            query.finishedBefore(taskPageParam.getEndCreateTime());
        }
        if(ObjectUtil.isNotEmpty( taskPageParam.getSortOrder())){
            if(taskPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue())){

                query.orderByHistoricTaskInstanceEndTime().asc();
            }else {
                query.orderByHistoricTaskInstanceEndTime().desc();
            }
        }else {
            query.orderByHistoricTaskInstanceEndTime().desc();
        }
        //设置总条数
        page.setTotal(query.count());
        if(ObjectUtil.isEmpty(taskPageParam.getSize())||taskPageParam.getSize()<=0){
            taskPageParam.setSize((int) page.getSize());
        }
        if(ObjectUtil.isEmpty(taskPageParam.getCurrent())||taskPageParam.getCurrent()<=0){
            taskPageParam.setCurrent(1);
        }
        long totalPages = (page.getTotal() + page.getSize() - 1) / page.getSize();
        if(taskPageParam.getCurrent()>totalPages&&totalPages>0){
            taskPageParam.setCurrent((int) totalPages);
        }
        int firstResult = (int) (( taskPageParam.getCurrent() - 1) * taskPageParam.getSize());
        List<HistoricTaskInstance>  tasks =  query.listPage(firstResult,taskPageParam.getSize());
        List<UserTask> userTasks =    tasks.stream().map(v->{
            UserTask userTask =   new UserTask();
             HistoricVariableInstanceQuery historicVariableInstanceQuery = historyService.createHistoricVariableInstanceQuery().
                    processInstanceId(v.getProcessInstanceId());



             if(v.getTaskDefinitionKey().equals("Activity_pay_approval")||v.getTaskDefinitionKey().equals("Activity_payment_approval")){
                 historicVariableInstanceQuery.variableNameIn("title", "initiator","remark","amount","status");

             }else {
                 historicVariableInstanceQuery.variableNameIn("title", "initiator","remark","status");
             }


            List<HistoricVariableInstance> historicVariableInstances = historicVariableInstanceQuery.list();

            // 将查询结果收集到 Map 中
            Map<String, Object> params = historicVariableInstances.stream().filter(instance -> instance.getName() != null && instance.getValue() != null).collect(Collectors.toMap(HistoricVariableInstance::getName, HistoricVariableInstance::getValue,(existing, replacement) -> {
                // 处理键冲突的逻辑，这里选择保留现有的值
                return existing;
            }));
            userTask.setInstanceId(    v.getProcessInstanceId());
            userTask.setId(v.getId());
            userTask.setCategory(v.getTaskDefinitionKey());
            userTask.setTitle((String) params.get("title"));
            userTask.setPromoterId((String) params.get("initiator"));
            userTask.setRemark((String) params.get("remark"));
            userTask.setStatus((String) params.get("status"));
            userTask.setEndTime(v.getEndTime());
            userTask.setVariable(params);
            return userTask;

        }).collect(Collectors.toList());
        page.setPages(totalPages);
        page.setCurrent(taskPageParam.getCurrent());
        page.setSize(taskPageParam.getSize());
        page.setRecords(userTasks);


        return page;
    }

    @Override
    public Activity runtimeActivityDetail(BizTaskIdParam bizTaskIdParam) {
       Task task =   taskService.createTaskQuery().taskId(bizTaskIdParam.getId()).taskAssignee(StpLoginUserUtil.getLoginUser().getId()).singleResult();
       if(ObjectUtil.isEmpty(task)){
                throw  new CommonException("任务不存在或已完结");

       }


       Activity activity = new Activity();
       activity.setCategory(task.getTaskDefinitionKey());
       TaskFormData  formData =  formService.getTaskFormData(task.getId());
        Dict param = Dict.create();
       Map runVariables =  runtimeService.getVariables(task.getProcessInstanceId());
       formData.getFormFields().forEach(v->{
            param.set(v.getId(),runVariables.get(v.getId()));
        });





        activity.setVariables(param);
       activity.setTaskId(task.getId());
       activity.setProcessKey(   repositoryService.getProcessDefinition(task.getProcessDefinitionId()).getKey());

        return activity;
    }


    @Override
    public void rejectTask(BizTaskRejectParam param) {
        Task  t =   taskService.createTaskQuery().taskId(param.getId()).taskAssignee(StpLoginUserUtil.getLoginUser().getId()).singleResult();
        Map runVariables =  runtimeService.getVariables(t.getProcessInstanceId());
        String uid =  (String) runVariables.get("treasurer");
        List<String> ids=     (List<String>) runVariables.get("approveUserIdList");

        Dict dict =  Dict.create().set("approval",false).
                set("comment",param.getComment()).
                set("state",BizProcessTaskStateEnum.REJECT.getValue());
        formService.submitTaskForm(param.getId(),dict);


        if(ObjectUtil.isNotEmpty(ids)){
            ids.forEach(v->{
                devSseApi.sendFlushProcessNoticeToClientByLoginId(v);
            });
        }
        if(ObjectUtil.isNotEmpty(uid)){
            devSseApi.sendFlushProcessNoticeToClientByLoginId(uid);
        }
        if(ObjectUtil.isEmpty(t)){
            throw new CommonException("任务不存在！");
        }


    }

    @Override
    public void completeTask(BizTaskCompleteParam param) {
        Task  t =   taskService.createTaskQuery().taskId(param.getId()).taskAssignee(StpLoginUserUtil.getLoginUser().getId()).singleResult();
        if(ObjectUtil.isEmpty(t)){
            throw new CommonException("任务不存在！");
        }

        Map runVariables =  runtimeService.getVariables(t.getProcessInstanceId());
        String uid =  (String) runVariables.get("treasurer");
        List<String> ids=     (List<String>) runVariables.get("approveUserIdList");
        formService.getTaskFormData(t.getId()).getFormFields().stream().forEach(v->{
            if(v.getType() instanceof  DateFormType){
                if(param.getForm().containsKey(v.getId())){
                    param.getForm().put(v.getId(),     DateUtil.parse((String) param.getForm().get(v.getId())));
                }
            }



        });



        formService.getStartFormData(t.getProcessDefinitionId()).getFormFields().forEach(v->{
            if(v.getProperties().containsKey("required")){
                if(ObjectUtil.isEmpty(runVariables.get(v.getId()))){
                    throw  new CommonException(v.getLabel()+"不能为空");
                }
            }
        });



        Boolean approval = (Boolean) param.getForm().get("approval");
        if(ObjectUtil.isEmpty(approval)|| !approval){
            BizTaskRejectParam rejectParam = new BizTaskRejectParam();
            rejectParam.setId(param.getId());
            rejectParam.setComment((String) param.getForm().get("comment"));
            rejectTask(rejectParam);
            return;
        }
        param.getForm().put("state", BizProcessTaskStateEnum.AGREE.getValue());
        formService.submitTaskForm(param.getId(),param.getForm());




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
