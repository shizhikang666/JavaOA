package vip.xiaonuo.biz.core.handler.imp;


import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.core.handler.BizDataEventHandler;
import vip.xiaonuo.biz.modular.saleprojectproductitem.param.BizSaleProjectProductItemUpdateDeliveryParam;
import vip.xiaonuo.biz.modular.saleprojectproductitem.service.BizSaleProjectProductItemService;

import java.util.List;

@Component("BIZ_SALE_PROJECT_INVOICE_ITEM")
public class SaleProjectInvoiceItemAddEventHandler implements BizDataEventHandler {
    @Resource
    BizSaleProjectProductItemService bizSaleProjectProductItemService;
    @Override
    public void addHandle(JSONArray jsonArray) {
        List<BizSaleProjectProductItemUpdateDeliveryParam> list =   JSONUtil.toList(jsonArray, BizSaleProjectProductItemUpdateDeliveryParam.class);
        //批量更新发货数据
        bizSaleProjectProductItemService.batchUpdateDelivery(list);

    }



    @Override
    public void removeHandle(List<String> ids) {

    }

    @Override
    public void editHandle(JSONArray jsonArray) {

    }
}
