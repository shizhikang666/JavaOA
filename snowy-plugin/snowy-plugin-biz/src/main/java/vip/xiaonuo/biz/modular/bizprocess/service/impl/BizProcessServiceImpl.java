package vip.xiaonuo.biz.modular.bizprocess.service.impl;

import cn.dev33.satoken.stp.StpUtil;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.lang.Dict;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import org.camunda.bpm.engine.*;
import org.camunda.bpm.engine.form.FormField;
import org.camunda.bpm.engine.form.StartFormData;
import org.camunda.bpm.engine.history.*;
import org.camunda.bpm.engine.impl.QueryOperator;
import org.camunda.bpm.engine.impl.QueryVariableValue;
import org.camunda.bpm.engine.impl.persistence.entity.ProcessDefinitionEntity;
import org.camunda.bpm.engine.impl.task.TaskDefinition;
import org.camunda.bpm.engine.repository.ProcessDefinition;
import org.camunda.bpm.engine.runtime.Execution;
import org.camunda.bpm.engine.runtime.ProcessInstance;
import org.camunda.bpm.engine.runtime.ProcessInstanceQuery;
import org.camunda.bpm.engine.runtime.VariableInstance;
import org.springframework.stereotype.Service;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.modular.bizfilerelation.entity.BizFile;
import vip.xiaonuo.biz.modular.bizfilerelation.service.BizFileService;
import vip.xiaonuo.biz.modular.bizleaveapplication.enums.BizLeaveApplicationEnum;
import vip.xiaonuo.biz.modular.bizprocess.enums.BizProcessCategoryEnums;
import vip.xiaonuo.biz.modular.bizprocess.enums.BizProcessTitleEnums;
import vip.xiaonuo.biz.modular.bizprocess.param.process.base.*;
import vip.xiaonuo.biz.modular.bizprocess.param.process.payment.BizPaymentParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.personnel.BizLeaveApplicationEditParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.personnel.BizLeaveApplicationParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.procure.BizProcessProcureParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.reimbursement.BizProcessMakePaymentParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.reimbursement.BizProcessReimbursementParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.warehouse.BizProcureInWareHouseParam;
import vip.xiaonuo.biz.modular.bizprocess.result.base.*;
import vip.xiaonuo.biz.modular.bizprocess.service.BizBaseProcessService;
import vip.xiaonuo.biz.modular.bizprocess.service.BizProcessService;
import vip.xiaonuo.biz.modular.bizprocess.util.ActivityParticipantQueryStrategyFactory;
import vip.xiaonuo.biz.modular.bizprocess.util.CancellationStrategyFactory;
import vip.xiaonuo.biz.modular.org.entity.BizOrg;
import vip.xiaonuo.biz.modular.org.param.BizOrgIdParam;
import vip.xiaonuo.biz.modular.org.service.BizOrgService;
import vip.xiaonuo.biz.modular.saleproject.entity.BizSaleProject;
import vip.xiaonuo.biz.modular.settlementaccount.enums.SettlementCategoryEnum;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class BizProcessServiceImpl implements BizProcessService {

    @Resource
    private RuntimeService runtimeService;


    @Resource
    private BizBaseProcessService baseProcessService;
    @Resource
    private HistoryService historyService;

    @Resource
    private  BizOrgService bizorgService;

    @Resource
    private  FormService formService;
    @Resource
    private BizFileService bizFileService;

    @Resource
    private RepositoryService repositoryService;

    @Resource
    private BizUserService bizUserService;

    @Resource
    ActivityParticipantQueryStrategyFactory activityParticipantQueryStrategyFactory;

    @Resource
    private CancellationStrategyFactory cancellationStrategyFactory;

    @Resource
    private BizOrgService bizOrgService;



    @Override
    public Page<UserProcess> startPage(BizProcessPageParam bizProcessPageParam) {

        Page<UserProcess> page = new Page<>();

        String userId = (String) StpUtil.getLoginId();

        // 1. 查询未完成的流程（EndTime == null）
        HistoricProcessInstanceQuery unfinishedQuery = historyService
                .createHistoricProcessInstanceQuery()
                .startedBy(userId)
                .unfinished(); // 未完成
        // 条件筛选
        if (ObjectUtil.isNotEmpty(bizProcessPageParam.getCategory())) {
            unfinishedQuery.processDefinitionKey(bizProcessPageParam.getCategory());
        }
        if (ObjectUtil.isNotEmpty(bizProcessPageParam.getTitle())) {
            unfinishedQuery.variableValueLike("title", "%" + bizProcessPageParam.getTitle() + "%");
        }
        if (ObjectUtil.isNotEmpty(bizProcessPageParam.getAmount())) {
            unfinishedQuery.variableValueLike("amount", "%" + bizProcessPageParam.getAmount() + "%");
        }
        // 按开始时间排序
        unfinishedQuery.orderByProcessInstanceStartTime().desc();
        List<HistoricProcessInstance> unfinishedList = unfinishedQuery.list();

        // 2. 查询已完成的流程（EndTime != null）
        HistoricProcessInstanceQuery finishedQuery = historyService
                .createHistoricProcessInstanceQuery()
                .startedBy(userId)
                .finished(); // 已完成
        if (ObjectUtil.isNotEmpty(bizProcessPageParam.getCategory())) {
            finishedQuery.processDefinitionKey(bizProcessPageParam.getCategory());
        }
        if (ObjectUtil.isNotEmpty(bizProcessPageParam.getTitle())) {
            finishedQuery.variableValueLike("title", "%" + bizProcessPageParam.getTitle() + "%");
        }
        if (ObjectUtil.isNotEmpty(bizProcessPageParam.getAmount())) {
            finishedQuery.variableValueLike("amount", "%" + bizProcessPageParam.getAmount() + "%");
        }
        finishedQuery.orderByProcessInstanceStartTime().desc();
        List<HistoricProcessInstance> finishedList = finishedQuery.list();

        // 3. 拼接结果（unfinished 在前）
        List<HistoricProcessInstance> all = new ArrayList<>();
        all.addAll(unfinishedList);
        all.addAll(finishedList);

        // 4. 统计总数
        page.setTotal(all.size());

        // 5. 手动分页
        int size = bizProcessPageParam.getSize() == null || bizProcessPageParam.getSize() <= 0
                ? 10
                : bizProcessPageParam.getSize();
        int current = bizProcessPageParam.getCurrent() == null || bizProcessPageParam.getCurrent() <= 0
                ? 1
                : bizProcessPageParam.getCurrent();
        int fromIndex = (current - 1) * size;
        int toIndex = Math.min(fromIndex + size, all.size());
        List<HistoricProcessInstance> pageList = fromIndex >= all.size() ? Collections.emptyList() : all.subList(fromIndex, toIndex);

        // 6. 转换为 UserProcess
        List<UserProcess> userProcessList = pageList.stream().map(v -> {
            UserProcess userProcess = new UserProcess();
            List<HistoricVariableInstance> vars = historyService
                    .createHistoricVariableInstanceQuery()
                    .processInstanceId(v.getId())
                    .variableNameIn("title", "status", "remark", "amount","isEdit")
                    .list();

            Map<String, Object> params = vars.stream()
                    .filter(inst -> inst.getName() != null && inst.getValue() != null)
                    .collect(Collectors.toMap(HistoricVariableInstance::getName, HistoricVariableInstance::getValue, (a, b) -> a));

            userProcess.setCategory(v.getProcessDefinitionKey());
            userProcess.setTitle((String) params.get("title"));
            userProcess.setEndTime(v.getEndTime());
            userProcess.setCreateTime(v.getStartTime());
            userProcess.setStatus((String) params.get("status"));
            userProcess.setRemark((String) params.get("remark"));
            userProcess.setId(v.getId());
            userProcess.setInstanceId(v.getId());
            userProcess.setVariable(params);
            userProcess.setStartUserId(v.getStartUserId());
            userProcess.setIsEdit((Boolean) params.get("isEdit"));
            return userProcess;
        }).toList();

        page.setRecords(userProcessList);
        page.setSize(size);
        page.setCurrent(current);
        page.setPages((page.getTotal() + size - 1) / size);

        return page;
    }
    @Override
    public Page<UserProcess> page(BizProcessPageParam bizProcessPageParam) {

        Page<UserProcess> page = new  Page<UserProcess>();
        HistoricProcessInstanceQuery query = historyService.createHistoricProcessInstanceQuery();
        boolean containsSuperAdmin =  StpLoginUserUtil.getLoginUser().getRoleCodeList().contains("superAdmin");

        if(containsSuperAdmin){
            query.variableValueEquals("tenantId", StpLoginUserUtil.getLoginUser().getTenantId());
        }
        else if(ObjectUtil.isNotEmpty(StpLoginUserUtil.getLoginUserDataScope())){
           query = query.or();
           // 使用 or() 拼接多个条件
            for (String org : StpLoginUserUtil.getLoginUserDataScope()) {
                query.variableValueEquals("org", org);
            }
           query = query.endOr();

        }else {
            query.startedBy((String)StpUtil.getLoginId());
        }


        if(ObjectUtil.isNotEmpty(bizProcessPageParam.getOrgId())){
            List<String> org = bizorgService.getChildListById(bizorgService.getAllOrgList(),bizProcessPageParam.getOrgId(),true).stream().map(BizOrg::getId).collect(Collectors.toList());
            query = query.or();
            // 使用 or() 拼接多个条件
            for (String orgId : org) {
                query.variableValueEquals("org", orgId);
            }
            query = query.endOr();

        }


        if(ObjectUtil.isNotEmpty(bizProcessPageParam.getCategory())){
            query.processDefinitionKey(bizProcessPageParam.getCategory());
        }
        if(ObjectUtil.isNotEmpty(bizProcessPageParam.getTitle())){
            query.variableValueLike("title","%"+bizProcessPageParam.getTitle()+"%");

        }

        if(ObjectUtil.isNotEmpty(bizProcessPageParam.getAmount())){
            query.variableValueLike("amount","%"+bizProcessPageParam.getAmount()+"%");
            //     query.processVariableValueLike("amount",taskPageParam.getAmount());
        }
        if(ObjectUtil.isNotEmpty(bizProcessPageParam.getStartCreateTime())){
            query.finishedAfter(bizProcessPageParam.getStartCreateTime());
        }
        if(ObjectUtil.isNotEmpty(bizProcessPageParam.getEndCreateTime())){
            query.finishedBefore(bizProcessPageParam.getEndCreateTime());
        }
        if(ObjectUtil.isNotEmpty( bizProcessPageParam.getSortOrder())){
            if(bizProcessPageParam.getSortOrder().equals(CommonSortOrderEnum.DESC.getValue().toLowerCase())){
                query.orderByProcessInstanceStartTime().desc();
            }else {
                query.orderByProcessInstanceStartTime().asc();

            }
        }else {
            query.orderByProcessInstanceStartTime().desc();
        }
        //设置总条数
        page.setTotal(query.count());
        if(ObjectUtil.isEmpty(bizProcessPageParam.getSize())||bizProcessPageParam.getSize()<=0){
            bizProcessPageParam.setSize((int) page.getSize());
        }
        if(ObjectUtil.isEmpty(bizProcessPageParam.getCurrent())||bizProcessPageParam.getCurrent()<=0){
            bizProcessPageParam.setCurrent(1);
        }
        long totalPages = (page.getTotal() + page.getSize() - 1) / page.getSize();
        if(bizProcessPageParam.getCurrent()>totalPages&&totalPages>0){
            bizProcessPageParam.setCurrent((int) totalPages);
        }
        int firstResult = (int) (( bizProcessPageParam.getCurrent() - 1) * bizProcessPageParam.getSize());

        List<HistoricProcessInstance>  tasks =  query.listPage(firstResult,bizProcessPageParam.getSize());

        List<UserProcess> UserProcessList =    tasks.stream().map(v->{
            UserProcess userProcess =   new UserProcess();

            List<HistoricVariableInstance> historicVariableInstances =    historyService.createHistoricVariableInstanceQuery().
                    processInstanceId(v.getId())
                    .variableNameIn("title","status","remark","amount")
                    .list();
            // 将查询结果收集到 Map 中
            Map<String, Object> params = historicVariableInstances.stream().filter(instance -> instance.getName() != null && instance.getValue() != null).collect(Collectors.toMap(HistoricVariableInstance::getName, HistoricVariableInstance::getValue,(existing, replacement) -> {
                // 处理键冲突的逻辑，这里选择保留现有的值
                return existing;
            }));
            userProcess.setCategory(v.getProcessDefinitionKey());
            userProcess.setTitle((String) params.get("title"));
            userProcess.setEndTime(v.getEndTime());
            userProcess.setCreateTime(v.getStartTime());
            userProcess.setStatus((String) params.get("status"));
            userProcess.setRemark((String) params.get("remark"));
            userProcess.setId(v.getId());
            userProcess.setInstanceId(v.getId());
            userProcess.setVariable(params);
            userProcess.setStartUserId(v.getStartUserId());


            return userProcess;

        }).toList();
        page.setPages(totalPages);
        page.setCurrent(bizProcessPageParam.getCurrent());
        page.setSize(bizProcessPageParam.getSize());
        page.setRecords(UserProcessList);
        return page;
    }

    @Override
    public UserProcessDetail processDetail(BizProcessIdParam param) {

        HistoricProcessInstance historicProcessInstance =    historyService.createHistoricProcessInstanceQuery().processInstanceId(param.getId()).singleResult();
        if(ObjectUtil.isEmpty(historicProcessInstance)){
            throw  new CommonException("流程实例不存在！");
        }
        UserProcessDetail processDetail = new UserProcessDetail();
        UserProcess userProcess =   new UserProcess();
        List<HistoricVariableInstance> historicVariableInstances = historyService.
                createHistoricVariableInstanceQuery().
                variableNameIn("copyUserIdList","title","status")
                .processInstanceId(historicProcessInstance.getId()).list();
        // 将查询结果收集到 Map 中
        Map<String, Object> params = historicVariableInstances.stream().filter(instance -> instance.getName() != null && instance.getValue() != null).collect(Collectors.toMap(HistoricVariableInstance::getName, HistoricVariableInstance::getValue, (existing, replacement) -> {
            // 处理键冲突的逻辑，这里选择保留现有的值
            return existing;
        }));




        userProcess.setCategory(historicProcessInstance.getProcessDefinitionKey());
        userProcess.setTitle((String) params.get("title"));
        userProcess.setEndTime(historicProcessInstance.getEndTime());
        userProcess.setCreateTime(historicProcessInstance.getStartTime());
        userProcess.setStatus((String) params.get("status"));
        userProcess.setId(historicProcessInstance.getId());
        userProcess.setInstanceId(historicProcessInstance.getId());
        List<BizUser> ccUser = new ArrayList<>();
        List<String> copyUserIds = (List<String>) params.get("copyUserIdList");
        if(ObjectUtil.isNotEmpty(copyUserIds)){
            ccUser =bizUserService.queryEntityList(copyUserIds);
        }
        processDetail.setUserProcess(userProcess);
        processDetail.setCcUser(ccUser);
        processDetail.setStartUser(  bizUserService.queryEntity(historicProcessInstance.getStartUserId()));
        processDetail.setStartOrgTree(  bizOrgService.queryOrgTreeById(new BizOrgIdParam().setId(processDetail.getStartUser().getOrgId())));

        ProcessDefinitionEntity definition = (ProcessDefinitionEntity) repositoryService.getProcessDefinition(historicProcessInstance.getProcessDefinitionId());
        Map<String,TaskDefinition>  definitionMap =    definition.getTaskDefinitions();
        if(ObjectUtil.isNotEmpty(definitionMap)){
            List<UserActivity> userActivityList =  definitionMap.entrySet().stream().map(v-> {
              UserActivity activity  =  activityParticipantQueryStrategyFactory.getStrategy(v.getKey()).query(param.getId());
              activity.setName(v.getValue().getNameExpression().getExpressionText());
              return  activity;
            }).collect(Collectors.toList());
            processDetail.setUserActivityList(userActivityList);
         }

        return  processDetail;
    }

    @Override
    public List<BizFile> getProcessFileList(BizProcessIdParam param) {

        HistoricProcessInstance historicProcessInstance = historyService.createHistoricProcessInstanceQuery().processInstanceId(param.getId()).singleResult();
        if(ObjectUtil.isEmpty(historicProcessInstance)){
            throw  new CommonException("流程实例不存在！");
        }

        HistoricVariableInstance historicVariableInstance = historyService.
                createHistoricVariableInstanceQuery().variableName("fileIdList")
                .processInstanceId(historicProcessInstance.getId()).singleResult();

         if( ObjectUtil.isEmpty(historicVariableInstance)){
             return ListUtil.empty();
         }
         List<String> fileIds =  (List<String>)historicVariableInstance.getValue();

        if( ObjectUtil.isEmpty(fileIds)){
            return ListUtil.empty();
        }

         return  bizFileService.queryEntryList(fileIds);





    }


//    @Override
//    public List<Variable>  processVariable(BizProcessVariableParam param) {
//        HistoricProcessInstance historicProcessInstance =    historyService.createHistoricProcessInstanceQuery().processInstanceId(param.getId()).singleResult();
//        if(ObjectUtil.isEmpty(historicProcessInstance)){
//            throw  new CommonException("流程实例不存在！");
//        }
//        HistoricVariableInstanceQuery query =    historyService.createHistoricVariableInstanceQuery().processInstanceId(param.getId());;
//        if(ObjectUtil.isNotEmpty(param.getFields())){
//            query.variableNameIn(param.getFields().toArray(new String[param.getFields().size()]));
//        }
//        List<HistoricVariableInstance> historicVariableInstanceList =query.list();
//
//
//
//        return  historicVariableInstanceList.stream().map(v->{
//            Variable variable =new  Variable();
//            variable.setValue(v.getValue());
//            variable.setName(v.getName());
//
//            return variable;
//        }).collect(Collectors.toList());
//
//
//    }


    @Override
    public List<Variable> processVariable(BizProcessVariableParam param) {
        // 1. 获取历史流程实例
        HistoricProcessInstance historicProcessInstance = historyService
                .createHistoricProcessInstanceQuery()
                .processInstanceId(param.getId())
                .singleResult();

        if (ObjectUtil.isEmpty(historicProcessInstance)) {
            throw new CommonException("流程实例不存在！");
        }

        // 2. 获取启动表单定义
        StartFormData startFormData = formService.getStartFormData(
                historicProcessInstance.getProcessDefinitionId());

        Map<String, FormField> formFieldMap = startFormData.getFormFields()
                .stream()
                .collect(Collectors.toMap(
                        FormField::getId,
                        Function.identity(),
                        (existing, replacement) -> {
                            // 策略1：保留第一个出现的字段
                           // return existing;

                            // 策略2：或者选择保留第二个
                             return replacement;

                            // 策略3：记录日志并选择其中一个
                            // log.warn("发现重复的表单字段ID: {}, 选择保留第一个", existing.getId());
                            // return existing;

                            // 策略4：合并字段属性（如果可能）
                            // return mergeFormFields(existing, replacement);
                        }
                ));

        // 4. 查询历史变量
        HistoricVariableInstanceQuery query = historyService
                .createHistoricVariableInstanceQuery()
                .processInstanceId(param.getId());

        if (ObjectUtil.isNotEmpty(param.getFields())) {
            query.variableNameIn(param.getFields().toArray(new String[0]));
        }

        List<HistoricVariableInstance> historicVariableInstanceList = query.list();

        // 5. 转换为 Variable 对象
        return historicVariableInstanceList.stream().map(v -> {
            Variable variable = new Variable();
            variable.setName(v.getName());
            variable.setValue(v.getValue());

            FormField formField = formFieldMap.get(v.getName());
            if (formField != null) {
                // 设置标签
                variable.setLabel(formField.getLabel());

                // 设置字段类型
                variable.setType(formField.getType().getName());

                // 转换属性
                if (ObjectUtil.isNotEmpty(formField.getProperties())) {
                    Map<String, String> properties = formField.getProperties();
                    variable.setProperties(properties);
                }

            }

            return variable;
        }).collect(Collectors.toList());
    }



    @Override
    public List<BizProcessQueryResult> processQuery(BizProcessQueryParam param) {
        return param.getVariable().stream().map(v->{
            BizProcessQueryResult queryResult = new BizProcessQueryResult();
            ProcessInstanceQuery processInstanceQuery =runtimeService.createProcessInstanceQuery();
            if(ObjectUtil.isNotEmpty(param.getProcessCategory())){
                processInstanceQuery.processDefinitionKey(param.getProcessCategory());
            }
            List<String> list = processInstanceQuery.variableValueEquals(param.getVariableName(),v)
                    .list().stream()
                    .map(Execution::getProcessInstanceId).collect(Collectors.toList());
            Dict dict = new Dict();
            if(ObjectUtil.isNotEmpty(param.getFindValue())&&ObjectUtil.isNotEmpty(list)){

              List<VariableInstance> variableInstanceList =
                      runtimeService.createVariableInstanceQuery().processInstanceIdIn(list.toArray(new String[0])).variableNameIn(param.getFindValue().toArray(new String[0])).list();
              variableInstanceList.forEach(variableInstance->{
                  if(!dict.containsKey(variableInstance.getProcessInstanceId())){
                        dict.set(variableInstance.getProcessInstanceId(),Dict.create());
                  }
                  ((Dict) dict.get(variableInstance.getProcessInstanceId())).set(variableInstance.getName(),variableInstance.getValue());
              });
            }


            queryResult.setVariableMap(dict);
            queryResult.setVariable(v);
            queryResult.setProcessIdList(list);

             return  queryResult;
        }).collect(Collectors.toList());
    }

    @Override
    public List<UserProcess> queryProcessList(BizBaseProcessQueryParam param) {
        HistoricProcessInstanceQuery query =    historyService.createHistoricProcessInstanceQuery();
        query.processDefinitionKeyIn(param.getProcessKeyList().toArray(new String[0]));
        param.getAttribute().keySet().stream().forEach(v->{
            query.variableValueEquals(v,param.getAttribute().get(v));
        });
       List<HistoricProcessInstance> processInstances = query.list();
    return         processInstances.stream().map(v->{
            UserProcess userProcess =   new UserProcess();
            List<HistoricVariableInstance> historicVariableInstances =    historyService.createHistoricVariableInstanceQuery().
                    processInstanceId(v.getId())
                    .variableNameIn("title","status","remark","amount")
                    .list();
            // 将查询结果收集到 Map 中
            Map<String, Object> params = historicVariableInstances.stream().
                    filter(instance -> instance.getName() != null && instance.getValue() != null).collect(Collectors.toMap(HistoricVariableInstance::getName, HistoricVariableInstance::getValue,(existing, replacement) -> {
                // 处理键冲突的逻辑，这里选择保留现有的值
                return existing;
            }));
            userProcess.setCategory(v.getProcessDefinitionKey());
            userProcess.setTitle((String) params.get("title"));
            userProcess.setEndTime(v.getEndTime());
            userProcess.setCreateTime(v.getStartTime());
            userProcess.setStatus((String) params.get("status"));
            userProcess.setRemark((String) params.get("remark"));
            userProcess.setId(v.getId());
            userProcess.setInstanceId(v.getId());
            userProcess.setVariable(params);

            return userProcess;

        }).collect(Collectors.toList());




    }


    private  void  checkTaskUser(List<String> userIdList){

        if(ObjectUtil.isEmpty(userIdList)){
            return;
        }

        //审批用户
        List<BizUser>  bizUserList =  bizUserService.listByIds(userIdList);
        if(ObjectUtil.isEmpty(bizUserList)||bizUserList.size()!=userIdList.size()) {
            throw  new CommonException("数据异常，用户列表数量不符");
        }




    }


    private  void  checkParam(BizBaseProcessParam param){
            if(ObjectUtil.isNotEmpty(param.getApproveUserIdList())){
                checkTaskUser(param.getApproveUserIdList());
            }
            if(ObjectUtil.isNotEmpty(param.getCopyUserIdList())){
                checkTaskUser(param.getCopyUserIdList());
            }


    }


    @Override
    public void cancelProcess(BizProcessCancelParam param) {
       ProcessInstance processInstance =  runtimeService.createProcessInstanceQuery().processInstanceId(param.getId()).singleResult();
       if(ObjectUtil.isEmpty(processInstance)){
           throw  new CommonException("任务不存在或者已结束！");
       }
       ProcessDefinition definitions = repositoryService.getProcessDefinition(processInstance.getProcessDefinitionId());
       cancellationStrategyFactory.getStrategy(definitions.getKey()).cancel(param);


    }



    @Override
    public void startProcess(BizProcessProcureParam param) {

                    checkParam(param);

                    if(ObjectUtil.isEmpty(param.getApprovesGeneralOffice())){

                        param.setApprovesGeneralOffice(ListUtil.empty());
                    }

                    String title = StrUtil.format(BizProcessTitleEnums.Process_procure.getValue(), StpLoginUserUtil.getLoginUser().getName());

                    Dict dict= Dict.parse(param).set("title",title);

                    baseProcessService.start(BizProcessCategoryEnums.Process_procure.getValue(), dict,true);


    }

    @Override
    public void startProcess(BizProcureInWareHouseParam param) {
        checkParam(param);
        String title = StrUtil.format(BizProcessTitleEnums.Process_procure_in_warehouse.getValue(),
                StpLoginUserUtil.getLoginUser().getName());
        Dict dict= Dict.parse(param).set("title",title);
        baseProcessService.start(BizProcessCategoryEnums.Process_procure_in_warehouse.getValue(), dict,true);
    }

    @Override
    public void startProcess(BizProcessReimbursementParam param) {
        checkParam(param);
        String title = StrUtil.format(BizProcessTitleEnums.Process_reimbursement.getValue(),
                StpLoginUserUtil.getLoginUser().getName(),
                SettlementCategoryEnum.getNameByValue(param.getSettlementCategory()));
        Dict dict= Dict.parse(param).set("title",title);


        baseProcessService.start(BizProcessCategoryEnums.Process_reimbursement.getValue(), dict,true);


    }

    @Override
    public void startProcess(BizProcessMakePaymentParam param) {
        checkParam(param);
        String title = StrUtil.format(BizProcessTitleEnums.Process_make_payment.getValue(),
                StpLoginUserUtil.getLoginUser().getName(),
                SettlementCategoryEnum.getNameByValue(param.getSettlementCategory()));
        Dict dict= Dict.parse(param).set("title",title);


        baseProcessService.start(BizProcessCategoryEnums.Process_make_payment.getValue(), dict,true);


    }

    @Override
    public void startProcess(BizPaymentParam param) {
        checkParam(param);
        String title = StrUtil.format(BizProcessTitleEnums.Process_payment.getValue(), StpLoginUserUtil.getLoginUser().getName(), SettlementCategoryEnum.getNameByValue(param.getSettlementCategory()));
        Dict dict= Dict.parse(param).set("title",title);
        baseProcessService.start(BizProcessCategoryEnums.Process_payment.getValue(), dict,true);
    }

    @Override
    public void startProcess(BizLeaveApplicationParam param) {
        checkParam(param);



        String title = StrUtil.format(BizProcessTitleEnums.Process_ask_leave.getValue(), StpLoginUserUtil.getLoginUser().getName(), BizLeaveApplicationEnum.getNameByValue(param.getCategory()));

        //未填写结束时间则允许修改
        if(ObjectUtil.isEmpty(param.getEndTime())){
                param.setIsEdit(true);
        }
        Dict dict= Dict.parse(param).set("title",title);
        baseProcessService.start(BizProcessCategoryEnums.Process_ask_leave.getValue(), dict,true);
    }


    @Override
    public void editProcess(BizLeaveApplicationEditParam param) {
           ProcessInstance processInstance =   runtimeService.createProcessInstanceQuery()
                .variableValueEquals("initiator", StpUtil.getLoginId()).
                processInstanceId(param.getId()).singleResult();
            // 变量名和值
            if(ObjectUtil.isEmpty(processInstance)){
                throw  new CommonException("任务不存在或者已结束！");
            }


            HistoricVariableInstance variableInstance =   historyService.createHistoricVariableInstanceQuery().processInstanceId(param.getId()).variableName("isEdit").singleResult();

           if( ObjectUtil.isEmpty(variableInstance)){
                throw  new CommonException("流程不可修改");
           }

           Boolean isEdit = (Boolean) variableInstance.getValue();

          if(ObjectUtil.isEmpty(isEdit)||!isEdit){
              throw  new CommonException("流程不可修改");
          }










            // 6. 批量设置变量，减少数据库交互
            Map<String, Object> variables = new HashMap<>();
            variables.put("endTime", param.getEndTime());
            variables.put("amount", param.getAmount());
            variables.put("remark", param.getRemark());
            variables.put("isEdit", false);
            runtimeService.setVariables(param.getId(), variables);


    }


}
