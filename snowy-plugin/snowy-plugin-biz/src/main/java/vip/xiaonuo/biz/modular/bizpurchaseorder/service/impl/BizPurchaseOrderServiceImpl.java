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
package vip.xiaonuo.biz.modular.bizpurchaseorder.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.base.MPJBaseServiceImpl;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import jakarta.annotation.Resource;
import org.apache.tika.utils.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.core.enums.BizDataTypeEnum;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.entity.BizExpenditureRecord;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.param.BizExpenditureRecordQueryParam;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.service.BizExpenditureRecordService;
import vip.xiaonuo.biz.modular.bizprocess.enums.BizProcessCategoryEnums;
import vip.xiaonuo.biz.modular.bizproduct.entity.BizProduct;
import vip.xiaonuo.biz.modular.bizproduct.enums.BizProductCategoryEnum;
import vip.xiaonuo.biz.modular.bizproduct.service.BizProductService;
import vip.xiaonuo.biz.modular.bizpurchaseorder.entity.BizPurchaseOrderItem;
import vip.xiaonuo.biz.modular.bizpurchaseorder.enums.BizPurchaseOrderSettlementEnum;
import vip.xiaonuo.biz.modular.bizpurchaseorder.enums.BizPurchaseOrderStorageEnum;
import vip.xiaonuo.biz.modular.bizpurchaseorder.mapper.BizPurchaseOrderItemMapper;
import vip.xiaonuo.biz.modular.bizpurchaseorder.param.*;
import vip.xiaonuo.biz.modular.bizpurchaseorder.result.BizPurchaseOrderDetail;
import vip.xiaonuo.biz.modular.bizpurchaseorder.result.BizPurchaseProductCost;
import vip.xiaonuo.biz.modular.bizpurchaseorder.service.BizPurchaseOrderItemService;
import vip.xiaonuo.biz.modular.org.entity.BizOrg;
import vip.xiaonuo.biz.modular.org.service.BizOrgService;
import vip.xiaonuo.biz.modular.settlementaccount.enums.SettlementCategoryEnum;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.listener.CommonDataChangeEventCenter;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.bizpurchaseorder.entity.BizPurchaseOrder;
import vip.xiaonuo.biz.modular.bizpurchaseorder.mapper.BizPurchaseOrderMapper;
import vip.xiaonuo.biz.modular.bizpurchaseorder.service.BizPurchaseOrderService;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 采购单Service接口实现类
 *
 * @author 李治磊
 * @date  2024/09/11 14:35
 **/
@Service
public class BizPurchaseOrderServiceImpl extends MPJBaseServiceImpl<BizPurchaseOrderMapper, BizPurchaseOrder> implements BizPurchaseOrderService {


    @Resource
    BizPurchaseOrderItemService bizPurchaseOrderItemService;

    @Resource
    BizExpenditureRecordService bizExpenditureRecordService;

    @Resource
    BizProductService bizProductService;

    @Resource
    BizOrgService bizOrgService;


    @Resource
    private BizPurchaseOrderItemMapper bizPurchaseOrderItemMapper;


    @Resource
    private BizPurchaseOrderMapper bizPurchaseOrderMapper;




    @Override
    public Page<BizPurchaseOrder> page(BizPurchaseOrderPageParam bizPurchaseOrderPageParam) {



        MPJLambdaWrapper<BizPurchaseOrder> queryWrapper = new MPJLambdaWrapper<BizPurchaseOrder>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizPurchaseOrderPageParam.getSettlementStatus())) {
            queryWrapper.eq(BizPurchaseOrder::getSettlementStatus, bizPurchaseOrderPageParam.getSettlementStatus());
        }
        if(ObjectUtil.isNotEmpty(bizPurchaseOrderPageParam.getStorageStatus())) {
            queryWrapper.eq(BizPurchaseOrder::getStorageStatus, bizPurchaseOrderPageParam.getStorageStatus());
        }
