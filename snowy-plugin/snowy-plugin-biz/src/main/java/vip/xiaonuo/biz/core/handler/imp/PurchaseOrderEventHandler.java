package vip.xiaonuo.biz.core.handler.imp;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.core.handler.BizDataEventHandler;
import vip.xiaonuo.biz.modular.bizpurchaseorder.entity.BizPurchaseOrder;
import vip.xiaonuo.biz.modular.supplier.param.SupplierAddParam;
import vip.xiaonuo.biz.modular.supplier.service.SupplierService;

import java.util.List;

@Component("BIZ_PURCHASE_ORDER")
public class PurchaseOrderEventHandler implements BizDataEventHandler {
    @Resource
    SupplierService supplierService;

    @Override
    public void addHandle(JSONArray jsonArray) {
        List<BizPurchaseOrder> list =   JSONUtil.toList(jsonArray, BizPurchaseOrder.class);
        list.forEach(v->{
            JSONObject extJson = JSONUtil.parseObj(v.getExtJson());
            SupplierAddParam param  =   BeanUtil.copyProperties( JSONUtil.parseObj( extJson.get("supplier")),SupplierAddParam.class);
            supplierService.addNotRepeated(param);
        });
    }



    @Override
    public void removeHandle(List<String> ids) {

    }

    @Override
    public void editHandle(JSONArray jsonArray) {

    }
}
