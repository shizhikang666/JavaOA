package vip.xiaonuo.biz.modular.bizprocess.delegate.project;

import cn.hutool.core.date.DateUtil;
import jakarta.annotation.Resource;
import org.camunda.bpm.engine.IdentityService;
import org.camunda.bpm.engine.RepositoryService;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.camunda.bpm.engine.repository.ProcessDefinition;
import org.camunda.bpm.engine.variable.value.DateValue;
import org.camunda.bpm.engine.variable.value.TypedValue;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.modular.bizpaymentrecord.param.BizPaymentRecordAddParam;
import vip.xiaonuo.biz.modular.bizpaymentrecord.service.BizPaymentRecordService;


import vip.xiaonuo.biz.modular.settlementaccount.entity.SettlementAccountStatement;
import vip.xiaonuo.biz.modular.settlementaccount.enums.SettlementAccountEnum;
import vip.xiaonuo.biz.modular.settlementaccount.enums.SettlementCategoryEnum;
import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountCalculateAmountParam;
import vip.xiaonuo.biz.modular.settlementaccount.service.SettlementAccountService;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.common.exception.CommonException;
import java.math.BigDecimal;
import java.util.Date;

@Component
public class BizSaleProjectPlayStateApproveDelegate implements JavaDelegate {


    @Resource
    BizPaymentRecordService bizPaymentRecordService;

    @Resource
    BizUserService bizUserService;


    @Resource
    IdentityService identityService;

    @Resource
    SettlementAccountService SettlementAccountService;
    @Resource
    RepositoryService repositoryService;



    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {
        BigDecimal amount = BigDecimal.ZERO;
        if (delegateExecution.getVariable("amount") instanceof BigDecimal) {
            amount =  (BigDecimal)delegateExecution.getVariable("amount");
        } else {
            amount =  new BigDecimal((String) delegateExecution.getVariable("amount"));
        }
        String initiator =   (String) delegateExecution.getProcessInstance().getVariable("initiator");
        String remark =   (String) delegateExecution.getProcessInstance().getVariable("remark");
        String payer =   (String) delegateExecution.getProcessInstance().getVariable("payer");
        String accountId = (String) delegateExecution.getVariable("accountId");;
        String projectId = (String) delegateExecution.getVariable("projectId");
        ProcessDefinition processDefinition = repositoryService.getProcessDefinition(delegateExecution.getProcessDefinitionId());
        Date payerTime =   (Date) delegateExecution.getVariable("payerTime");
        String settlementCategory =  (String) delegateExecution.getVariable("settlementCategory");
        SettlementAccountCalculateAmountParam param =    new SettlementAccountCalculateAmountParam();
        param.setAmount(amount);
        param.setAccountId(accountId);
        param.setCreateUser(initiator);
        param.setPayerTime(payerTime);
        param.setProcessId(delegateExecution.getProcessInstanceId());
        param.setProcessCategory(processDefinition.getKey());
        param.setSettlementCategory(settlementCategory);
        SettlementAccountStatement payment = SettlementAccountService.addAmount(param);
        BizPaymentRecordAddParam bizSaleProjectPaymentAddParam = new BizPaymentRecordAddParam();
        bizSaleProjectPaymentAddParam.setAmount(amount);
        bizSaleProjectPaymentAddParam.setObjectId(projectId);
        bizSaleProjectPaymentAddParam.setSerialId(payment.getId());
        bizSaleProjectPaymentAddParam.setProcessId(delegateExecution.getProcessInstanceId());
        bizSaleProjectPaymentAddParam.setRemark(remark);
        bizSaleProjectPaymentAddParam.setPayer(payer);
        bizSaleProjectPaymentAddParam.setPayerTime(payerTime);
        bizSaleProjectPaymentAddParam.setTargetId(accountId);
        bizSaleProjectPaymentAddParam.setSettlementCategory(SettlementCategoryEnum.PROJECT_PLAY.getValue());
        bizSaleProjectPaymentAddParam.setUser(initiator);
        bizSaleProjectPaymentAddParam.setOrg(bizUserService.queryEntity(initiator).getOrgId());
        bizPaymentRecordService.add(bizSaleProjectPaymentAddParam);
    }
}