//        if(ObjectUtil.isNotEmpty(bizPurchaseOrderPageParam.getSupplierId())) {
//            queryWrapper.lambda().eq(BizPurchaseOrder::getSupplierId, bizPurchaseOrderPageParam.getSupplierId());
//        }
        if(ObjectUtil.isNotEmpty(bizPurchaseOrderPageParam.getStartCreateTime()) && ObjectUtil.isNotEmpty(bizPurchaseOrderPageParam.getEndCreateTime())) {
            queryWrapper.between(BizPurchaseOrder::getCreateTime, bizPurchaseOrderPageParam.getStartCreateTime(), bizPurchaseOrderPageParam.getEndCreateTime());
        }


        if(ObjectUtil.isAllNotEmpty(bizPurchaseOrderPageParam.getSortField(), bizPurchaseOrderPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizPurchaseOrderPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizPurchaseOrderPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizPurchaseOrderPageParam.getSortField()));
        } else {
            queryWrapper.orderByAsc(BizPurchaseOrder::getId);
        }





        if(ObjectUtil.isNotEmpty(bizPurchaseOrderPageParam.getProductName())){

           List<String>  list = bizProductService.queryList(new BizProductQueryParam()
                           .setProductName(bizPurchaseOrderPageParam.getProductName())
                           .setCategory(BizProductCategoryEnum.SINGLE_PRODUCT.getValue())).stream().map(BizProduct::getId).collect(Collectors.toList());

           if(ObjectUtil.isEmpty(list)){
               return  CommonPageRequest.defaultPage();
           }
            queryWrapper.selectAll(BizPurchaseOrder.class)
                    .rightJoin(BizPurchaseOrderItem.class, BizPurchaseOrderItem::getPurchaseOrderId, BizPurchaseOrder::getId)
                    .in(BizPurchaseOrderItem::getProductId,list);

        }

        if (bizPurchaseOrderPageParam.getMinAmount() != null) {
            queryWrapper.ge("amount", bizPurchaseOrderPageParam.getMinAmount());
        }

        if (bizPurchaseOrderPageParam.getMaxAmount() != null) {
            queryWrapper.le("amount", bizPurchaseOrderPageParam.getMaxAmount());
        }

        // 校验数据范围
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            //关联项目负责人所属机构
            queryWrapper.in(BizPurchaseOrder::getOrg,loginUserDataScope);
        } else {
            //只能看到我负责的客户id，不能看到我创建的
            queryWrapper.eq(BizPurchaseOrder::getCreateUser, StpUtil.getLoginIdAsString());
        }










        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public List<BizPurchaseOrder> list(BizPurchaseOrderQueryParam param) {

        MPJLambdaWrapper<BizPurchaseOrder> queryWrapper = new MPJLambdaWrapper<BizPurchaseOrder>().checkSqlInjection();
            if(ObjectUtil.isNotEmpty(param.getSupplierName())){

                queryWrapper.likeRight("JSON_UNQUOTE(JSON_EXTRACT(EXT_JSON, '$.supplier.name'))",
                        param.getSupplierName());
            }

        // 校验数据范围
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            //关联项目负责人所属机构
            queryWrapper.in(BizPurchaseOrder::getOrg,loginUserDataScope);
        } else {
            //只能看到我负责的客户id，不能看到我创建的
            queryWrapper.eq(BizPurchaseOrder::getCreateUser, StpUtil.getLoginIdAsString());
        }







        return  this.list(queryWrapper);
    }

    @Override
    public List<BizPurchaseOrder> detailList(BizPurchaseOrderQueryParam param) {


        MPJLambdaWrapper<BizPurchaseOrder> queryWrapper = new MPJLambdaWrapper<BizPurchaseOrder>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(param.getSettlementStatus())) {
            queryWrapper.eq(BizPurchaseOrder::getSettlementStatus, param.getSettlementStatus());
        }
        if(ObjectUtil.isNotEmpty(param.getStorageStatus())) {
            queryWrapper.eq(BizPurchaseOrder::getStorageStatus, param.getStorageStatus());
        }
