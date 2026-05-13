package vip.xiaonuo.biz.modular.bizprocess.delegate.project;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import jakarta.annotation.Resource;
import org.camunda.bpm.engine.RuntimeService;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.modular.bizprocess.enums.BizProcessStatusEnum;
import vip.xiaonuo.biz.modular.saleproject.param.BizProjectApplyParam;
import vip.xiaonuo.biz.modular.saleproject.param.BizSaleProjectIdParam;
import vip.xiaonuo.biz.modular.saleproject.service.BizSaleProjectService;
import vip.xiaonuo.common.exception.CommonException;

@Component
public class BizSaleProjectInitStateApproveDelegate implements JavaDelegate {
    @Resource
    BizSaleProjectService bizSaleProjectService;

    @Resource
    private RuntimeService runtimeService;



    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {
        Boolean approve =(Boolean)delegateExecution.getVariable("approval");
        BizProjectApplyParam param =  BeanUtil.copyProperties(delegateExecution.getVariables(), BizProjectApplyParam.class);
        param.setProcessId(delegateExecution.getProcessInstanceId());


        if(approve){
            bizSaleProjectService.applyProject(param);
        }else {
            BizSaleProjectIdParam p =  new BizSaleProjectIdParam();
            p.setId(param.getBizSaleProjectId());
            bizSaleProjectService.rejectProject(p);
        }
    }
}
