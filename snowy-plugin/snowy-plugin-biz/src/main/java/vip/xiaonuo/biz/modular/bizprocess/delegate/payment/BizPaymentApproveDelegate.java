package vip.xiaonuo.biz.modular.bizprocess.delegate.payment;

import jakarta.annotation.Resource;
import org.camunda.bpm.engine.IdentityService;
import org.camunda.bpm.engine.RepositoryService;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.camunda.bpm.engine.repository.ProcessDefinition;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.modular.bizpaymentrecord.param.BizPaymentRecordAddParam;
import vip.xiaonuo.biz.modular.bizpaymentrecord.service.BizPaymentRecordService;
import vip.xiaonuo.biz.modular.settlementaccount.entity.SettlementAccountStatement;
import vip.xiaonuo.biz.modular.settlementaccount.enums.SettlementCategoryEnum;
import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountCalculateAmountParam;
import vip.xiaonuo.biz.modular.settlementaccount.service.SettlementAccountService;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.common.exception.CommonException;

import java.math.BigDecimal;
import java.util.Date;

@Component
public class BizPaymentApproveDelegate  implements JavaDelegate {


    @Resource
    IdentityService identityService;

    @Resource
    vip.xiaonuo.biz.modular.settlementaccount.service.SettlementAccountService SettlementAccountService;

    @Resource
    BizPaymentRecordService bizPaymentRecordService;

    @Resource
    RepositoryService repositoryService;

    @Resource
    BizUserService bizUserService;

    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {
        BigDecimal amount = BigDecimal.ZERO;
        if (delegateExecution.getVariable("amount") instanceof BigDecimal) {
            amount =  (BigDecimal)delegateExecution.getVariable("amount");
        } else {
            amount =  new BigDecimal((String) delegateExecution.getVariable("amount"));
        }
        if(amount.compareTo(BigDecimal.ZERO)<=0){
            throw  new CommonException("金额不能小于等于0！");
        }
        String initiator =   (String) delegateExecution.getProcessInstance().getVariable("initiator");
        String remark =   (String) delegateExecution.getProcessInstance().getVariable("remark");
        String payer =   (String) delegateExecution.getProcessInstance().getVariable("payer");
        String accountId = (String) delegateExecution.getVariable("accountId");
        String objectId = (String) delegateExecution.getVariable("objectId");
        Date payerTime =   (Date) delegateExecution.getVariable("payerTime");
        String settlementCategory =  (String) delegateExecution.getVariable("settlementCategory");
        ProcessDefinition processDefinition = repositoryService.getProcessDefinition(delegateExecution.getProcessDefinitionId());
        SettlementAccountCalculateAmountParam param =    new SettlementAccountCalculateAmountParam();
        SettlementCategoryEnum.validate(settlementCategory);
        param.setAmount(amount);
        param.setAccountId(accountId);
        param.setCreateUser(initiator);
        param.setPayerTime(payerTime);
        param.setProcessId(delegateExecution.getProcessInstanceId());
        param.setProcessCategory(processDefinition.getKey());
        param.setSettlementCategory(settlementCategory);
        SettlementAccountStatement payment = SettlementAccountService.addAmount(param);
        BizPaymentRecordAddParam paymentRecordAddParam = new BizPaymentRecordAddParam();
        paymentRecordAddParam.setAmount(amount);
        paymentRecordAddParam.setSerialId(payment.getId());
        paymentRecordAddParam.setProcessId(delegateExecution.getProcessInstanceId());
        paymentRecordAddParam.setRemark(remark);
        paymentRecordAddParam.setPayer(payer);
        paymentRecordAddParam.setPayerTime(payerTime);
        paymentRecordAddParam.setTargetId(accountId);
        paymentRecordAddParam.setSettlementCategory(settlementCategory);
        paymentRecordAddParam.setObjectId(objectId);
        paymentRecordAddParam.setOrg(bizUserService.queryEntity(initiator).getOrgId());
        paymentRecordAddParam.setUser(initiator);
        bizPaymentRecordService.add(paymentRecordAddParam);
    }
}
