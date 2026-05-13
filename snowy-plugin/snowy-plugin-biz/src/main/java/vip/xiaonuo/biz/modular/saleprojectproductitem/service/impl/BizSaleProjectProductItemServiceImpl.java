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
package vip.xiaonuo.biz.modular.saleprojectproductitem.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import vip.xiaonuo.biz.core.enums.BizDataTypeEnum;
import vip.xiaonuo.biz.modular.bizproduct.entity.BizProduct;
import vip.xiaonuo.biz.modular.bizproduct.service.BizProductService;
import vip.xiaonuo.biz.modular.saleprojectproductitem.enums.BizSaleProjectProductItemCategoryEnum;
import vip.xiaonuo.biz.modular.saleprojectproductitem.enums.BizSaleProjectProductItemStateEnum;
import vip.xiaonuo.biz.modular.saleprojectproductitem.param.*;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.entity.SaleProjectProductItemRelation;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.service.SaleProjectProductItemRelationService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.listener.CommonDataChangeEventCenter;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.saleprojectproductitem.entity.BizSaleProjectProductItem;
import vip.xiaonuo.biz.modular.saleprojectproductitem.mapper.BizSaleProjectProductItemMapper;
import vip.xiaonuo.biz.modular.saleprojectproductitem.service.BizSaleProjectProductItemService;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 销售项目产品子表Service接口实现类
 *
 * @author 李治磊
 * @date  2024/07/30 11:04
 **/
@Service
@Validated
public class BizSaleProjectProductItemServiceImpl extends ServiceImpl<BizSaleProjectProductItemMapper, BizSaleProjectProductItem> implements BizSaleProjectProductItemService {

