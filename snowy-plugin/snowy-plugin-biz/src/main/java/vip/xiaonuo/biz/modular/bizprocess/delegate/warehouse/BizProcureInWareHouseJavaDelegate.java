package vip.xiaonuo.biz.modular.bizprocess.delegate.warehouse;

import cn.hutool.core.bean.BeanUtil;
import jakarta.annotation.Resource;
import org.camunda.bpm.engine.RepositoryService;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.camunda.bpm.engine.repository.ProcessDefinition;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.modular.bizpurchaseorder.param.BizPurchaseOrderInWareHouseParam;
import vip.xiaonuo.biz.modular.bizpurchaseorder.service.BizPurchaseOrderService;
import vip.xiaonuo.biz.modular.warehouses.service.DeliveryRecordService;
import vip.xiaonuo.biz.modular.warehouses.service.WarehousesService;

@Component
public class BizProcureInWareHouseJavaDelegate  implements JavaDelegate {



    @Resource
    BizPurchaseOrderService  bizPurchaseOrderService;

    @Resource
    RepositoryService repositoryService;


    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {
        BizPurchaseOrderInWareHouseParam param =        BeanUtil.copyProperties( delegateExecution.getVariables(), BizPurchaseOrderInWareHouseParam.class);
        param.setProcessId(delegateExecution.getProcessInstanceId());
        String Operator =  (String) delegateExecution.getVariable("initiator");
        param.setOperator(Operator);
        param.setProcessId(delegateExecution.getProcessInstanceId());
        ProcessDefinition processDefinition = repositoryService.getProcessDefinition(delegateExecution.getProcessDefinitionId());
        param.setProcessCategory( processDefinition.getKey());



        bizPurchaseOrderService.inWareHouse(param);


    }
}
