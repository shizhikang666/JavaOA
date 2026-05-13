package vip.xiaonuo.biz.modular.bizprocess.delegate.base;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import jakarta.annotation.Resource;
import org.camunda.bpm.engine.IdentityService;
import org.camunda.bpm.engine.RepositoryService;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.camunda.bpm.engine.repository.ProcessDefinition;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.modular.bizfilerelation.entity.BizFileRelation;
import vip.xiaonuo.biz.modular.bizfilerelation.param.BizFileRelationAddParam;
import vip.xiaonuo.biz.modular.bizfilerelation.service.BizFileRelationService;
import vip.xiaonuo.biz.modular.ccrecords.param.BizCcRecordsAddParam;
import vip.xiaonuo.biz.modular.ccrecords.service.BizCcRecordsService;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.biz.modular.user.service.BizUserService;

import java.util.List;
import java.util.stream.Collectors;


@Component
public class CopyUserDelegate implements JavaDelegate {

    @Resource
    BizCcRecordsService bizCcRecordsService;
    @Resource
    BizUserService bizUserService;
    @Resource
    RepositoryService repositoryService;

    @Resource
    IdentityService identityService;

    @Resource
    BizFileRelationService bizFileRelationService;


    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {

        String initiator =identityService.getCurrentAuthentication().getUserId();
        //在抄送委托这重新赋值一下租户编号
        BizUser user = bizUserService.queryEntity(initiator);
        List<String> copyUserIds = (List<String>) delegateExecution.getVariable("copyUserIdList");
        if(ObjectUtil.isEmpty(copyUserIds)){
            return;
        }
        //抄送用户编号
        String title = (String) delegateExecution.getVariable("title");
        ProcessDefinition processDefinition = repositoryService.getProcessDefinition(delegateExecution.getProcessDefinitionId());
        String category =   processDefinition.getKey();
        String tenantId = user.getTenantId();
        List<BizCcRecordsAddParam> ccRecordsAddParams = copyUserIds.stream().map(v -> createBizCcRecordsAddParam(v, tenantId, title, user, category,delegateExecution,null)).collect(Collectors.toList());
        //处理流程文件记录关系
        List<String> targetIds = (List<String>) delegateExecution.getVariable("fileIdList");
        if(ObjectUtil.isNotEmpty(targetIds)){
           List<BizFileRelationAddParam>  list =targetIds.stream().map(v->{

                BizFileRelationAddParam re =    new BizFileRelationAddParam();
                re.setCategory(category);
                re.setObjectId(delegateExecution.getProcessInstanceId());
                re.setTargetId(v);
                return  re;
            }).collect(Collectors.toList());
           bizFileRelationService.addBath(list);
        }




        bizCcRecordsService.batchCcRecords(ccRecordsAddParams);
    }


    private BizCcRecordsAddParam createBizCcRecordsAddParam(
            String v, String TenantId, String title, BizUser user,String category,
            DelegateExecution delegateExecution,
            String extJson) {
        BizCcRecordsAddParam param = new BizCcRecordsAddParam();
        param.setUser(v);
        param.setCreateUser(v);
        param.setTenantId(TenantId);
        param.setCategory(category);
        param.setProcessId(delegateExecution.getProcessDefinitionId());
        param.setInstanceId(delegateExecution.getProcessInstanceId());
        param.setPromoterId(user.getId());
        param.setTitle(title);
        param.setExtJson(extJson);

        return param;
    }


}
