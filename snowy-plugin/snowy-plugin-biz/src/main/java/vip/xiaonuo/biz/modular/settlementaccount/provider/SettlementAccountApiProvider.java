package vip.xiaonuo.biz.modular.settlementaccount.provider;

import cn.hutool.core.util.ObjectUtil;
import jakarta.annotation.Resource;
import org.camunda.bpm.engine.HistoryService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.api.SettlementAccountApi;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.entity.BizExpenditureRecord;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.service.BizExpenditureRecordService;
import vip.xiaonuo.biz.modular.bizpaymentrecord.entity.BizPaymentRecord;
import vip.xiaonuo.biz.modular.bizpaymentrecord.service.BizPaymentRecordService;
import vip.xiaonuo.biz.modular.bizprocess.enums.BizProcessCategoryEnums;
import vip.xiaonuo.biz.modular.settlementaccount.entity.SettlementAccount;
import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountIdParam;
import vip.xiaonuo.biz.modular.settlementaccount.service.SettlementAccountService;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.biz.modular.user.service.BizUserService;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class SettlementAccountApiProvider implements SettlementAccountApi {
   @Resource
    SettlementAccountService settlementAccountService;

   @Resource
   BizUserService bizUserService;

   @Resource
    HistoryService historyService;

   @Resource
    BizPaymentRecordService bizPaymentRecordService;

   @Resource
    BizExpenditureRecordService bizExpenditureRecordService;


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void fixSettlementAccountOrg() {
      List<SettlementAccount> settlementAccountList =   settlementAccountService.list();
        settlementAccountList.forEach(settlementAccount -> {
          String org =  bizUserService.queryEntity(  settlementAccount.getCreateUser()).getOrgId();
          settlementAccount.setOrg(org);
        });
        settlementAccountService.updateBatchById(settlementAccountList);

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void  settlementAccountArchiveAmount() {
        List<SettlementAccount> settlementAccountList =   settlementAccountService.list();
        settlementAccountList.forEach(v->{
            SettlementAccountIdParam param = new SettlementAccountIdParam();
            param.setId(v.getId());
            settlementAccountService.archive(param);
        });
        settlementAccountService.updateBatchById(settlementAccountList);

    }

    @Override
    @Transactional
    public void fixSettlementPaymentExpendituresOrgAndUser() {
      Map<String,String> orgMap = settlementAccountService.list().stream().collect(Collectors.toMap(SettlementAccount::getId,SettlementAccount::getOrg));
      Map<String,String> userMap = bizUserService.list().stream().filter(v-> ObjectUtil.isNotEmpty(v.getOrgId())).collect(Collectors.toMap(BizUser::getId,BizUser::getOrgId));
      List<BizPaymentRecord> paymentRecord =  bizPaymentRecordService.list().stream().map(v->{
                String   id="";
                if(v.getProcessId().equals(BizProcessCategoryEnums.Process_sys.getValue())){
                    id =orgMap.get(v.getTargetId());
                    v.setUser(v.getCreateUser());
                }else {
                    String userId =  (String)historyService.createHistoricVariableInstanceQuery().processInstanceId(v.getProcessId()).variableName("initiator").singleResult().getValue();
                   id = userMap.get(userId);
                   v.setUser(userId);
                }
                v.setOrg(id);
                return  v;
        }).collect(Collectors.toList());
      List<BizExpenditureRecord> bizExpenditureRecords = bizExpenditureRecordService.list().stream().map(v->{
            String   id="";
            if(v.getProcessId().equals(BizProcessCategoryEnums.Process_sys.getValue())){
                id =orgMap.get(v.getTargetId());
                v.setUser(v.getCreateUser());
            }else {
                String userId =  (String)historyService.createHistoricVariableInstanceQuery().processInstanceId(v.getProcessId()).variableName("initiator").singleResult().getValue();
                id = userMap.get(userId);
                v.setUser(userId);
            }
            v.setOrg(id);
            return  v;
        }).collect(Collectors.toList());
       bizPaymentRecordService.updateBatchById(paymentRecord);
       bizExpenditureRecordService.updateBatchById(bizExpenditureRecords);
    }
}