    @Override
    public Page<BizSaleProjectProductItem> page(BizSaleProjectProductItemPageParam bizSaleProjectProductItemPageParam) {
        QueryWrapper<BizSaleProjectProductItem> queryWrapper = new QueryWrapper<BizSaleProjectProductItem>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizSaleProjectProductItemPageParam.getProjectId())) {
            queryWrapper.lambda().eq(BizSaleProjectProductItem::getProjectId, bizSaleProjectProductItemPageParam.getProjectId());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectProductItemPageParam.getProductId())) {
            queryWrapper.lambda().eq(BizSaleProjectProductItem::getProductId, bizSaleProjectProductItemPageParam.getProductId());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectProductItemPageParam.getCategory())) {
            queryWrapper.lambda().eq(BizSaleProjectProductItem::getCategory, bizSaleProjectProductItemPageParam.getCategory());
        }
        if(ObjectUtil.isNotEmpty(bizSaleProjectProductItemPageParam.getState())) {
            queryWrapper.lambda().eq(BizSaleProjectProductItem::getState, bizSaleProjectProductItemPageParam.getState());
        }
        if(ObjectUtil.isAllNotEmpty(bizSaleProjectProductItemPageParam.getSortField(), bizSaleProjectProductItemPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizSaleProjectProductItemPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizSaleProjectProductItemPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizSaleProjectProductItemPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizSaleProjectProductItem::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }



    @Resource
    private BizProductService bizProductService;

    @Resource
    private SaleProjectProductItemRelationService saleProjectProductItemRelationService;


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizSaleProjectProductItemAddParam bizSaleProjectProductItemAddParam) {
        BizSaleProjectProductItem bizSaleProjectProductItem = BeanUtil.toBean(bizSaleProjectProductItemAddParam, BizSaleProjectProductItem.class);
        this.save(bizSaleProjectProductItem);
    }

    private  void  checkParam(List<? extends BizSaleProjectProductItemAddParam> param){
        List<String>  productIds = param.stream().map(BizSaleProjectProductItemAddParam::getProductId).toList();
        List<BizProduct> bizProducts =  bizProductService.listByIds(productIds);
        if(bizProducts.size()!=productIds.size()) {
            throw new CommonException("订单产品编号数据错误！部分产品ID不存在。");
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void unbindAndAddBatch(String projectId,@Valid List<BizSaleProjectProductItemAddParam> bizSaleProjectProductItemAddParamList) {
        //先解除原有关系
        QueryWrapper<BizSaleProjectProductItem> removeQueryWrapper = new QueryWrapper<BizSaleProjectProductItem>();
        removeQueryWrapper.lambda().eq(BizSaleProjectProductItem::getProjectId,projectId).select(BizSaleProjectProductItem::getId);
        List<BizSaleProjectProductItem>   bizSaleProjectProductItems = this.list(removeQueryWrapper);
        this.removeByIds(bizSaleProjectProductItems);
        CommonDataChangeEventCenter.doDeleteWithDataId(BizDataTypeEnum.BIZ_SALE_PROJECT_PRODUCT_ITEM.getValue(), bizSaleProjectProductItems.stream().map(BizSaleProjectProductItem::getId).toList());
        if(bizSaleProjectProductItemAddParamList.isEmpty()) {
            return;
        }
        QueryWrapper<BizSaleProjectProductItem> queryWrapper = new QueryWrapper<BizSaleProjectProductItem>();
        queryWrapper.lambda().eq(BizSaleProjectProductItem::getProjectId,projectId);
        checkParam(bizSaleProjectProductItemAddParamList);
        List<BizSaleProjectProductItem> list =   bizSaleProjectProductItemAddParamList.stream().map(v->{
            BizSaleProjectProductItem bean =  BeanUtil.toBean(v,BizSaleProjectProductItem.class);
            bean.setState(BizSaleProjectProductItemStateEnum.WAIT_DELIVER.getValue());
            bean.setCategory(BizSaleProjectProductItemCategoryEnum.INIT.getValue());
            bean.setChildren(BeanUtil.copyToList(v.getChildren(),SaleProjectProductItemRelation.class));
            return  bean;
        }).collect(Collectors.toList());
        this.saveBatch(list);
        CommonDataChangeEventCenter.doAddWithData(BizDataTypeEnum.BIZ_SALE_PROJECT_PRODUCT_ITEM.getValue(), JSONUtil.parseArray(list));



    }

    @Override
    @Transactional
    public void addBathWithReissueOrder(@Valid  List<BizSaleProjectProductItemAddWhitReissueOrderParam> bizSaleProjectProductItemAddParamList) {
        checkParam(bizSaleProjectProductItemAddParamList);
        List<BizSaleProjectProductItem> list =   bizSaleProjectProductItemAddParamList.stream().map(v->{
            BizSaleProjectProductItem bean =  BeanUtil.toBean(v,BizSaleProjectProductItem.class);
            bean.setChildren(BeanUtil.copyToList(v.getChildren(),SaleProjectProductItemRelation.class));
            return  bean;
        }).collect(Collectors.toList());
        this.saveBatch(list);
        CommonDataChangeEventCenter.doAddWithData(BizDataTypeEnum.BIZ_SALE_PROJECT_PRODUCT_ITEM.getValue(), JSONUtil.parseArray(list));

    }


    @Override
    public void batchProjectItemProductStateWithWait(String projectId) {
                UpdateWrapper<BizSaleProjectProductItem> updateWrapper = new UpdateWrapper<>();
                 updateWrapper.lambda().eq(BizSaleProjectProductItem::getProjectId,projectId);
                 updateWrapper.lambda().set(BizSaleProjectProductItem::getState,BizSaleProjectProductItemStateEnum.WAIT_DELIVER.getValue());
                 this.update(updateWrapper);

    }


    @Override
    public List<BizSaleProjectProductItem> listByProjectId(String projectId) {
        QueryWrapper<BizSaleProjectProductItem> queryWrapper = new QueryWrapper<BizSaleProjectProductItem>();
        queryWrapper.lambda().eq(BizSaleProjectProductItem::getProjectId,projectId);
        HashMap<String,BizSaleProjectProductItem> map = new HashMap();
        List<BizSaleProjectProductItem>  list =  this.list(queryWrapper);
        saleProjectProductItemRelationService.
                queryListWhitObjectId(list.stream()
                        .map(v->{
                            map.put(v.getId(),v);
                            return  v.getId();

                        }).
                        collect(Collectors.toList())).stream().forEach(v->{
                    BizSaleProjectProductItem item   =   map.get(v.getObjectId());

                    if(ObjectUtil.isEmpty( item.getChildren())){
                        item.setChildren(new ArrayList<SaleProjectProductItemRelation>());
                    }
                    item.getChildren().add(v);

                });


        return  list;
    }

    @Override
    public List<BizSaleProjectProductItem> listInProjectId(List<String> projectIds) {
        // 如果 projectIds 为空，直接返回空列表
        if (CollectionUtil.isEmpty(projectIds)) {
            return Collections.emptyList();
        }

        // 查询符合条件的 BizSaleProjectProductItem 列表
        LambdaQueryWrapper<BizSaleProjectProductItem> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(BizSaleProjectProductItem::getProjectId, projectIds);
        List<BizSaleProjectProductItem> itemList = this.list(queryWrapper);

        // 如果没有数据，直接返回空列表
        if (CollectionUtil.isEmpty(itemList)) {
            return itemList;
        }

        // 获取所有 BizSaleProjectProductItem 的 ID
        List<String> itemIds = itemList.stream()
                .map(BizSaleProjectProductItem::getId)
                .collect(Collectors.toList());

        // 批量查询关联的子项
        List<SaleProjectProductItemRelation> relations = saleProjectProductItemRelationService.queryListWhitObjectId(itemIds);

        // 将子项按 objectId 分组
        Map<String, List<SaleProjectProductItemRelation>> relationMap = relations.stream()
                .collect(Collectors.groupingBy(SaleProjectProductItemRelation::getObjectId));

        // 设置子项
        itemList.forEach(item -> {
            List<SaleProjectProductItemRelation> children = relationMap.getOrDefault(item.getId(), Collections.emptyList());
            item.setChildren(children);
        });

        return itemList;
    }



    @Override
    public List<BizSaleProjectProductItem> queryList(BizSaleProjectProductQueryParam queryParam) {
        QueryWrapper<BizSaleProjectProductItem> queryWrapper = new QueryWrapper<BizSaleProjectProductItem>();

        if(ObjectUtil.isEmpty(queryParam)){
            throw new CommonException("查询参数不能为空");
        }

        if(ObjectUtil.isNotEmpty(queryParam.getProjectId())){
            queryWrapper.lambda().eq(BizSaleProjectProductItem::getProjectId,queryParam.getProjectId());
        }


        if(ObjectUtil.isNotEmpty(queryParam.getCategory())){
            BizSaleProjectProductItemCategoryEnum.validate(queryParam.getCategory());
            queryWrapper.lambda().eq(BizSaleProjectProductItem::getCategory,queryParam.getCategory());
        }

        if(ObjectUtil.isNotEmpty(queryParam.getProjectReissueOrderID())){
            queryWrapper.lambda().eq(BizSaleProjectProductItem::getProjectReissueOrderId,queryParam.getProjectReissueOrderID());
        }


        HashMap<String,BizSaleProjectProductItem> map = new HashMap();
      List<BizSaleProjectProductItem>   bizSaleProjectProductItems = this.list(queryWrapper);
      saleProjectProductItemRelationService.
              queryListWhitObjectId(bizSaleProjectProductItems.stream()
                      .map(v->{
                          map.put(v.getId(),v);
                          return  v.getId();

                      }).
                      collect(Collectors.toList())).stream().forEach(v->{
                  BizSaleProjectProductItem item   =   map.get(v.getObjectId());

                  if(ObjectUtil.isEmpty( item.getChildren())){
                      item.setChildren(new ArrayList<SaleProjectProductItemRelation>());
                  }
                  item.getChildren().add(v);

              });







        return bizSaleProjectProductItems;
    }

    @Override
    @Transactional
    public void batchUpdateDelivery(@Valid  List<BizSaleProjectProductItemUpdateDeliveryParam> paramList) {
        List<BizSaleProjectProductItem> list =   this.listByIds(paramList.stream().map(BizSaleProjectProductItemUpdateDeliveryParam::getProjectProductItemId).collect(Collectors.toList()));

        if(list.size()!=paramList.size()){
            throw  new CommonException("参数数量错误 结果{}条记录，传入{}条记录，不符合",list.size(),paramList.size());

        }
        Map<String,BizSaleProjectProductItemUpdateDeliveryParam> paramMap=   paramList.stream().collect(Collectors.toMap(BizSaleProjectProductItemUpdateDeliveryParam::getProjectProductItemId, v->v));
        list.forEach(v->{
                v.setDelivery(v.getDelivery().add(paramMap.get(v.getId()).getAmount()));
                int result = v.getDelivery().compareTo(v.getNumber());
                if(result>0){
                    throw  new CommonException("错误已发货总数量大于，订单产品数量数量,子订单编号{} 产品名称{} 发货总数量{} 总数量{}",
                            v.getId(),v.getProductName(),v.getDelivery(),v.getNumber());
                } else if (result ==0) {
                        v.setState(BizSaleProjectProductItemStateEnum.SHIPPED.getValue());
                }else {
                    if(v.getDelivery().compareTo(BigDecimal.ZERO)>0){
                            v.setState(BizSaleProjectProductItemStateEnum.PART_WAIT_DELIVER.getValue());
                    }
                }
        });
        this.saveOrUpdateBatch(list);
        CommonDataChangeEventCenter.doUpdateWithData( BizDataTypeEnum.BIZ_SALE_PROJECT_PRODUCT_ITEM.getValue(), JSONUtil.parseArray(list));



    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizSaleProjectProductItemEditParam bizSaleProjectProductItemEditParam) {
        BizSaleProjectProductItem bizSaleProjectProductItem = this.queryEntity(bizSaleProjectProductItemEditParam.getId());
        BeanUtil.copyProperties(bizSaleProjectProductItemEditParam, bizSaleProjectProductItem);
        this.updateById(bizSaleProjectProductItem);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizSaleProjectProductItemIdParam> bizSaleProjectProductItemIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizSaleProjectProductItemIdParamList, BizSaleProjectProductItemIdParam::getId));
    }

    @Override
    public BizSaleProjectProductItem detail(BizSaleProjectProductItemIdParam bizSaleProjectProductItemIdParam) {
        return this.queryEntity(bizSaleProjectProductItemIdParam.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void editMark(BizSaleProjectProductEditMarkParam param) {
        QueryWrapper<BizSaleProjectProductItem> wrapper = new QueryWrapper();
        wrapper.lambda().eq(BizSaleProjectProductItem::getId,param.getId());
        wrapper.lambda().select(BizSaleProjectProductItem::getMark).select(BizSaleProjectProductItem::getId);
        BizSaleProjectProductItem item =  this.getOne(wrapper);
        item.setMark(param.getMark());
        this.updateById(item);






    }

    @Override
    public BizSaleProjectProductItem queryEntity(String id) {
        BizSaleProjectProductItem bizSaleProjectProductItem = this.getById(id);
        if(ObjectUtil.isEmpty(bizSaleProjectProductItem)) {
            throw new CommonException("销售项目产品子表不存在，id值为：{}", id);
        }
        return bizSaleProjectProductItem;
    }
    @Override
    public BizSaleProjectProductItem queryEntity(BizSaleProjectProductItemQueryParam param) {

        QueryWrapper<BizSaleProjectProductItem> queryWrapper = new QueryWrapper<>();
        if(ObjectUtil.isNotEmpty(param.getProductIds())){
                queryWrapper.lambda().in(BizSaleProjectProductItem::getProductId,param.getProductIds());
        }

        return this.getOne(queryWrapper);
    }

    @Override
    public List<BizSaleProjectProductItem> queryList(List<String> id) {
        return this.listByIds(id);
    }
}
