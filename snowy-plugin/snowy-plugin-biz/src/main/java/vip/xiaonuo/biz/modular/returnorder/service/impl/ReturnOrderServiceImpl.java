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
package vip.xiaonuo.biz.modular.returnorder.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.xiaoymin.knife4j.core.util.CommonUtils;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.core.enums.BizDataTypeEnum;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.param.BizExpenditureRecordQueryParam;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.service.BizExpenditureRecordService;
import vip.xiaonuo.biz.modular.bizprocess.enums.BizProcessCategoryEnums;
import vip.xiaonuo.biz.modular.bizprocess.param.process.project.BizProcessProjectDeliveryParam;
import vip.xiaonuo.biz.modular.returnorder.param.*;
import vip.xiaonuo.biz.modular.returnorderitem.entity.ReturnOrderItem;
import vip.xiaonuo.biz.modular.returnorderitem.service.ReturnOrderItemService;
import vip.xiaonuo.biz.modular.saleprojectproductitem.entity.BizSaleProjectProductItem;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.entity.SaleProjectProductItemRelation;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.service.SaleProjectProductItemRelationService;
import vip.xiaonuo.biz.modular.settlementaccount.enums.SettlementCategoryEnum;
import vip.xiaonuo.biz.modular.settlementaccount.enums.SettlementStatusEnum;
import vip.xiaonuo.biz.modular.warehouses.param.DeliveryInRecordAddParam;
import vip.xiaonuo.biz.modular.warehouses.param.DeliveryOutRecordAddParam;
import vip.xiaonuo.biz.modular.warehouses.service.DeliveryRecordService;
import vip.xiaonuo.biz.modular.warehouses.service.WarehousesService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.listener.CommonDataChangeEventCenter;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.returnorder.entity.ReturnOrder;
import vip.xiaonuo.biz.modular.returnorder.mapper.ReturnOrderMapper;
import vip.xiaonuo.biz.modular.returnorder.service.ReturnOrderService;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 退货单表Service接口实现类
 *
 * @author 李治磊
 * @date  2024/12/16 11:16
 **/
@Service
public class ReturnOrderServiceImpl extends ServiceImpl<ReturnOrderMapper, ReturnOrder> implements ReturnOrderService {

    @Resource
    private ReturnOrderItemService returnOrderItemService;

    @Resource
    private DeliveryRecordService deliveryRecordService;

    @Resource
    private SaleProjectProductItemRelationService saleProjectProductItemRelationService;


    @Resource
    private BizExpenditureRecordService bizExpenditureRecordService;




    @Override
    public Page<ReturnOrder> page(ReturnOrderPageParam returnOrderPageParam) {
        QueryWrapper<ReturnOrder> queryWrapper = new QueryWrapper<ReturnOrder>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(returnOrderPageParam.getAmount())) {
            queryWrapper.lambda().eq(ReturnOrder::getAmount, returnOrderPageParam.getAmount());
        }
        if(ObjectUtil.isNotEmpty(returnOrderPageParam.getRemark())) {
            queryWrapper.lambda().like(ReturnOrder::getRemark, returnOrderPageParam.getRemark());
        }
        if(ObjectUtil.isNotEmpty(returnOrderPageParam.getWarehousesId())) {
            queryWrapper.lambda().eq(ReturnOrder::getWarehousesId, returnOrderPageParam.getWarehousesId());
        }
        if(ObjectUtil.isNotEmpty(returnOrderPageParam.getStartCreateTime()) && ObjectUtil.isNotEmpty(returnOrderPageParam.getEndCreateTime())) {
            queryWrapper.lambda().between(ReturnOrder::getCreateTime, returnOrderPageParam.getStartCreateTime(), returnOrderPageParam.getEndCreateTime());
        }

        if(ObjectUtil.isNotEmpty(returnOrderPageParam.getState())){
            queryWrapper.lambda().eq(ReturnOrder::getState,returnOrderPageParam.getState());
        }


        if(ObjectUtil.isNotEmpty(returnOrderPageParam.getProjectId())){
            queryWrapper.lambda().eq(ReturnOrder::getProjectId,returnOrderPageParam.getProjectId());
        }


