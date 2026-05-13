package vip.xiaonuo.biz.modular.bizprocess.delegate.project;


import cn.hutool.core.bean.BeanUtil;
import jakarta.annotation.Resource;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.modular.saleprojectreissueorder.entity.BizSaleProjectReissueOrder;
import vip.xiaonuo.biz.modular.saleprojectreissueorder.param.BizSaleProjectReissueOrderAddParam;
import vip.xiaonuo.biz.modular.saleprojectreissueorder.service.BizSaleProjectReissueOrderService;
import vip.xiaonuo.common.exception.CommonException;

@Component
public class BizSaleProjectReissueProductApproveDelegate  implements JavaDelegate {

    @Resource
    BizSaleProjectReissueOrderService service;

    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {

        String Operator =  (String) delegateExecution.getVariable("initiator");
        BizSaleProjectReissueOrderAddParam param =   BeanUtil.copyProperties(delegateExecution.getVariables(),BizSaleProjectReissueOrderAddParam.class);
        param.setProcessId(delegateExecution.getProcessInstanceId());
        param.setCreatedUser(Operator);
        service.add(param);

    }
}
