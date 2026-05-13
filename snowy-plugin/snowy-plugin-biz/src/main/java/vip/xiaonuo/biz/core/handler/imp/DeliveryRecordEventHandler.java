package vip.xiaonuo.biz.core.handler.imp;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.core.handler.BizDataEventHandler;
import vip.xiaonuo.biz.modular.inventory.param.InventoryEditParam;
import vip.xiaonuo.biz.modular.inventory.service.InventoryService;
import vip.xiaonuo.biz.modular.warehouses.entity.DeliveryRecord;
import vip.xiaonuo.biz.modular.warehouses.enums.DeliveryRecordCategoryEnum;

import java.util.List;

@Component("BIZ_WAREHOUSES_DELIVERY_RECORD")
public class DeliveryRecordEventHandler implements BizDataEventHandler {
    @Resource
    private InventoryService inventoryService;

    @Override
    public void addHandle(JSONArray jsonArray) {
        List<DeliveryRecord> deliveryRecord =  JSONUtil.toList(jsonArray, DeliveryRecord.class);
        deliveryRecord.forEach(v->{
            if(DeliveryRecordCategoryEnum.OUT.getValue().equals(v.getCategory())){
                //扣减库存
                inventoryService.outInventory(BeanUtil.copyProperties(v, InventoryEditParam.class));
            }else {
                //加入库存
                inventoryService.inInventory(BeanUtil.copyProperties(v, InventoryEditParam.class));
            }
        });
    }



    @Override
    public void removeHandle(List<String> ids) {

    }

    @Override
    public void editHandle(JSONArray jsonArray) {

    }
}
