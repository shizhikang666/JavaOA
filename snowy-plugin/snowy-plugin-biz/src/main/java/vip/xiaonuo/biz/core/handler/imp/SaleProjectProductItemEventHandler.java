package vip.xiaonuo.biz.core.handler.imp;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.core.handler.BizDataEventHandler;
import vip.xiaonuo.biz.modular.saleprojectproductitem.entity.BizSaleProjectProductItem;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.param.SaleProjectProductItemRelationAddParam;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.service.SaleProjectProductItemRelationService;

import java.util.ArrayList;
import java.util.List;

@Component("BIZ_SALE_PROJECT_PRODUCT_ITEM")
public class SaleProjectProductItemEventHandler implements BizDataEventHandler {
    @Resource
    SaleProjectProductItemRelationService saleProjectProductItemRelationService;



    @Override
    public void addHandle(JSONArray jsonArray) {
        List<BizSaleProjectProductItem> list =   JSONUtil.toList(jsonArray, BizSaleProjectProductItem.class);
        List<SaleProjectProductItemRelationAddParam> addParams = new ArrayList<>();
        list.stream().forEach(v->{
            if(ObjectUtil.isNotEmpty(v.getChildren())){
                v.getChildren().forEach(children->{
                    SaleProjectProductItemRelationAddParam addParam =    BeanUtil.copyProperties(children, SaleProjectProductItemRelationAddParam.class);
                    addParam.setObjectId(v.getId());
                    addParams.add(addParam);
                });
            }
        });

        saleProjectProductItemRelationService.addBthRelation(addParams);

    }


    @Override
    public void removeHandle(List<String> dataIdList) {
        saleProjectProductItemRelationService.unBindRelationWithObjectId(dataIdList);
    }

    @Override
    public void editHandle(JSONArray jsonArray) {

    }
}
