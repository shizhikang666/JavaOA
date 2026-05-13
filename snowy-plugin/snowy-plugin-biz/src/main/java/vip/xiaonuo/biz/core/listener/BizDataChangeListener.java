package vip.xiaonuo.biz.core.listener;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.core.enums.BizDataTypeEnum;
import vip.xiaonuo.biz.core.handler.BizDataEventHandler;
import vip.xiaonuo.biz.modular.bizpurchaseorder.entity.BizPurchaseOrderItem;
import vip.xiaonuo.biz.modular.bizpurchaseorder.param.BizPurchaseOrderItemQuery;
import vip.xiaonuo.biz.modular.bizpurchaseorder.service.BizPurchaseOrderItemService;
import vip.xiaonuo.biz.modular.saleproject.entity.BizSaleProject;
import vip.xiaonuo.biz.modular.saleproject.param.BizSaleProjectQueryParam;
import vip.xiaonuo.biz.modular.saleproject.service.BizSaleProjectService;
import vip.xiaonuo.biz.modular.saleprojectproductitem.entity.BizSaleProjectProductItem;
import vip.xiaonuo.biz.modular.saleprojectproductitem.param.BizSaleProjectProductItemQueryParam;
import vip.xiaonuo.biz.modular.saleprojectproductitem.service.BizSaleProjectProductItemService;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.entity.SaleProjectProductItemRelation;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.param.SaleProjectProductItemRelationQueryParam;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.service.SaleProjectProductItemRelationService;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.listener.CommonDataChangeListener;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class BizDataChangeListener implements CommonDataChangeListener {

   @Resource
   BizSaleProjectService bizSaleProjectService;

   @Resource
   BizSaleProjectProductItemService bizSaleProjectProductItemService;

   @Resource
   SaleProjectProductItemRelationService saleProjectProductItemRelationService;

   @Resource
    BizPurchaseOrderItemService bizPurchaseOrderItemService;

   @Resource
   Map<String, BizDataEventHandler> bizDataEventHandlerMap;






    @Override
    public void doAddWithDataIdList(String dataType, List<String> dataIdList) {



    }

    @Override
    public void doAddWithDataList(String dataType, JSONArray jsonArray) {
       BizDataEventHandler handler = bizDataEventHandlerMap.get(dataType);
        if(ObjectUtil.isNotEmpty(handler)){
                handler.addHandle(jsonArray);
        }
    }

    @Override
    public void doUpdateWithDataIdList(String dataType, List<String> dataIdList) {

    }

    @Override
    public void doUpdateWithDataList(String dataType, JSONArray jsonArray) {

        BizDataEventHandler handler = bizDataEventHandlerMap.get(dataType);
        if(ObjectUtil.isNotEmpty(handler)){
            handler.editHandle(jsonArray);
        }


        if(BizDataTypeEnum.BIZ_SALE_PROJECT_PRODUCT_ITEM.getValue().equals(dataType)){
            List<BizSaleProjectProductItem> list =   JSONUtil.toList(jsonArray, BizSaleProjectProductItem.class);
            list.stream().map(BizSaleProjectProductItem::getProjectId).collect(Collectors.toSet()).forEach(v->{
                    bizSaleProjectService.projectStatusCorrector(v);
            });
        }


    }

    @Override
    public void doDeleteWithDataIdList(String dataType, List<String> dataIdList) {
        BizDataEventHandler handler = bizDataEventHandlerMap.get(dataType);
        if(ObjectUtil.isNotEmpty(handler)){
            handler.removeHandle(dataIdList);
        }



        //如果删除的是产品
        if(BizDataTypeEnum.BIZ_PRODUCT.getValue().equals(dataType)){
            BizPurchaseOrderItem bizPurchaseOrderItem = bizPurchaseOrderItemService.queryEntity(new BizPurchaseOrderItemQuery().setProductIds(dataIdList));

            if(ObjectUtil.isNotEmpty(bizPurchaseOrderItem)){
               throw  new CommonException("产品已有采购单无法删除！！！");
            }

            BizSaleProjectProductItem  saleProjectProductItem = bizSaleProjectProductItemService.queryEntity(new BizSaleProjectProductItemQueryParam().setProductIds(dataIdList));

            if(ObjectUtil.isNotEmpty(saleProjectProductItem)){
                throw  new CommonException("产品已有项目关联无法删除！！！");
            }

            SaleProjectProductItemRelation relation = saleProjectProductItemRelationService.queryEntity(new SaleProjectProductItemRelationQueryParam().setTargetIds(dataIdList));
            if(ObjectUtil.isNotEmpty(relation)){
                throw  new CommonException("产品已有项目关联无法删除！！！");
            }

        }


        //如果删除的是客户
        if(BizDataTypeEnum.CUSTOMER.getValue().equals(dataType)){
           List<BizSaleProject> bizSaleProjects = bizSaleProjectService.queryList(new BizSaleProjectQueryParam().setCustomerList(dataIdList));
           if(ObjectUtil.isNotEmpty(bizSaleProjects)){
               throw  new CommonException("已有关联项目无法删除！");
           }


        }




    }
}
