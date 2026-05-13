package vip.xiaonuo.biz.modular.saleproject.provider;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.plugins.IgnoreStrategy;
import com.baomidou.mybatisplus.core.plugins.InterceptorIgnoreHelper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.api.ProjectApi;
import vip.xiaonuo.biz.modular.bizproduct.entity.BizProduct;
import vip.xiaonuo.biz.modular.bizproduct.enums.BizProductCategoryEnum;
import vip.xiaonuo.biz.modular.bizproduct.param.BizProductAddParam;
import vip.xiaonuo.biz.modular.bizproduct.param.BizProductIdParam;
import vip.xiaonuo.biz.modular.bizproduct.param.KitProductParam;
import vip.xiaonuo.biz.modular.bizproduct.result.BizProductChildren;
import vip.xiaonuo.biz.modular.bizproduct.service.BizProductService;
import vip.xiaonuo.biz.modular.relation.entity.ProductRelation;
import vip.xiaonuo.biz.modular.relation.enums.ProductRelationCategoryEnum;
import vip.xiaonuo.biz.modular.relation.service.ProductRelationService;
import vip.xiaonuo.biz.modular.saleproject.entity.BizSaleProject;
import vip.xiaonuo.biz.modular.saleprojectproductitem.entity.BizSaleProjectProductItem;
import vip.xiaonuo.biz.modular.saleprojectproductitem.service.BizSaleProjectProductItemService;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.entity.SaleProjectProductItemRelation;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.param.SaleProjectProductItemRelationAddParam;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.service.SaleProjectProductItemRelationService;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.dev.api.DevLogApi;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProjectApiProvider  implements ProjectApi {
    @Resource
    BizSaleProjectProductItemService  bizSaleProjectProductItemService;

    @Resource
    SaleProjectProductItemRelationService relationService;


    @Resource
    ProductRelationService productRelationService;





    @Resource
    BizProductService  bizProductService;

    @Resource
    DevLogApi logApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void fixProjectProductItemRela() {
        try{
            //忽略多租户
            InterceptorIgnoreHelper.handle(IgnoreStrategy.builder().tenantLine(true).build());
            List<BizSaleProjectProductItem> items =      bizSaleProjectProductItemService.list();
            items.stream().filter(v->{
                if(!bizProductService.getById(v.getProductId()).getCategory()
                        .equals(BizProductCategoryEnum.KIT_PRODUCT.getValue())){
                    return  true;
                }
                if(ObjectUtil.isNotEmpty(relationService.queryListWhitObjectId(List.of(v.getId())))){
                    return  true;
                }
                BizProductIdParam param = new BizProductIdParam();
                param.setId(v.getProductId());
                List<BizProductChildren> products =  bizProductService.getChildren(List.of(param));
                List<SaleProjectProductItemRelationAddParam> params =  products.stream().map(product->{
                    SaleProjectProductItemRelationAddParam addParam  =   new SaleProjectProductItemRelationAddParam();
                    addParam.setNumber(new BigDecimal(product.getNumber()));
                    addParam.setTargetId(product.getProduct().getId());
                    addParam.setObjectId(v.getId());
                    addParam.setTenantId(v.getTenantId());
                    return  addParam;
                }).collect(Collectors.toList());

               if(ObjectUtil.isEmpty(params)){
                   throw  new CommonException();
//                    fixProductItem(param.getId());
//                    products =  bizProductService.getChildren(List.of(param));
//                    params =  products.stream().map(product->{
//                        SaleProjectProductItemRelationAddParam addParam  =   new SaleProjectProductItemRelationAddParam();
//                        addParam.setNumber(new BigDecimal(product.getNumber()));
//                        addParam.setTargetId(product.getProduct().getId());
//                        addParam.setObjectId(v.getId());
//                        addParam.setTenantId(v.getTenantId());
//                        return  addParam;
//                    }).collect(Collectors.toList());
//
//
              }

                relationService.addBthRelation(params);
                return true;

            }).collect(Collectors.toSet());
        } finally {
            // 关闭忽略策略
            InterceptorIgnoreHelper.clearIgnoreStrategy();
        }

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void fixProductItem() {

        try {
            InterceptorIgnoreHelper.handle(IgnoreStrategy.builder().tenantLine(true).build());



            QueryWrapper<BizProduct> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().eq(BizProduct::getCategory, BizProductCategoryEnum.KIT_PRODUCT.getValue());
            bizProductService.list(queryWrapper).stream().filter(productEntity->{
                BizProductIdParam param =  new BizProductIdParam();
                param.setId(productEntity.getId());
                List<BizProductChildren> products =  bizProductService.getChildren(List.of(param));
                if(ObjectUtil.isEmpty(products)){
                    String productId = productEntity.getId();
                    String name =   bizProductService.queryEntity(productId).getProductName();

                    JSONObject jsonObject = logApi.queryOplogByParam(name).get(0);
                    jsonObject =      JSONUtil.parseObj(jsonObject.get("paramJson"));
                    JSONArray array =  JSONUtil.parseObj(jsonObject.get("bizProductAddParam")).getJSONArray("productList");
                    List<KitProductParam> list =     array.stream().map(v->{
                        JSONObject json = (JSONObject)v;;
                       KitProductParam product = new KitProductParam();
                        product.setId((String) json.get("id"));
                        product.setNumber((Integer) json.get("number"));
                        return  product;

                    }).collect(Collectors.toList());









                    productRelationService.saveRelationBatchWithClear(productId, list.stream().map(KitProductParam::getId).collect(Collectors.toList()),
                            ProductRelationCategoryEnum.KIT_PRODUCT_DATA.getValue(),
                            list.stream().map(v-> JSONUtil.toJsonStr(JSONUtil.createObj()
                                    .set("number",v.getNumber()).set("product",
                                            bizProductService.queryEntity(v.getId())))).collect(Collectors.toList())
                    );

                }



                return  true;

            }).collect(Collectors.toSet());

















        }finally {
            InterceptorIgnoreHelper.clearIgnoreStrategy();
        }








    }
}
