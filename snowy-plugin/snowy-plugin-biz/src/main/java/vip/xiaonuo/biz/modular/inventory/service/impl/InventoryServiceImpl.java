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
package vip.xiaonuo.biz.modular.inventory.service.impl;

import camundajar.impl.scala.Product;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.yulichang.base.MPJBaseServiceImpl;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import jakarta.annotation.Resource;
import org.camunda.feel.syntaxtree.In;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.core.enums.BizDataTypeEnum;
import vip.xiaonuo.biz.modular.bizproduct.entity.BizProduct;
import vip.xiaonuo.biz.modular.bizproduct.enums.BizProductStatusEnum;
import vip.xiaonuo.biz.modular.bizproduct.param.BizProductPageParam;
import vip.xiaonuo.biz.modular.bizproduct.service.BizProductService;
import vip.xiaonuo.biz.modular.inventory.param.*;
import vip.xiaonuo.biz.modular.inventory.result.ProductInventory;
import vip.xiaonuo.biz.modular.saleproject.param.BizSaleProjectAddParam;
import vip.xiaonuo.biz.modular.warehouses.controller.WarehousesController;
import vip.xiaonuo.biz.modular.warehouses.service.WarehousesService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.listener.CommonDataChangeEventCenter;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.inventory.entity.Inventory;
import vip.xiaonuo.biz.modular.inventory.mapper.InventoryMapper;
import vip.xiaonuo.biz.modular.inventory.service.InventoryService;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 仓库库存Service接口实现类
 *
 * @author 李治磊
 * @date  2024/07/19 16:40
 **/
@Service
public class InventoryServiceImpl extends MPJBaseServiceImpl<InventoryMapper, Inventory> implements InventoryService {

    @Resource
    WarehousesService  warehousesService;

    @Resource
    BizProductService bizProductService;

    @Override
    public Page<ProductInventory> page(InventoryPageParam inventoryPageParam) {

        //检查仓库是否存在
        warehousesService.queryEntity(inventoryPageParam.getWarehousesId());
        MPJLambdaWrapper<Inventory> wrapper = new MPJLambdaWrapper<>();
        wrapper.checkSqlInjection();
        wrapper.eq(Inventory::getWarehousesId,inventoryPageParam.getWarehousesId());


        if(ObjectUtil.isNotEmpty(inventoryPageParam.getProductName())){
            wrapper.like(BizProduct::getProductName,inventoryPageParam.getProductName());
        }

        wrapper.selectAll(Inventory.class)
                .select(BizProduct::getProductName,BizProduct::getCategory,BizProduct::getProductCategory,BizProduct::getSafetyStock,BizProduct::getSpecs,BizProduct::getMinPrice,BizProduct::getSalePrice,BizProduct::getPurchasePrice)
                .leftJoin(BizProduct.class, BizProduct::getId, Inventory::getProductId);
        wrapper.eq(BizProduct::getStatus, BizProductStatusEnum.ENABLE.getValue());

       return this.selectJoinListPage(CommonPageRequest.defaultPage(),ProductInventory.class,wrapper);


//                .selectJoinList(ProductInventory.class, wrapper);

//        this.page(CommonPageRequest.defaultPage(), wrapper);



//        QueryWrapper<Inventory> queryWrapper = new QueryWrapper<Inventory>().checkSqlInjection();
//
//        Page<BizProduct> productPage =   bizProductService.page(BeanUtil.copyProperties(inventoryPageParam, BizProductPageParam.class));
//        Page<ProductInventory> page = BeanUtil.copyProperties(productPage,  Page.class);
//        queryWrapper.lambda().eq(Inventory::getWarehousesId,inventoryPageParam.getWarehousesId());
//        queryWrapper.lambda().in(Inventory::getProductId,productPage.getRecords().stream()
//                .map(v->v.getId()).collect(Collectors.toList()));
//        List<Inventory> list = this.list(queryWrapper);
//        List<ProductInventory> productInventoryList = productPage.getRecords().stream().map(product -> {
//                    Optional<Inventory> matchingInventory = list.stream().filter(inventory -> inventory.getProductId().equals(product.getId())).findFirst();return matchingInventory.map(inventory -> new ProductInventory(product, inventory))
//                            .orElse(new ProductInventory(product, null));
//                })
//                .collect(Collectors.toList());
//
//
//        page.setRecords(productInventoryList);


//        return  page;


    }