//        if(ObjectUtil.isNotEmpty(bizPurchaseOrderPageParam.getSupplierId())) {
//            queryWrapper.lambda().eq(BizPurchaseOrder::getSupplierId, bizPurchaseOrderPageParam.getSupplierId());
//        }
        if(ObjectUtil.isNotEmpty(param.getStartCreateTime()) && ObjectUtil.isNotEmpty(param.getEndCreateTime())) {
            queryWrapper.between(BizPurchaseOrder::getCreateTime, param.getStartCreateTime(), param.getEndCreateTime());
        }


        if(ObjectUtil.isAllNotEmpty(param.getSortField(), param.getSortOrder())) {
            CommonSortOrderEnum.validate(param.getSortOrder());
            queryWrapper.orderBy(true, param.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(param.getSortField()));
        } else {
            queryWrapper.orderByAsc(BizPurchaseOrder::getId);
        }





        if(ObjectUtil.isNotEmpty(param.getProductName())){

            List<String>  list = bizProductService.queryList(new BizProductQueryParam()
                    .setProductName(param.getProductName())
                    .setCategory(BizProductCategoryEnum.SINGLE_PRODUCT.getValue())).stream().map(BizProduct::getId).collect(Collectors.toList());

            queryWrapper.selectAll(BizPurchaseOrder.class)
                    .rightJoin(BizPurchaseOrderItem.class, BizPurchaseOrderItem::getPurchaseOrderId, BizPurchaseOrder::getId)
                    .in(BizPurchaseOrderItem::getProductId,list);

        }

        if (param.getMinAmount() != null) {
            queryWrapper.ge("amount", param.getMinAmount());
        }

        if (param.getMaxAmount() != null) {
            queryWrapper.le("amount", param.getMaxAmount());
        }

        // 校验数据范围
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            //关联项目负责人所属机构
            queryWrapper.in(BizPurchaseOrder::getOrg,loginUserDataScope);
        } else {
            //只能看到我负责的客户id，不能看到我创建的
            queryWrapper.eq(BizPurchaseOrder::getCreateUser, StpUtil.getLoginIdAsString());
        }

        if(ObjectUtil.isNotEmpty(param.getOrgId())){
             List<String> orgids =  bizOrgService.getChildListById(bizOrgService.getAllOrgList(),param.getOrgId(),true).stream().map(BizOrg::getId).collect(Collectors.toList());
            queryWrapper.in(BizPurchaseOrder::getOrg,orgids);
        }



        List<BizPurchaseOrder> purchaseOrders = this.list(queryWrapper);

        List<String> ids = purchaseOrders.stream()
                .map(BizPurchaseOrder::getId)
                .collect(Collectors.toList());

// 查询所有订单项
        List<BizPurchaseOrderItem> allOrderItems = bizPurchaseOrderItemService
                .queryListByPurchaseOrderId(ids);

// 按 purchaseOrderId 分组
        Map<String, List<BizPurchaseOrderItem>> orderItemMap = allOrderItems.stream()
                .collect(Collectors.groupingBy(BizPurchaseOrderItem::getPurchaseOrderId));

