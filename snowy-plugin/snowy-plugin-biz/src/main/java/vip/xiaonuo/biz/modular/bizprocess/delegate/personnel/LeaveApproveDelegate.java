package vip.xiaonuo.biz.modular.bizprocess.delegate.personnel;

import cn.hutool.core.bean.BeanUtil;
import jakarta.annotation.Resource;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.modular.bizleaveapplication.param.BizLeaveApplicationAddParam;
import vip.xiaonuo.biz.modular.bizleaveapplication.service.BizLeaveApplicationService;
import vip.xiaonuo.common.exception.CommonException;

import java.io.OutputStream;

@Component
public class LeaveApproveDelegate implements JavaDelegate {

    @Resource
    BizLeaveApplicationService bizLeaveApplicationService;


    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {



        String initiator =   (String) delegateExecution.getProcessInstance().getVariable("initiator");
        BizLeaveApplicationAddParam param = BeanUtil.copyProperties(delegateExecution.getVariables(), BizLeaveApplicationAddParam.class);
        param.setUserId(initiator);
        param.setProcessId(delegateExecution.getProcessInstanceId());
        bizLeaveApplicationService.add(param);

    }
}
