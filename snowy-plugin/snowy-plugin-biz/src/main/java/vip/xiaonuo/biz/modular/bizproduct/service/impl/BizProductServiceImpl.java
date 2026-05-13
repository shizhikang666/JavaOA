/*
 * Copyright [2022] [https://www.xiaonuo.vip]
 *
 * Snowy采用APACHE LICENSE 2.0开源协议，您在使用过程中，需要注意以下几点：
 *
 * 1.请不要删除和修改根目录下的LICENSE文件。
 * 2.请不要删除和修改Snowy源码头部的版权声明。
 * 3.本项目代码可免费商业使用，商业使用请保留源码和相关描述文件的项目出处，作者声明等。
 * 4.分发源码时候，请注明软件出处 https://www.xiaonuo.vip
 * 5.不可二次分发开源参与同类竞品，如有想法可联系团队xiaonuobase@qq.com商议合作。
 * 6.若您的项目无法满足以上几点，需要更多功能代码，获取Snowy商业授权许可，请在官网购买授权，地址为 https://www.xiaonuo.vip
 */
package vip.xiaonuo.biz.modular.bizproduct.service.impl;


import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.core.enums.BizDataTypeEnum;
import vip.xiaonuo.biz.modular.bizproduct.enums.BizProductCategoryEnum;
import vip.xiaonuo.biz.modular.bizproduct.enums.BizProductEnum;
import vip.xiaonuo.biz.modular.bizproduct.enums.BizProductStatusEnum;
import vip.xiaonuo.biz.modular.bizproduct.param.*;
import vip.xiaonuo.biz.modular.bizproduct.result.BizProductChildren;
import vip.xiaonuo.biz.modular.bizproduct.result.BizProductDetailsResult;
import vip.xiaonuo.biz.modular.bizpurchaseorder.param.BizProductQueryParam;
import vip.xiaonuo.biz.modular.customer.entity.Customer;
import vip.xiaonuo.biz.modular.followup.entity.CustomerFollowUp;
import vip.xiaonuo.biz.modular.org.entity.BizOrg;
import vip.xiaonuo.biz.modular.org.service.BizOrgService;
import vip.xiaonuo.biz.modular.relation.entity.ProductRelation;
import vip.xiaonuo.biz.modular.relation.enums.ProductRelationCategoryEnum;
import vip.xiaonuo.biz.modular.relation.service.ProductRelationService;
import vip.xiaonuo.common.cache.CommonCacheTenantOperator;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.listener.CommonDataChangeEventCenter;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.bizproduct.entity.BizProduct;
import vip.xiaonuo.biz.modular.bizproduct.mapper.BizProductMapper;
import vip.xiaonuo.biz.modular.bizproduct.service.BizProductService;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 产品管理Service接口实现类
 *
 * @author 李治磊
 * @date  2024/07/20 20:18
 **/
@Service
public class BizProductServiceImpl extends ServiceImpl<BizProductMapper, BizProduct> implements BizProductService {


    @Resource
    private ProductRelationService productRelationService;

    @Resource
    private CommonCacheTenantOperator commonCacheTenantOperator;

    @Resource
    BizOrgService bizOrgService;

    @Override
    public List<BizProduct> queryList(BizProductQueryParam query) {

        QueryWrapper<BizProduct> queryWrapper = new QueryWrapper<>();
        if(ObjectUtil.isNotEmpty(query.getCategory())){
            queryWrapper.lambda().eq(BizProduct::getCategory,query.getCategory());

        }
        if(ObjectUtil.isNotEmpty(query.getProductName())) {
            queryWrapper.lambda().like(BizProduct::getProductName, query.getProductName());

        }


        return  this.list(queryWrapper);
    }