    @Override
    public List<ProductInventory> list(InventoryPageParam inventoryPageParam) {
        //检查仓库是否存在
        warehousesService.queryEntity(inventoryPageParam.getWarehousesId());
        MPJLambdaWrapper<Inventory> wrapper = new MPJLambdaWrapper<>();
        wrapper.checkSqlInjection();
        wrapper.eq(Inventory::getWarehousesId,inventoryPageParam.getWarehousesId());


        if(ObjectUtil.isNotEmpty(inventoryPageParam.getProductName())){
            wrapper.like(BizProduct::getProductName,inventoryPageParam.getProductName());
        }

        wrapper.selectAll(Inventory.class)
                .select(BizProduct::getProductName,BizProduct::getCategory,BizProduct::getProductCategory,BizProduct::getSafetyStock,BizProduct::getSpecs,BizProduct::getMinPrice,BizProduct::getSalePrice,BizProduct::getPurchasePrice)
                .leftJoin(BizProduct.class, BizProduct::getId, Inventory::getProductId);
        wrapper.eq(BizProduct::getStatus, BizProductStatusEnum.ENABLE.getValue());

        return this.selectJoinList(ProductInventory.class,wrapper);


    }


    @Override
    public Inventory detail(InventoryIdParam inventoryIdParam) {
        return this.queryEntity(inventoryIdParam.getId());
    }



    @Override
    public Inventory queryEntity(String id) {
        Inventory inventory = this.getById(id);
        if(ObjectUtil.isEmpty(inventory)) {
            throw new CommonException("仓库库存不存在，id值为：{}", id);
        }
        return inventory;

    }

    @Override
    public Inventory queryEntity(String pid, String wId) {
        QueryWrapper<Inventory> queryWrapper = new QueryWrapper<>();
        queryWrapper.checkSqlInjection();
        queryWrapper.lambda().eq(Inventory::getWarehousesId,wId);
        queryWrapper.lambda().eq(Inventory::getProductId,pid);
        Inventory  inventory   = this.getOne(queryWrapper);


        if(ObjectUtil.isEmpty(inventory)) {
            throw new CommonException("仓库库存不存在，id值为：{}",pid);
        }
        return  inventory;
    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void outBatchInventory(List<InventoryEditParam> inventoryEditParams) {
        // 构建查询条件
        List<String> keys = inventoryEditParams.stream()
                .map(v -> v.getProductId() + v.getWarehousesId())
                .collect(Collectors.toList());

        QueryWrapper<Inventory> queryWrapper = new QueryWrapper<>();
        queryWrapper.in("CONCAT(product_id, warehouses_id)", keys);

        // 查询现有库存
        List<Inventory> existingInventories = this.list(queryWrapper);
        Map<String, Inventory> inventoryMap = existingInventories.stream()
                .collect(Collectors.toMap(
                        v -> v.getProductId() + v.getWarehousesId(),
                        v -> v
                ));

        // 更新或插入库存
        List<Inventory> toSaveOrUpdate = inventoryEditParams.stream()
                .map(v -> {
                    String key = v.getProductId() + v.getWarehousesId();
                    Inventory inventory = inventoryMap.getOrDefault(key, BeanUtil.copyProperties(v, Inventory.class));
                    if (inventory.getCurrentCount() == null) {
                        inventory.setCurrentCount(BigDecimal.ZERO.subtract(v.getAmount()));
                    } else {
                        inventory.setCurrentCount(inventory.getCurrentCount().subtract(v.getAmount()));
                    }
                    return inventory;
                })
                .collect(Collectors.toList());

        // 批量保存或更新
        this.saveOrUpdateBatch(toSaveOrUpdate);


        CommonDataChangeEventCenter.doUpdateWithData(BizDataTypeEnum.BIZ_WAREHOUSES_INVENTORY_RECORD.getValue(), JSONUtil.parseArray(toSaveOrUpdate));


    }


    @Override
    @Transactional
    public void outInventory(InventoryEditParam inventoryEditParams) {
          QueryWrapper<Inventory> queryWrapper = new QueryWrapper<>();
         queryWrapper.lambda().eq(Inventory::getProductId,inventoryEditParams.getProductId()).eq(Inventory::getWarehousesId,inventoryEditParams.getWarehousesId());
         Inventory inventory =  this.getOne(queryWrapper);
           if(ObjectUtil.isEmpty(inventory)){
               inventory =    BeanUtil.copyProperties(inventoryEditParams,Inventory.class);
               inventory.setCurrentCount(BigDecimal.ZERO);

           }
           inventory.setCurrentCount(inventory.getCurrentCount().subtract(inventoryEditParams.getAmount()));

       //出库减少库存
        this.saveOrUpdate(inventory);
        CommonDataChangeEventCenter.doUpdateWithData(BizDataTypeEnum.BIZ_WAREHOUSES_INVENTORY_RECORD.getValue(),
                JSONUtil.createArray().put(JSONUtil.parse(inventory)));
    }

    @Override
    @Transactional
    public void inInventory(InventoryEditParam inventoryEditParams) {
        QueryWrapper<Inventory> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Inventory::getProductId,inventoryEditParams.getProductId())
                .eq(Inventory::getWarehousesId,inventoryEditParams.getWarehousesId());
        Inventory inventory =  this.getOne(queryWrapper);
        if(ObjectUtil.isEmpty(inventory)){
            inventory =    BeanUtil.copyProperties(inventoryEditParams,Inventory.class);
            inventory.setCurrentCount(BigDecimal.ZERO);

        }

        inventory.setCurrentCount(inventory.getCurrentCount().add(inventoryEditParams.getAmount()));

        //入库增加库存
        this.saveOrUpdate(inventory);

        CommonDataChangeEventCenter.doUpdateWithData(BizDataTypeEnum.BIZ_WAREHOUSES_INVENTORY_RECORD.getValue(),
                JSONUtil.createArray().put(JSONUtil.parse(inventory)));


    }

