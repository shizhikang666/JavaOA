package vip.xiaonuo.biz.modular.bizprocess.delegate.reimbursement;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import jakarta.annotation.Resource;
import org.camunda.bpm.engine.RepositoryService;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.camunda.bpm.engine.repository.ProcessDefinition;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.entity.BizExpenditureRecord;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.param.BizExpenditureRecordAddParam;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.service.BizExpenditureRecordService;
import vip.xiaonuo.biz.modular.org.service.BizOrgService;
import vip.xiaonuo.biz.modular.settlementaccount.enums.SettlementCategoryEnum;
import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountCalculateAmountParam;
import vip.xiaonuo.biz.modular.settlementaccount.service.SettlementAccountService;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.dev.api.DevMessageApi;
import vip.xiaonuo.dev.api.DevSmsApi;
import vip.xiaonuo.dev.api.DevSseApi;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class BizReimbursementApproveDelegate implements JavaDelegate {



    @Resource
    DevMessageApi devMessageApi;
    @Resource
    SettlementAccountService settlementAccountService;

    @Resource
    BizExpenditureRecordService bizExpenditureRecordService;

    @Resource
    RepositoryService repositoryService;

    @Resource
    BizUserService bizUserService;

    @Resource
    BizOrgService bizOrgService;

    @Resource
    DevSseApi devSseApi;


    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {
        Map<String, Object> variables = delegateExecution.getVariables();
        SettlementAccountCalculateAmountParam param = BeanUtil.copyProperties(variables,SettlementAccountCalculateAmountParam.class);
        ProcessDefinition processDefinition = repositoryService.getProcessDefinition(delegateExecution.getProcessDefinitionId());
        String initiator =   (String) delegateExecution.getProcessInstance().getVariable("initiator");
        param.setCreateUser(initiator);
        param.setProcessId(delegateExecution.getProcessInstanceId());
        param.setProcessCategory(processDefinition.getKey());
        //扣减金额，创建对应流水单
        String seralerId = settlementAccountService.subtractAmount(param).getId();
        //创建对应支出单
        BizExpenditureRecordAddParam  expenditureRecordAddParam = BeanUtil.copyProperties(variables,BizExpenditureRecordAddParam.class);
        expenditureRecordAddParam.setSerialId(seralerId);
        expenditureRecordAddParam.setUser(initiator);
        expenditureRecordAddParam.setOrg(bizUserService.queryEntity(initiator).getOrgId());
        expenditureRecordAddParam.setProcessId(delegateExecution.getProcessInstanceId());
        expenditureRecordAddParam.setTargetId((String) delegateExecution.getVariable("accountId"));
        bizExpenditureRecordService.add(expenditureRecordAddParam);
        //蕾姐要求所有他审核的支出头从这里给他发送信息
        String id = "2007615308333191169";
         List<String> username = (List<String>) delegateExecution.getProcessInstance().getVariable("approveUserIdList");
        if (username.contains(id)) {
            List<String> paramAdd = new ArrayList<>();
            paramAdd.add(id);
            devMessageApi.sendMessageWithContent(paramAdd,"财务已通过", StrUtil.format("支出账号{}，支出金额：{}，支出分类{}",
                    expenditureRecordAddParam.getBankName(),expenditureRecordAddParam.getAmount(),    SettlementCategoryEnum.getNameByValue(param.getSettlementCategory())));
            devSseApi.sendFlushProcessNoticeToClientByLoginId(id);

        }



    }
}
