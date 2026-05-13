package vip.xiaonuo.biz.modular.bizprocess.delegate.project;

import cn.hutool.core.bean.BeanUtil;
import jakarta.annotation.Resource;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.modular.returnorder.param.ReturnOrderAddParam;
import vip.xiaonuo.biz.modular.returnorder.service.ReturnOrderService;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.common.exception.CommonException;

@Component
public class BizSaleProjectReturnProductApproveDelegate implements JavaDelegate {


    @Resource
    private ReturnOrderService returnOrderService;

    @Resource
    private BizUserService userService;

    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {
        String Operator =  (String) delegateExecution.getVariable("initiator");
        ReturnOrderAddParam returnOrderAddParam =    BeanUtil.copyProperties(  delegateExecution.getVariables(),ReturnOrderAddParam.class);
        returnOrderAddParam.setUser(Operator);
        returnOrderAddParam.setOrg(   userService.queryEntity(Operator).getOrgId());
        returnOrderAddParam.setProcessId(delegateExecution.getProcessInstanceId());
        returnOrderService.add(returnOrderAddParam);
    }
}
