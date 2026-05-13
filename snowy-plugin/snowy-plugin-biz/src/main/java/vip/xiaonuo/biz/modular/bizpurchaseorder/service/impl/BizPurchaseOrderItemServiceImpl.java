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

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.yulichang.base.MPJBaseServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import vip.xiaonuo.biz.modular.bizpurchaseorder.enums.BizPurchaseOrderStorageEnum;
import vip.xiaonuo.biz.modular.bizpurchaseorder.mapper.BizPurchaseOrderMapper;
import vip.xiaonuo.biz.modular.bizpurchaseorder.param.*;
import vip.xiaonuo.biz.modular.warehouses.param.DeliveryInRecordAddParam;
import vip.xiaonuo.biz.modular.warehouses.service.DeliveryRecordService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.bizpurchaseorder.entity.BizPurchaseOrderItem;
import vip.xiaonuo.biz.modular.bizpurchaseorder.mapper.BizPurchaseOrderItemMapper;
import vip.xiaonuo.biz.modular.bizpurchaseorder.service.BizPurchaseOrderItemService;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 采购子单Service接口实现类
 *
 * @author 李治磊
 * @date  2024/09/11 15:19
 **/
@Service
public class BizPurchaseOrderItemServiceImpl extends MPJBaseServiceImpl<BizPurchaseOrderItemMapper, BizPurchaseOrderItem> implements BizPurchaseOrderItemService {


    @Resource
    DeliveryRecordService deliveryRecordService;




    @Override
    public Page<BizPurchaseOrderItem> page(BizPurchaseOrderItemPageParam bizPurchaseOrderItemPageParam) {
        QueryWrapper<BizPurchaseOrderItem> queryWrapper = new QueryWrapper<BizPurchaseOrderItem>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizPurchaseOrderItemPageParam.getSortField(), bizPurchaseOrderItemPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizPurchaseOrderItemPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizPurchaseOrderItemPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizPurchaseOrderItemPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizPurchaseOrderItem::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }



    @Override
    @Transactional
    public void addBatch(@Validated  List<BizPurchaseOrderItemAddParam> params) {
      List<BizPurchaseOrderItem> list =  BeanUtil.copyToList(params,BizPurchaseOrderItem.class);
      this.saveBatch(list);
    }





    @Override
    public BizPurchaseOrderItem queryEntity(String id) {
        BizPurchaseOrderItem bizPurchaseOrderItem = this.getById(id);
        if(ObjectUtil.isEmpty(bizPurchaseOrderItem)) {
            throw new CommonException("采购子单不存在，id值为：{}", id);
        }
        return bizPurchaseOrderItem;
    }

    @Override
    public BizPurchaseOrderItem queryEntity(BizPurchaseOrderItemQuery query) {
        QueryWrapper<BizPurchaseOrderItem> bizPurchaseOrderItemQueryWrapper = new QueryWrapper<>();
        if(ObjectUtil.isNotEmpty(query.getProductIds())){
            bizPurchaseOrderItemQueryWrapper.lambda().in(BizPurchaseOrderItem::getProductId,query.getProductIds());
        }
        return  this.getOne(bizPurchaseOrderItemQueryWrapper,false);
    }

    @Override
    public List<BizPurchaseOrderItem> queryListByPurchaseOrderId(String id) {
        QueryWrapper<BizPurchaseOrderItem> queryWrapper =  new QueryWrapper<>();
        queryWrapper.lambda().eq(BizPurchaseOrderItem::getPurchaseOrderId,id);
        return this.list(queryWrapper);
    }

    @Override
    public List<BizPurchaseOrderItem> queryListByPurchaseOrderId(List<String> ids) {
        QueryWrapper<BizPurchaseOrderItem> queryWrapper =  new QueryWrapper<>();
        queryWrapper.lambda().in(BizPurchaseOrderItem::getPurchaseOrderId,ids);
        return this.list(queryWrapper);
    }




    @Transactional
    @Override
    public void batchInWareHouseByPurchaseOrderId(@Validated BizPurchaseOrderInWareHouseParam param) {

        List<BizPurchaseOrderItem> items = this.queryListByPurchaseOrderId(param.getOrderId());
        List<DeliveryInRecordAddParam> recordAddParams =    items.stream().map(v->{
            if(v.getStorageStatus().equals(BizPurchaseOrderStorageEnum.IN_WAREHOUSE.getValue())) {
                throw  new CommonException("采购单产品{}已入库，无法一键入库",v.getProductName());
            }
            v.setStorageStatus(BizPurchaseOrderStorageEnum.IN_WAREHOUSE.getValue());
            DeliveryInRecordAddParam addParam =  BeanUtil.copyProperties(param, DeliveryInRecordAddParam.class);
            addParam.setAmount(new BigDecimal(v.getNumber()));
            addParam.setProductId(v.getProductId());
            addParam.setDeliveryTime(DateTime.now());
            return addParam;
        }).collect(Collectors.toList());

        deliveryRecordService.addBathInRecord(recordAddParams);
        this.updateBatchById(items);



    }

    @Override
    @Transactional
    public void edit(BizPurchaseOrderItemEditParam param) {
        BizPurchaseOrderItem bizPurchaseOrderItem =        this.queryEntity(param.getId());
        BeanUtil.copyProperties(param,bizPurchaseOrderItem);
        this.updateById(bizPurchaseOrderItem);

    }


}