    @Override
    @Transactional
    public void add(InventoryAddParam param) {
        // 构建查询条件
        List<String> keys = param.getProductIds().stream()
                .map(v -> v + param.getWarehousesId())
                .collect(Collectors.toList());
        QueryWrapper<Inventory> queryWrapper = new QueryWrapper<>();
        queryWrapper.in("CONCAT(product_id, warehouses_id)", keys);

        // 查询现有库存
        List<Inventory> existingInventories = this.list(queryWrapper);
        Map<String, Inventory> inventoryMap = existingInventories.stream()
                .collect(Collectors.toMap(
                        v -> v.getProductId() + v.getWarehousesId(),
                        v -> v
                ));

        // 更新或插入库存
        List<Inventory> toSaveOrUpdate = param.getProductIds().stream()
                .map(v -> {
                    String key = v + param.getWarehousesId();
                   Inventory info = new Inventory();
                    info.setProductId(v);
                    info.setWarehousesId(param.getWarehousesId());
                    Inventory inventory = inventoryMap.getOrDefault(key, BeanUtil.copyProperties(info, Inventory.class));
                    if (inventory.getCurrentCount() == null) {
                        inventory.setCurrentCount(BigDecimal.ZERO.subtract(BigDecimal.ZERO));
                    } else {
                        inventory.setCurrentCount(inventory.getCurrentCount().subtract(BigDecimal.ZERO));
                    }
                    return inventory;
                })
                .collect(Collectors.toList());

        // 批量保存或更新
        this.saveOrUpdateBatch(toSaveOrUpdate);
        CommonDataChangeEventCenter.doUpdateWithData(BizDataTypeEnum.BIZ_WAREHOUSES_INVENTORY_RECORD.getValue(), JSONUtil.parseArray(toSaveOrUpdate));

    }

    @Override
    @Transactional
    public void inBatchInventory(List<InventoryEditParam> inventoryEditParams) {
        // 构建查询条件
        List<String> keys = inventoryEditParams.stream()
                .map(v -> v.getProductId() + v.getWarehousesId())
                .collect(Collectors.toList());

        QueryWrapper<Inventory> queryWrapper = new QueryWrapper<>();
        queryWrapper.in("CONCAT(product_id, warehouses_id)", keys);

        // 查询现有库存
        List<Inventory> existingInventories = this.list(queryWrapper);
        Map<String, Inventory> inventoryMap = existingInventories.stream()
                .collect(Collectors.toMap(
                        v -> v.getProductId() + v.getWarehousesId(),
                        v -> v
                ));

        // 更新或插入库存
        List<Inventory> toSaveOrUpdate = inventoryEditParams.stream()
                .map(v -> {
                    String key = v.getProductId() + v.getWarehousesId();
                    Inventory inventory = inventoryMap.getOrDefault(key, BeanUtil.copyProperties(v, Inventory.class));
                    if (inventory.getCurrentCount() == null) {
                        inventory.setCurrentCount(v.getAmount());
                    } else {
                        inventory.setCurrentCount(inventory.getCurrentCount().add(v.getAmount()));
                    }
                    return inventory;
                })
                .collect(Collectors.toList());

        // 批量保存或更新
        this.saveOrUpdateBatch(toSaveOrUpdate);
        CommonDataChangeEventCenter.doUpdateWithData(BizDataTypeEnum.BIZ_WAREHOUSES_INVENTORY_RECORD.getValue(), JSONUtil.parseArray(toSaveOrUpdate));



    }
}
