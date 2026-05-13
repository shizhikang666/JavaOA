package vip.xiaonuo.biz.modular.bizprocess.delegate.procure;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.modular.bizpurchaseorder.param.BizPurchaseOrderAddParam;
import vip.xiaonuo.biz.modular.bizpurchaseorder.param.BizPurchaseOrderItemAddParam;
import vip.xiaonuo.biz.modular.bizpurchaseorder.service.impl.BizPurchaseOrderServiceImpl;
import vip.xiaonuo.biz.modular.supplier.entity.Supplier;
import vip.xiaonuo.biz.modular.supplier.param.SupplierAddParam;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.common.exception.CommonException;

import java.util.List;
import java.util.Map;

@Component
public class BizProcureApproveDelegate implements JavaDelegate {
    @Resource
    BizPurchaseOrderServiceImpl bizPurchaseOrderService;


    @Resource
    BizUserService bizUserService;

    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {
        Map param =    delegateExecution.getVariables();

         List<BizPurchaseOrderItemAddParam> productList = BeanUtil.copyToList(JSONUtil.parseArray(  param.get("productList")), BizPurchaseOrderItemAddParam.class);
        param.put("productList",productList);
        BizPurchaseOrderAddParam addParam =  BeanUtil.copyProperties( param,BizPurchaseOrderAddParam.class);
        addParam.setInstanceId(delegateExecution.getProcessInstanceId());
        addParam.setCreateUser((String) delegateExecution.getVariable("initiator"));
        addParam.setSupplier( BeanUtil.copyProperties(  delegateExecution.getVariable("supplier"), Supplier.class));
        bizPurchaseOrderService.add(addParam);
        delegateExecution.setVariable("result", true);


    }
}