        if(ObjectUtil.isAllNotEmpty(returnOrderPageParam.getSortField(), returnOrderPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(returnOrderPageParam.getSortOrder());
            queryWrapper.orderBy(true, returnOrderPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(returnOrderPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ReturnOrder::getId);
        }



       if(ObjectUtil.isNotEmpty( StpLoginUserUtil.getLoginUserDataScope())){
           queryWrapper.lambda().in(ReturnOrder::getOrg,StpLoginUserUtil.getLoginUserDataScope());
       }else {
           queryWrapper.lambda().eq(ReturnOrder::getUser,StpLoginUserUtil.getLoginUser().getId());
       }

        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public List<ReturnOrder> query(ReturnOrderQueryParam param) {

        QueryWrapper<ReturnOrder> queryWrapper = new QueryWrapper<>();
        queryWrapper.checkSqlInjection();
        if(ObjectUtil.isNotEmpty(param.getProjectId())){
            queryWrapper.lambda().eq(ReturnOrder::getProjectId,param.getProjectId());
        }
        if(ObjectUtil.isNotEmpty( StpLoginUserUtil.getLoginUserDataScope())){
            queryWrapper.lambda().in(ReturnOrder::getOrg,StpLoginUserUtil.getLoginUserDataScope());
        }else {
            queryWrapper.lambda().eq(ReturnOrder::getUser,StpLoginUserUtil.getLoginUser().getId());
        }
       List<ReturnOrder>  list = this.list(queryWrapper);

        if(ObjectUtil.isEmpty(list)){
            return  list;
        }

       Map<String,ReturnOrder>  returnOrderMap= list.stream().collect(Collectors.toMap(ReturnOrder::getId,v->{
           v.setProductList(new ArrayList<>());
           return  v;

       }));

        LambdaQueryWrapper<ReturnOrderItem> returnOrderItemLambdaQueryWrapper =  new QueryWrapper<ReturnOrderItem>().lambda();
        returnOrderItemLambdaQueryWrapper.in(ReturnOrderItem::getReturnOrderId,list.stream().map(ReturnOrder::getId).collect(Collectors.toList()));
        returnOrderItemService.list(returnOrderItemLambdaQueryWrapper).stream().forEach(v->{
            if(ObjectUtil.isEmpty( returnOrderMap.get(v.getReturnOrderId()).getProductList())){
                returnOrderMap.get(v.getReturnOrderId()).setProductList(new ArrayList<>());
            }
            returnOrderMap.get(v.getReturnOrderId()).getProductList().add(v);
        });

        return  list;




    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add( @Valid  ReturnOrderAddParam returnOrderAddParam) {

        ReturnOrder returnOrder = BeanUtil.toBean(returnOrderAddParam, ReturnOrder.class);
        if(returnOrder.getAmount().compareTo(BigDecimal.ZERO)<=0){
            returnOrder.setState(SettlementStatusEnum.AlreadySettled.getValue());
        }else {
            returnOrder.setState(SettlementStatusEnum.Unsettled.getValue());
        }
        this.save(returnOrder);
        List<ReturnOrderItem> items =   BeanUtil.copyToList(returnOrderAddParam.getProductList().stream().map(v->{
            v.setReturnOrderId(returnOrder.getId());
            return  v;
        }).collect(Collectors.toList()), ReturnOrderItem.class);
        returnOrderItemService.saveBatch(items);
        returnOrder.setProductList(items);

        if(ObjectUtil.isNotEmpty(returnOrder.getProductList())){
            List<DeliveryInRecordAddParam> delivery = createDeliveryOutRecordStrategy(returnOrder.getUser(),returnOrder.getProcessId(), DateUtil.date(),returnOrder.getProductList(),returnOrder.getId(),returnOrder.getWarehousesId());
            deliveryRecordService.addBathInRecord(delivery);

        }

        CommonDataChangeEventCenter.doAddWithData(BizDataTypeEnum.BIZ_RETURN_ORDER.getValue(), JSONUtil.createArray().put(returnOrder));
    }

    @Override
    public List<ReturnOrder> queryListByProjectId(String projectId) {
        QueryWrapper<ReturnOrder> queryWrapper = new QueryWrapper<ReturnOrder>();
        queryWrapper.lambda().eq(ReturnOrder::getProjectId,projectId);
        return this.list(queryWrapper);
    }

    @Override
    public List<ReturnOrder> queryListByProjectId(List<String> projectIds) {
        QueryWrapper<ReturnOrder> queryWrapper = new QueryWrapper<ReturnOrder>();
        queryWrapper.lambda().in(ReturnOrder::getProjectId,projectIds);
        return this.list(queryWrapper);
    }

    @Override
    public List<ReturnOrder> queryByProjectIds(List<String> projectIds) {


        // 如果 projectIds 为空，直接返回空列表
        if (CollectionUtil.isEmpty(projectIds)) {
            return Collections.emptyList();
        }



        // 查询符合条件的 oreturn 列表
        LambdaQueryWrapper<ReturnOrder> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(ReturnOrder::getProjectId, projectIds);
        List<ReturnOrder> itemList = this.list(queryWrapper);

        // 如果没有数据，直接返回空列表
        if (CollectionUtil.isEmpty(itemList)) {
            return itemList;
        }

        // 获取所有 的 ID
        List<String> itemIds = itemList.stream().map(ReturnOrder::getId).collect(Collectors.toList());
        LambdaQueryWrapper<ReturnOrderItem> returnOrderItemLambdaQueryWrapper =  new QueryWrapper<ReturnOrderItem>().lambda();
        returnOrderItemLambdaQueryWrapper.in(ReturnOrderItem::getReturnOrderId,itemIds);

        // 批量查询关联的子项
        List<ReturnOrderItem> relations = returnOrderItemService.list(returnOrderItemLambdaQueryWrapper);

        // 将子项按 objectId 分组
        Map<String, List<ReturnOrderItem>> relationMap = relations.stream().collect(Collectors.groupingBy(ReturnOrderItem::getReturnOrderId));

        // 设置子项
        itemList.forEach(item -> {
            List<ReturnOrderItem> children = relationMap.getOrDefault(item.getId(), Collections.emptyList());
            item.setProductList(children);
        });

        return itemList;

    }

    /**
     * 扣减套装产品库存策略，扣减子产品库存，不扣套装库存
     * @param Operator
     * @param processId
     * @param time
     * @param list
     * @return
     */
    private  List<DeliveryInRecordAddParam> createDeliveryOutRecordStrategy(String Operator,
                                                                             String processId,
                                                                             Date time,
                                                                             List<ReturnOrderItem> list,
                                                                             String objectId,
                                                                             String warehouseId
    ) {
        Map<String, ArrayList<DeliveryInRecordAddParam>> map =   list.stream().collect(Collectors.toMap(ReturnOrderItem::getProjectProductItemId, v-> new ArrayList<>()));
        saleProjectProductItemRelationService.queryListWhitObjectId(list.stream().map(ReturnOrderItem::getProjectProductItemId).toList()).stream().forEach(v->{
            DeliveryInRecordAddParam param =   new DeliveryInRecordAddParam();
            param.setOperator(Operator);
            param.setProcessCategory(BizProcessCategoryEnums.Process_sale_project_product_return.getValue());
            param.setProcessId(processId);
            param.setDeliveryTime(time);
            param.setProductId(v.getTargetId());
            param.setAmount(v.getNumber());
            map.get(v.getObjectId()).add(param);
        });
        List<DeliveryInRecordAddParam> result  = new ArrayList<>();
        list.forEach(v->{
            //如果这个产品不是套件产品，则加入出库单
            if (map.get(v.getProjectProductItemId()).isEmpty()){
                DeliveryInRecordAddParam param =     BeanUtil.copyProperties(v,DeliveryInRecordAddParam.class);
                param.setOperator(Operator);
                param.setProcessCategory(BizProcessCategoryEnums.Process_sale_project_product_return.getValue());
                param.setProcessId( processId);
                param.setDeliveryTime(time);
                param.setObjectId(objectId);
                param.setWarehousesId(warehouseId);

                result.add(param);
            }else {
                map.get(v.getProjectProductItemId()).forEach(item->{
                    item.setWarehousesId(warehouseId);
                    item.setAmount(item.getAmount().multiply(v.getAmount()));
                    item.setObjectId(objectId);

                    result.add(item);
                });
            }

        });
        return  new ArrayList<>(result.stream().collect(Collectors.toMap(DeliveryInRecordAddParam::getProductId,  // 键为 id
                        item -> item, // 值为 Item 对象
                        (item1, item2) -> {
                            item1.setAmount(item1.getAmount().add(item2.getAmount())); // 合并时将 amount 相加
                            return item1;
                        }
                ))
                .values());





    }






    @Override
    public ReturnOrder detail(ReturnOrderIdParam returnOrderIdParam) {
        return this.queryEntity(returnOrderIdParam.getId());
    }

    @Override
    public ReturnOrder queryEntity(String id) {
        ReturnOrder returnOrder = this.getById(id);
        if(ObjectUtil.isEmpty(returnOrder)) {
            throw new CommonException("退货单表不存在，id值为：{}", id);
        }
        return returnOrder;
    }

    @Override
    @Transactional
    public void updateStatus(String id) {
       ReturnOrder returnOrder =    this.queryEntity(id);
       BigDecimal bigDecimal = bizExpenditureRecordService
                 .countAmount(new BizExpenditureRecordQueryParam().setObjectId(id)
                 .setSettlementCategory(SettlementCategoryEnum.ReturnAndRefund.getValue()));
       
      
       if(bigDecimal.compareTo(returnOrder.getAmount())>0){
           throw  new CommonException("退款金额不能超出退货单金额");
       } else if (bigDecimal.compareTo(returnOrder.getAmount())==0) {
           returnOrder.setState(SettlementStatusEnum.AlreadySettled.getValue());
       }
       this.updateById(returnOrder);


    }
}