    @Override
    public List<BizProduct> queryList(BizProductPageParam bizProductPageParam) {
        QueryWrapper<BizProduct> queryWrapper = new QueryWrapper<BizProduct>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizProductPageParam.getProductName())) {
            queryWrapper.lambda().like(BizProduct::getProductName, bizProductPageParam.getProductName());
        }
        if(ObjectUtil.isNotEmpty(bizProductPageParam.getProductCategory())) {
            queryWrapper.lambda().eq(BizProduct::getProductCategory, bizProductPageParam.getProductCategory());
        }
        if(ObjectUtil.isNotEmpty(bizProductPageParam.getCategory())) {
            queryWrapper.lambda().eq(BizProduct::getCategory, bizProductPageParam.getCategory());
        }
        if(ObjectUtil.isNotEmpty(bizProductPageParam.getStartCreateTime()) && ObjectUtil.isNotEmpty(bizProductPageParam.getEndCreateTime())) {
            queryWrapper.lambda().between(BizProduct::getCreateTime, bizProductPageParam.getStartCreateTime(), bizProductPageParam.getEndCreateTime());
        }
        if(ObjectUtil.isNotEmpty(bizProductPageParam.getIgnoreIdList())){
            queryWrapper.lambda().notIn(BizProduct::getId, bizProductPageParam.getIgnoreIdList());
        }
        if(ObjectUtil.isAllNotEmpty(bizProductPageParam.getSortField(), bizProductPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizProductPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizProductPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizProductPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizProduct::getId);
        }

        if(ObjectUtil.isNotEmpty(bizProductPageParam.getReconciliationAmount())){
            queryWrapper.lambda().like(BizProduct::getReconciliationAmount,bizProductPageParam.getReconciliationAmount());
        }
        if(ObjectUtil.isNotEmpty(bizProductPageParam.getReconciliationType())){

            if( BizProductEnum.ENABLE.getValue().equals(bizProductPageParam.getReconciliationType())){
                queryWrapper.lambda().eq(BizProduct::getReconciliationType,BizProductEnum.ENABLE.getValue());
            }else {
                queryWrapper.lambda()
                        .nested(wq -> wq
                                .ne(BizProduct::getReconciliationType, BizProductEnum.ENABLE.getValue()) // reconciliation_type <> ?
                                .or() // OR
                                .isNull(BizProduct::getReconciliationType) // reconciliation_type IS NULL
                        );

            }


        }




        // 校验数据范围
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {

            queryWrapper.lambda().in(BizProduct::getOrg,loginUserDataScope);
        } else {
            //只能看到我负责的客户id，不能看到我创建的

            queryWrapper.lambda().eq(BizProduct::getCreateUser, StpUtil.getLoginIdAsString());
        }



        return this.list(queryWrapper);
    }

    @Override
    @Transactional
    public void editStatus(BizProductEditStatus param) {
      BizProductStatusEnum.validate(param.getStatus());
      BizProduct product=   this.queryEntity(param.getId());
      product.setStatus(param.getStatus());
      this.updateById(product);
    }


    @Override
    public Page<BizProduct> page(BizProductPageParam bizProductPageParam) {
        QueryWrapper<BizProduct> queryWrapper = new QueryWrapper<BizProduct>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizProductPageParam.getProductName())) {
            queryWrapper.lambda().like(BizProduct::getProductName, bizProductPageParam.getProductName());
        }

        if(!(ObjectUtil.isNotEmpty(bizProductPageParam.isShowDisabledProducts())&&bizProductPageParam.isShowDisabledProducts())){
            queryWrapper.lambda().eq(BizProduct::getStatus,BizProductStatusEnum.ENABLE.getValue());
        }
        if(ObjectUtil.isNotEmpty(bizProductPageParam.getProductCategory())) {
            queryWrapper.lambda().eq(BizProduct::getProductCategory, bizProductPageParam.getProductCategory());
        }
        if(ObjectUtil.isNotEmpty(bizProductPageParam.getCategory())) {
            queryWrapper.lambda().eq(BizProduct::getCategory, bizProductPageParam.getCategory());
        }
        if(ObjectUtil.isNotEmpty(bizProductPageParam.getStartCreateTime()) && ObjectUtil.isNotEmpty(bizProductPageParam.getEndCreateTime())) {
            queryWrapper.lambda().between(BizProduct::getCreateTime, bizProductPageParam.getStartCreateTime(), bizProductPageParam.getEndCreateTime());
        }
        if(ObjectUtil.isNotEmpty(bizProductPageParam.getIgnoreIdList())){
                queryWrapper.lambda().notIn(BizProduct::getId, bizProductPageParam.getIgnoreIdList());
        }
        if(ObjectUtil.isAllNotEmpty(bizProductPageParam.getSortField(), bizProductPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizProductPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizProductPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizProductPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizProduct::getId);
        }

        if(ObjectUtil.isNotEmpty(bizProductPageParam.getReconciliationAmount())){
            queryWrapper.lambda().like(BizProduct::getReconciliationAmount,bizProductPageParam.getReconciliationAmount());
        }
        if(ObjectUtil.isNotEmpty(bizProductPageParam.getReconciliationType())){

            if( BizProductEnum.ENABLE.getValue().equals(bizProductPageParam.getReconciliationType())){
                queryWrapper.lambda().eq(BizProduct::getReconciliationType,BizProductEnum.ENABLE.getValue());
            }else {
                queryWrapper.lambda()
                        .nested(wq -> wq
                                .ne(BizProduct::getReconciliationType, BizProductEnum.ENABLE.getValue()) // reconciliation_type <> ?
                                .or() // OR
                                .isNull(BizProduct::getReconciliationType) // reconciliation_type IS NULL
                        );

            }


        }

        if(ObjectUtil.isNotEmpty(bizProductPageParam.getOrgId())){
           List<BizOrg> bizOrgList = bizOrgService.getChildListById(bizOrgService.getAllOrgList(),bizProductPageParam.getOrgId(),true);
            if(ObjectUtil.isNotEmpty(bizOrgList)){
                queryWrapper.lambda().in(BizProduct::getOrg, bizOrgList.stream().map(BizOrg::getId).collect(Collectors.toList()));
            }else {
                return CommonPageRequest.defaultPage();
            }
        }




        // 校验数据范围
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {

            queryWrapper.lambda().in(BizProduct::getOrg,loginUserDataScope);
        } else {
            //只能看到我负责的客户id，不能看到我创建的

            queryWrapper.lambda().eq(BizProduct::getCreateUser, StpUtil.getLoginIdAsString());
        }


        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }


    private void   checkParam(BizProductAddParam bizProductAddParam){
        if(BizProductCategoryEnum.KIT_PRODUCT.getValue().equals(bizProductAddParam.getCategory())){
            if(ObjectUtil.isEmpty(bizProductAddParam.getProductName())){
                throw  new CommonException("添加套件产品必须传入产品编号");
            }
            boolean verifyNumber =   bizProductAddParam.getProductList().stream().allMatch(v->v.getNumber()>=1);

            if(!verifyNumber){
                throw  new CommonException("套件产品包含数量必须大于等于一");
            }
            boolean hasRep =    bizProductAddParam.getProductList().stream().collect(Collectors.groupingBy(KitProductParam::getId)).values().stream().anyMatch(list->list.size()>1);
            if(hasRep){
                throw  new CommonException("含有重复产品");
            }
        }

    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizProductAddParam bizProductAddParam) {
        BizProductCategoryEnum.validate(bizProductAddParam.getCategory());
        checkParam(bizProductAddParam);
        BizProduct bizProduct = BeanUtil.toBean(bizProductAddParam, BizProduct.class);
        this.save(bizProduct);
        if(BizProductCategoryEnum.KIT_PRODUCT.getValue().equals(bizProductAddParam.getCategory())){

            List<BizProduct> products =  this.listByIds(bizProductAddParam.getProductList().stream().map(KitProductParam::getId).toList());
            if(ObjectUtil.isEmpty(products)){
                throw  new CommonException("套件产品包含数量必须大于等于一");
            }
            if(products.size()!=bizProductAddParam.getProductList().size()){
                throw  new CommonException("成套产品编号验证失败！");
            }
            Map<String, BizProduct> map = products.stream().collect(Collectors.toMap(BizProduct::getId, p->p));
            productRelationService.saveRelationBatchWithClear(bizProduct.getId(),bizProductAddParam.getProductList().stream().
                            map(KitProductParam::getId).collect(Collectors.toList()), ProductRelationCategoryEnum.KIT_PRODUCT_DATA.getValue(),
                    bizProductAddParam.getProductList().stream().map(v-> JSONUtil.toJsonStr(JSONUtil.createObj().set("number",v.getNumber()).set("product",map.get(v.getId())))).collect(Collectors.toList())
            );
        }

    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizProductEditParam bizProductEditParam) {
        BizProduct bizProduct = this.queryEntity(bizProductEditParam.getId());
        BeanUtil.copyProperties(bizProductEditParam, bizProduct);
        this.updateById(bizProduct);
        if(ObjectUtil.isNotEmpty(bizProductEditParam.getProductList())
                && BizProductCategoryEnum.KIT_PRODUCT.getValue()
                .equals(bizProduct.getCategory())) {

//            if(compareProductArrays(bizProductEditParam.getProductList(),bizProductEditParam.getId())){
//                return;
//            }

            List<BizProduct> products =  this.listByIds(bizProductEditParam.getProductList().stream().map(KitProductParam::getId).toList());
            if(ObjectUtil.isEmpty(products)){
                throw  new CommonException("套件产品包含数量必须大于等于一");
            }
            if(products.size()!=bizProductEditParam.getProductList().size()){
                throw  new CommonException("成套产品编号验证失败！");
            }
            Map<String, BizProduct> map = products.stream().collect(Collectors.toMap(BizProduct::getId, p->p));
            productRelationService.saveRelationBatchWithClear(bizProduct.getId(),bizProductEditParam.getProductList().stream().
                            map(KitProductParam::getId).collect(Collectors.toList()), ProductRelationCategoryEnum.KIT_PRODUCT_DATA.getValue(),
                    bizProductEditParam.getProductList().stream().map(v-> JSONUtil.toJsonStr(JSONUtil.createObj().set("number",v.getNumber()).set("product",map.get(v.getId())))).collect(Collectors.toList())
            );
        }

    }

    private  boolean compareProductArrays(List<KitProductParam> list,String productId){
         Map<String,Integer> map =    this.detail(new BizProductIdParam().setId(productId)).getProductList().stream()
                    .collect(Collectors.toMap(v-> v.getProduct().getId(), BizProductDetailsResult.KitProduct::getNumber));

         if(map.size()!=list.size()){
             return  false;
         }

        // 遍历第二个数组，检查是否匹配
        for (KitProductParam product : list) {
            // 检查 productId 是否存在
            if (!map.containsKey(product.getId())) {
                return false;
            }
            // 检查 number 是否匹配
            if (!map.get(product.getId()).equals(product.getNumber())) {
                return false;
            }
            // 移除已匹配的 productId，防止重复匹配
            map.remove(product.getId());
        }

        // 如果 Map 为空，说明所有内容都匹配
        return map.isEmpty();

    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizProductIdParam> bizProductIdParamList) {
        List<String> ids =      bizProductIdParamList.stream().map(BizProductIdParam::getId).collect(Collectors.toList());
        List<ProductRelation> productRelationList = productRelationService.getRelationListByTargetIdList(ids);
        if(ObjectUtil.isNotEmpty(productRelationList)){
            List<BizProduct>  list =  this.listByIds( productRelationList.stream().map(ProductRelation::getObjectId).collect(Collectors.toList()));
           String names = String.join(",",list.stream().map(BizProduct::getProductName).collect(Collectors.toList()));
           throw  new CommonException("产品关联了套件 {} 。请先在套件中移除！",names);
        }
        // 执行删除
        this.removeByIds(ids);
        CommonDataChangeEventCenter.doDeleteWithDataId(BizDataTypeEnum.BIZ_PRODUCT.getValue(),CollStreamUtil.toList(bizProductIdParamList, BizProductIdParam::getId));
    }

    @Override
    public BizProductDetailsResult detail(BizProductIdParam bizProductIdParam) {
        BizProduct   bizProduct =  this.queryEntity(bizProductIdParam.getId());
        BizProductDetailsResult bizProductDetailsResult = new  BizProductDetailsResult();
        List<BizProductDetailsResult.KitProduct> list  =    productRelationService.getRelationListByObjectId(bizProductIdParam.getId()).stream().map(v->{
            JSONObject  jsonObject =      JSONUtil.parseObj( v.getExtJson());
            BizProductDetailsResult.KitProduct kitProduct =      new BizProductDetailsResult.KitProduct();
            kitProduct.setProduct(jsonObject.get("product",BizProduct.class));
            kitProduct.setNumber(jsonObject.get("number",Integer.class));
            return kitProduct;
        }).toList();
        bizProductDetailsResult.setBizProduct(bizProduct);
        bizProductDetailsResult.setProductList(list);
        return bizProductDetailsResult;
    }

    @Override
    public BizProduct queryEntity(String id) {
        BizProduct bizProduct = this.getById(id);
        if(ObjectUtil.isEmpty(bizProduct)) {
            throw new CommonException("产品管理不存在，id值为：{}", id);
        }
        return bizProduct;
    }

    @Override
    public List<BizProduct> queryEntityList(List<String> list) {
        return this.listByIds(list);
    }

    @Override
    public void validateProductIds(List<String> ids) {


        Set<String> vids = ids.stream().collect(Collectors.toSet());



        QueryWrapper<BizProduct> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(BizProduct::getId,vids).select(BizProduct::getId);
      List list =  this.list(queryWrapper);

      if(vids.size()!=list.size()){
          throw  new CommonException("错误产品编号数量不符合入参数量");
      }


    }

    @Override
    public List<BizProductChildren> getChildren(List<BizProductIdParam> bizProductIdParamList) {

        return   productRelationService
                .getRelationListByObjectIdList(bizProductIdParamList.stream().map(BizProductIdParam::getId)
                .collect(Collectors.toList())).stream().map(v->{
                    JSONObject  jsonObject =      JSONUtil.parseObj( v.getExtJson());
                    BizProductChildren productChildren =      new BizProductChildren();
                    productChildren.setProduct(jsonObject.get("product",BizProduct.class));
                    productChildren.setNumber(jsonObject.get("number",Integer.class));
                    productChildren.setObjectId(v.getObjectId());
                    return  productChildren;
                 }).collect(Collectors.toList());



    }

    @Override
    @Transactional
    public void editReconciliation(BizProductReconciliationEditParam param) {
        List<BizProduct> products  =   this.queryEntityList(param.getIds());
        products = products.stream().map(product -> {
                    // 将 param 的属性复制到 product 中
                    BeanUtil.copyProperties(param, product);
                    return product;
        })
                .collect(Collectors.toList());

        this.saveOrUpdateBatch(products);



    }


}