// 绑定到每个订单
        purchaseOrders.forEach(order -> {
            List<BizPurchaseOrderItem> items = orderItemMap.get(order.getId());
            order.setOrderItems(items != null ? items : new ArrayList<>());
        });




        return purchaseOrders;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(@Validated BizPurchaseOrderAddParam bizPurchaseOrderAddParam) {
        BizPurchaseOrder bizPurchaseOrder = BeanUtil.toBean(bizPurchaseOrderAddParam, BizPurchaseOrder.class);
        bizPurchaseOrder.setSettlementStatus(BizPurchaseOrderSettlementEnum.NOT_COMPLETED.getValue());
        bizPurchaseOrder.setStorageStatus(BizPurchaseOrderStorageEnum.NOT_IN_WAREHOUSE.getValue());
        JSONObject jsonObject = JSONUtil.createObj().set("supplier",bizPurchaseOrderAddParam.getSupplier());
        bizPurchaseOrder.setExtJson(JSONUtil.toJsonStr(jsonObject));
        this.save(bizPurchaseOrder);
        bizPurchaseOrderAddParam.getProductList().forEach(v->{
            v.setStorageStatus(BizPurchaseOrderStorageEnum.NOT_IN_WAREHOUSE.getValue());
            v.setPurchaseOrderId(bizPurchaseOrder.getId());
            v.setCreateUser(bizPurchaseOrder.getCreateUser());
        });
        bizPurchaseOrderItemService.addBatch(bizPurchaseOrderAddParam.getProductList());
        CommonDataChangeEventCenter.doAddWithData(BizDataTypeEnum.BIZ_PURCHASE_ORDER.getValue(), JSONUtil.createArray().put(JSONUtil.parseObj(bizPurchaseOrder)));


    }



    @Override
    public BizPurchaseOrderDetail detail(BizPurchaseOrderIdParam bizPurchaseOrderIdParam) {

        BizPurchaseOrderDetail detail = new BizPurchaseOrderDetail();

        detail.setBizPurchaseOrder( this.queryEntity(bizPurchaseOrderIdParam.getId()));

        detail.setBizPurchaseOrderItemList(bizPurchaseOrderItemService.queryListByPurchaseOrderId(bizPurchaseOrderIdParam.getId()));

      List<BizExpenditureRecord> bizExpenditureRecordList =   bizExpenditureRecordService.queryEntityList(new BizExpenditureRecordQueryParam().setObjectId(bizPurchaseOrderIdParam.getId()));

        detail.setBizExpenditureRecordList(bizExpenditureRecordList);

        return  detail;

    }

    @Transactional
    @Override
    public void inWareHouse(@Validated  BizPurchaseOrderInWareHouseParam param) {
        BizPurchaseOrder bizPurchaseOrder =  this.queryEntity(param.getOrderId());
        if(bizPurchaseOrder.getStorageStatus().equals(BizPurchaseOrderStorageEnum.IN_WAREHOUSE.getValue())) {
            throw  new CommonException("采购单状态为已入库，无法入库");
        }
        bizPurchaseOrderItemService.batchInWareHouseByPurchaseOrderId(param);
        bizPurchaseOrder.setStorageStatus(BizPurchaseOrderStorageEnum.IN_WAREHOUSE.getValue());
        this.updateById(bizPurchaseOrder);
    }

    @Override
    public BizPurchaseOrder queryEntity(String id) {
        BizPurchaseOrder bizPurchaseOrder = this.getById(id);
        if(ObjectUtil.isEmpty(bizPurchaseOrder)) {
            throw new CommonException("采购单不存在，id值为：{}", id);
        }
        return bizPurchaseOrder;
    }

    @Override
    public void BizPurchaseOrderSettlementStatusCorrector(String id) {
        BizExpenditureRecordQueryParam queryParam = new BizExpenditureRecordQueryParam();
        queryParam.setObjectId(id);
        queryParam.setSettlementCategory(SettlementCategoryEnum.GOODS_EXPENDITURE.getValue());
        //查询支出单计算总金额

        BizPurchaseOrder order =  this.queryEntity(id);
        if(order.getSettlementStatus().equals(BizPurchaseOrderSettlementEnum.COMPLETED.getValue())){
            throw  new CommonException("该笔采购单已结算！");
        }
        BigDecimal CountAmount = bizExpenditureRecordService.countAmount(queryParam);
        if (CountAmount.compareTo(order.getAmount())>0){
            throw  new CommonException("金额超出采购单金额！");
        }

        if (CountAmount.compareTo(order.getAmount())==0){
              order.setSettlementStatus(BizPurchaseOrderSettlementEnum.COMPLETED.getValue());
       }



        this.saveOrUpdate(order);
    }

    @Override
    public List<BizPurchaseProductCost> calcProductCost(List<String> productIds) {
        if(ObjectUtil.isEmpty(productIds)){
            return  new ArrayList<>();
        }
        MPJLambdaWrapper<BizPurchaseOrderItem> wrapper = new MPJLambdaWrapper<BizPurchaseOrderItem>()
                .selectAll(BizPurchaseOrderItem.class)//查询user表全部字段
                .select(BizPurchaseOrder::getId, BizPurchaseOrder::getSettlementStatus)
                .leftJoin(BizPurchaseOrder.class, BizPurchaseOrder::getId, BizPurchaseOrderItem::getPurchaseOrderId)
                .eq(BizPurchaseOrder::getSettlementStatus, BizPurchaseOrderSettlementEnum.COMPLETED.getValue())
                .in(BizPurchaseOrderItem::getProductId,productIds);

                List<BizPurchaseOrderItem> orderItems = bizPurchaseOrderItemMapper.selectJoinList(BizPurchaseOrderItem.class, wrapper);
                Map<String, List<BizPurchaseOrderItem>> groupedByProductId = orderItems.stream()
                        .collect(Collectors.groupingBy(BizPurchaseOrderItem::getProductId));


                // 计算每个 productId 的平均单价
                List<BizPurchaseProductCost> list = new ArrayList<>();

                groupedByProductId.forEach((productId, items) -> {
                    // 计算总金额
                    BigDecimal totalAmount = items.stream()
                            .map(BizPurchaseOrderItem::getUnitAmount)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);

                    // 计算平均单价
                    BigDecimal averageAmount = totalAmount.divide(BigDecimal.valueOf(items.size()), 2, RoundingMode.HALF_UP);

                    BizPurchaseProductCost purchaseProductCost =  new BizPurchaseProductCost();
                    purchaseProductCost.setProductId(productId);
                    purchaseProductCost.setAmount(averageAmount);
                    list.add(purchaseProductCost);

                });






        return list;
    }

    @Override
    public void cancel(BizPurchaseOrderIdParam param) {

        BizPurchaseOrder bizPurchaseOrder = this.getById(param.getId());
        if(ObjectUtil.isEmpty(bizPurchaseOrder)) {
            throw new CommonException("采购单不存在，id值为：{}", param.getId());
        }
        if(bizPurchaseOrder.getStorageStatus().equals(BizPurchaseOrderSettlementEnum.COMPLETED.getValue())){
            throw  new CommonException("采购单已结算不能修改状态");
        }

        if(bizPurchaseOrder.getStorageStatus().equals(BizPurchaseOrderStorageEnum.IN_WAREHOUSE.getValue())){
            throw  new CommonException("采购单已入库不能修改状态");
        }
        bizPurchaseOrder.setSettlementStatus(BizPurchaseOrderSettlementEnum.Canceled.getValue());



        this.updateById(bizPurchaseOrder);









    }


    @Override
    @Transactional
    public void edit(BizPurchaseOrderEditParam editParam) {
           BizPurchaseOrder bizPurchaseOrder = this.queryEntity(editParam.getId());
           if(bizPurchaseOrder.getSettlementStatus().equals(BizPurchaseOrderSettlementEnum.COMPLETED.getValue())) {
               throw  new CommonException("已结算订单不支持修改！");
           }
        BizExpenditureRecordQueryParam queryParam = new BizExpenditureRecordQueryParam();
        queryParam.setObjectId(editParam.getId());
        queryParam.setSettlementCategory(SettlementCategoryEnum.GOODS_EXPENDITURE.getValue());
        //查询支出单计算总金额
        BigDecimal CountAmount = bizExpenditureRecordService.countAmount(queryParam);
        if(CountAmount.compareTo(BigDecimal.ZERO)>0){
            throw  new CommonException("该订单已有支出记录不支持修改！");
        }
        BeanUtil.copyProperties(editParam,bizPurchaseOrder);
        editParam.getProductList().forEach(v->{
            bizPurchaseOrderItemService.edit(v);
        });

        this.updateById(bizPurchaseOrder);








    }



    @Override
    @Transactional
    public void editAudit(BizPurchaseOrderEditParam editParam) {
        BizPurchaseOrder bizPurchaseOrder = this.queryEntity(editParam.getId());

        BeanUtil.copyProperties(editParam,bizPurchaseOrder);
        editParam.getProductList().forEach(v->{
            bizPurchaseOrderItemService.edit(v);
        });

        this.updateById(bizPurchaseOrder);








    }


    @Transactional
    @Override
    public void fastInWareOneHouse(BizPurchaseOrderInWareHouseOneParam param) {

        QueryWrapper<BizPurchaseOrder> bizPurchaseOrderQueryWrapper = new QueryWrapper<>();
        bizPurchaseOrderQueryWrapper.lambda()
                .eq(BizPurchaseOrder::getStorageStatus,BizPurchaseOrderStorageEnum.NOT_IN_WAREHOUSE.getValue()).eq(BizPurchaseOrder::getId,param.getOrderId());


        // 校验数据范围
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            //关联项目负责人所属机构
            bizPurchaseOrderQueryWrapper.lambda().in(BizPurchaseOrder::getOrg,loginUserDataScope);
        } else {
            //只能看到我负责的客户id，不能看到我创建的
            bizPurchaseOrderQueryWrapper.lambda().eq(BizPurchaseOrder::getCreateUser, StpUtil.getLoginIdAsString());
        }
         BizPurchaseOrder v =    this.getOne(bizPurchaseOrderQueryWrapper);
        if(ObjectUtil.isEmpty(v)){
            throw  new CommonException("采购订单未找到");
        }

        BizPurchaseOrderInWareHouseParam inWareHouseParam =  BeanUtil.copyProperties(param,BizPurchaseOrderInWareHouseParam.class);
        inWareHouseParam.setProcessCategory(BizProcessCategoryEnums.Process_procure_in_warehouse.getValue());
        inWareHouseParam.setProcessId(BizProcessCategoryEnums.Process_sys.getValue());
        inWareHouseParam.setOperator(StpUtil.getLoginIdAsString());
        inWareHouseParam.setOrderId(v.getId());
        inWareHouseParam.setDeliveryTime(DateUtil.date());
        inWareHouseParam.setObjectId(v.getId());
        inWareHouseParam.setRemark(param.getRemark());
        this.inWareHouse(inWareHouseParam);
    }

    @Transactional
    @Override
    public void fastInWareHouse(BizPurchaseOrderInWareHouseFastParam param) {

        QueryWrapper<BizPurchaseOrder> bizPurchaseOrderQueryWrapper = new QueryWrapper<>();
        bizPurchaseOrderQueryWrapper.lambda()
                .eq(BizPurchaseOrder::getSettlementStatus,BizPurchaseOrderSettlementEnum.COMPLETED.getValue())
                .eq(BizPurchaseOrder::getStorageStatus,BizPurchaseOrderStorageEnum.NOT_IN_WAREHOUSE.getValue());

        // 校验数据范围
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            //关联项目负责人所属机构
            bizPurchaseOrderQueryWrapper.lambda().in(BizPurchaseOrder::getOrg,loginUserDataScope);
        } else {
            //只能看到我负责的客户id，不能看到我创建的
            bizPurchaseOrderQueryWrapper.lambda().eq(BizPurchaseOrder::getCreateUser, StpUtil.getLoginIdAsString());
        }
        this.list(bizPurchaseOrderQueryWrapper).forEach(v->{
            BizPurchaseOrderInWareHouseParam inWareHouseParam =  BeanUtil.copyProperties(param,BizPurchaseOrderInWareHouseParam.class);
            inWareHouseParam.setProcessCategory(BizProcessCategoryEnums.Process_procure_in_warehouse.getValue());
            inWareHouseParam.setProcessId(BizProcessCategoryEnums.Process_sys.getValue());
            inWareHouseParam.setOperator(StpUtil.getLoginIdAsString());
            inWareHouseParam.setOrderId(v.getId());
            inWareHouseParam.setDeliveryTime(DateUtil.date());
            inWareHouseParam.setObjectId(v.getId());
            this.inWareHouse(inWareHouseParam);
        });
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void allocateFreightAndUpdateCost(String orderId) {
        // 1. 参数验证
            if (StringUtils.isBlank(orderId)) {
                        return;
            }
            // 2. 查询运费记录
            List<BizExpenditureRecord> freightRecords = queryFreightRecords(orderId);
            BigDecimal totalFreightAmount = freightRecords.stream()
                    .map(record -> record.getAmount() != null ? record.getAmount() : BigDecimal.ZERO)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            // 3. 检查是否需要分摊
            if (totalFreightAmount.compareTo(BigDecimal.ZERO) <= 0) {

                return;
            }

            // 4. 查询订单项
            List<BizPurchaseOrderItem> orderItems = bizPurchaseOrderItemService.queryListByPurchaseOrderId(orderId);
            if (CollectionUtil.isEmpty(orderItems)) {

                return;
            }
            // 5. 计算分摊基数
            BigDecimal totalAllocationBase = calculateAllocationBase(orderItems, "quantity");
            if (totalAllocationBase.compareTo(BigDecimal.ZERO) <= 0) {
                return;
            }
            // 6. 分摊运费并更新
            List<BizPurchaseOrderItem> updatedItems = new ArrayList<>();
            for (BizPurchaseOrderItem item : orderItems) {
                BigDecimal itemBase = item.getNumber() != null ?
                        new BigDecimal(item.getNumber()) : BigDecimal.ZERO;

                if (itemBase.compareTo(BigDecimal.ZERO) > 0) {
                    // 计算分摊比例
                    BigDecimal allocationRatio = itemBase.divide(totalAllocationBase, 10, RoundingMode.HALF_UP);

                    // 计算分摊金额
                    BigDecimal allocatedAmount = totalFreightAmount.multiply(allocationRatio)
                            .setScale(2, RoundingMode.HALF_UP);

                    // 计算单位运费
                    BigDecimal freightPerUnit = allocatedAmount.divide(itemBase, 4, RoundingMode.HALF_UP);

                    // 计算含运费单价
                    BigDecimal unitPrice = item.getUnitAmount() != null ? item.getUnitAmount() : BigDecimal.ZERO;
                    BigDecimal unitCostWithFreight = unitPrice.add(freightPerUnit);

                    item.setUnitCostWithFreight(unitCostWithFreight);
                    item.setFreightShareAmount(allocatedAmount);
                    updatedItems.add(item);
                }
            }
            if (!updatedItems.isEmpty()) {
                bizPurchaseOrderItemService.updateBatchById(updatedItems);
            }


    }

    // 提取的辅助方法
    private List<BizExpenditureRecord> queryFreightRecords(String orderId) {
        return bizExpenditureRecordService.queryEntityList(
                new BizExpenditureRecordQueryParam()
                        .setObjectId(orderId)
                        .setSettlementCategory(SettlementCategoryEnum.ProcurementFreight.getValue())
        );
    }





    private BigDecimal calculateAllocationBase(List<BizPurchaseOrderItem> items, String baseType) {
        switch (baseType) {
            case "quantity":
                return items.stream()
                        .map(item -> item.getNumber() != null ? new BigDecimal(item.getNumber()) : BigDecimal.ZERO)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);
            case "amount":
                return items.stream()
                        .map(item -> item.getUnitAmount() != null ? item.getUnitAmount() : BigDecimal.ZERO)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);
            // 其他分摊基数类型...
            default:
                return calculateAllocationBase(items, "quantity");
        }
    }


}



