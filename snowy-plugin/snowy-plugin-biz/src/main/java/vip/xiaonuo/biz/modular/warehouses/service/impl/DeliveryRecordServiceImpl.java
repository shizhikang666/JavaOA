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
package vip.xiaonuo.biz.modular.warehouses.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.xiaoymin.knife4j.core.util.CommonUtils;
import com.github.yulichang.base.MPJBaseServiceImpl;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import vip.xiaonuo.biz.core.enums.BizDataTypeEnum;
import vip.xiaonuo.biz.modular.bizprocess.enums.BizProcessCategoryEnums;
import vip.xiaonuo.biz.modular.bizproduct.entity.BizProduct;
import vip.xiaonuo.biz.modular.bizproduct.enums.BizProductStatusEnum;
import vip.xiaonuo.biz.modular.bizproduct.service.BizProductService;
import vip.xiaonuo.biz.modular.inventory.entity.Inventory;
import vip.xiaonuo.biz.modular.inventory.service.InventoryService;
import vip.xiaonuo.biz.modular.org.service.BizOrgService;
import vip.xiaonuo.biz.modular.saleproject.entity.BizSaleProject;
import vip.xiaonuo.biz.modular.warehouses.enums.DeliveryRecordCategoryEnum;
import vip.xiaonuo.biz.modular.warehouses.enums.DeliveryRecordProcessCategoryEnum;
import vip.xiaonuo.biz.modular.warehouses.param.*;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.listener.CommonDataChangeEventCenter;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.warehouses.entity.DeliveryRecord;
import vip.xiaonuo.biz.modular.warehouses.mapper.DeliveryRecordMapper;
import vip.xiaonuo.biz.modular.warehouses.service.DeliveryRecordService;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 仓库出入库记录Service接口实现类
 *
 * @author 李治磊
 * @date  2024/08/30 15:38
 **/

@Service
public class DeliveryRecordServiceImpl extends MPJBaseServiceImpl<DeliveryRecordMapper, DeliveryRecord> implements DeliveryRecordService {

    @Resource
    BizProductService bizProductService;

    @Resource
    InventoryService inventoryService;


    @Resource
    BizOrgService bizOrgService;

    @Override
    public Page<DeliveryRecord> page(DeliveryRecordPageParam deliveryRecordPageParam) {
        QueryWrapper<DeliveryRecord> queryWrapper = new QueryWrapper<DeliveryRecord>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(deliveryRecordPageParam.getWarehousesId())) {
            queryWrapper.lambda().eq(DeliveryRecord::getWarehousesId, deliveryRecordPageParam.getWarehousesId());
        }
        if(ObjectUtil.isNotEmpty(deliveryRecordPageParam.getProcessId())) {
            queryWrapper.lambda().eq(DeliveryRecord::getProcessId, deliveryRecordPageParam.getProcessId());
        }
        if(ObjectUtil.isNotEmpty(deliveryRecordPageParam.getProductId())) {
            queryWrapper.lambda().eq(DeliveryRecord::getProductId, deliveryRecordPageParam.getProductId());
        }
        if(ObjectUtil.isNotEmpty(deliveryRecordPageParam.getAmount())) {
            queryWrapper.lambda().eq(DeliveryRecord::getAmount, deliveryRecordPageParam.getAmount());
        }
        if(ObjectUtil.isNotEmpty(deliveryRecordPageParam.getCategory())) {
            queryWrapper.lambda().eq(DeliveryRecord::getCategory, deliveryRecordPageParam.getCategory());
        }
        if(ObjectUtil.isNotEmpty(deliveryRecordPageParam.getProcessCategory())) {
            queryWrapper.lambda().eq(DeliveryRecord::getProcessCategory, deliveryRecordPageParam.getProcessCategory());
        }
        if(ObjectUtil.isNotEmpty(deliveryRecordPageParam.getOperator())) {
            queryWrapper.lambda().eq(DeliveryRecord::getOperator, deliveryRecordPageParam.getOperator());
        }
        if(ObjectUtil.isAllNotEmpty(deliveryRecordPageParam.getSortField(), deliveryRecordPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(deliveryRecordPageParam.getSortOrder());
            queryWrapper.orderBy(true, deliveryRecordPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(deliveryRecordPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(DeliveryRecord::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    /**
     * 导出本公司产品非本公司仓库发货记录
     * @param deliveryRecordPageParam
     * @return
     */
    @Override
    public List<DeliveryRecord> exportOtherCompanyRecordsList(OtherCompanyRecordsParam deliveryRecordPageParam) {
        MPJLambdaWrapper<DeliveryRecord> wrapper = new MPJLambdaWrapper<>();
        wrapper.selectAll(DeliveryRecord.class)
                .select(BizProduct::getProductName,
                        BizProduct::getOrg,BizProduct::getProductCategory,BizProduct::getSafetyStock,BizProduct::getSpecs,BizProduct::getMinPrice,BizProduct::getSalePrice,BizProduct::getPurchasePrice)
                .leftJoin(BizProduct.class, BizProduct::getId, DeliveryRecord::getProductId);


        wrapper.eq(BizProduct::getStatus, BizProductStatusEnum.ENABLE.getValue());

        wrapper.in(BizProduct::getOrg,   bizOrgService.getChildListById(bizOrgService.getAllOrgList(),deliveryRecordPageParam.getOrgId(),true).stream().map(v->v.getId()).collect(Collectors.toList()));
       wrapper.notIn(DeliveryRecord::getWarehousesId,deliveryRecordPageParam.getWarehousesId());
        if(ObjectUtil.isNotEmpty(deliveryRecordPageParam.getProductName())){
            wrapper.like(BizProduct::getProductName,deliveryRecordPageParam.getProductName());
        }
        if(ObjectUtil.isNotEmpty(deliveryRecordPageParam.getDeliveryStartTime()) && ObjectUtil.isNotEmpty(deliveryRecordPageParam.getDeliveryEndTime())) {
            wrapper.between(DeliveryRecord::getDeliveryTime, deliveryRecordPageParam.getDeliveryStartTime(), deliveryRecordPageParam.getDeliveryEndTime());
        }



        return this.list(wrapper);
    }

    @Override
    @Transactional
    public void add(DeliveryRecordAddParam addParam) {

          Inventory inventory =
                  inventoryService.queryEntity(addParam.getProductId(),addParam.getWarehousesId());

         BigDecimal resultAmount =  addParam.getAmount().subtract( inventory.getCurrentCount());
        addParam.setAmount(resultAmount);


        if(addParam.getAmount().compareTo(BigDecimal.ZERO)>0){
            DeliveryInRecordAddParam deliveryInRecordAddParam = new DeliveryInRecordAddParam();
            BeanUtil.copyProperties(addParam,deliveryInRecordAddParam);
            deliveryInRecordAddParam.setOperator((String) StpUtil.getLoginId());
            deliveryInRecordAddParam.setProcessCategory(BizProcessCategoryEnums.Process_sys.getValue());
            deliveryInRecordAddParam.setProcessId(BizProcessCategoryEnums.Process_sys.getValue());

            this.addInRecord(deliveryInRecordAddParam);
        }else {
            DeliveryOutRecordAddParam deliveryInRecordAddParam = new DeliveryOutRecordAddParam();
            BeanUtil.copyProperties(addParam,deliveryInRecordAddParam);
            deliveryInRecordAddParam.setAmount(addParam.getAmount().abs());
            deliveryInRecordAddParam.setOperator((String) StpUtil.getLoginId());
            deliveryInRecordAddParam.setProcessCategory(BizProcessCategoryEnums.Process_sys.getValue());
            deliveryInRecordAddParam.setProcessId(BizProcessCategoryEnums.Process_sys.getValue());

            this.addOutRecord(deliveryInRecordAddParam);
        }



    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void addOutRecord(@Valid  DeliveryOutRecordAddParam deliveryRecordAddParam) {
        bizProductService.queryEntity(deliveryRecordAddParam.getProductId());
        if(deliveryRecordAddParam.getAmount().compareTo(BigDecimal.ZERO)<=0){
            throw  new CommonException("出库数量不能小于0");
        }
        DeliveryRecordProcessCategoryEnum.validate(deliveryRecordAddParam.getProcessCategory());
        DeliveryRecord deliveryRecord =  BeanUtil.copyProperties(deliveryRecordAddParam,DeliveryRecord.class);
        deliveryRecord.setCategory(DeliveryRecordCategoryEnum.OUT.getValue());
        this.save(deliveryRecord);
        CommonDataChangeEventCenter.doAddWithData(BizDataTypeEnum.BIZ_WAREHOUSES_DELIVERY_RECORD.getValue(), JSONUtil.createArray().put(JSONUtil.parse(deliveryRecord)));
    }





    @Override
    @Transactional
    public void addBathOutRecord(@Valid  List<DeliveryOutRecordAddParam> deliveryRecordAddParam) {
        bizProductService.validateProductIds(deliveryRecordAddParam.stream().map(DeliveryOutRecordAddParam::getProductId).collect(Collectors.toList()));
        List<DeliveryRecord> records =  deliveryRecordAddParam.stream().map(v->{
            DeliveryRecordProcessCategoryEnum.validate(v.getProcessCategory());
            DeliveryRecord record =    BeanUtil.copyProperties(v,DeliveryRecord.class);
            record.setCategory(DeliveryRecordCategoryEnum.OUT.getValue());
            return record;

        }).collect(Collectors.toList());


        this.saveBatch(records);

        CommonDataChangeEventCenter.doAddWithData(BizDataTypeEnum.BIZ_WAREHOUSES_DELIVERY_RECORD.getValue(), JSONUtil.parseArray(records));
    }

    @Override
    public void addInRecord(@Valid  DeliveryInRecordAddParam deliveryRecordAddParam) {
        bizProductService.queryEntity(deliveryRecordAddParam.getProductId());

        DeliveryRecordProcessCategoryEnum.validate(deliveryRecordAddParam.getProcessCategory());
        DeliveryRecord deliveryRecord =  BeanUtil.copyProperties(deliveryRecordAddParam,DeliveryRecord.class);
        deliveryRecord.setCategory(DeliveryRecordCategoryEnum.IN.getValue());
        this.save(deliveryRecord);
        CommonDataChangeEventCenter.doAddWithData(BizDataTypeEnum.BIZ_WAREHOUSES_DELIVERY_RECORD.getValue(), JSONUtil.createArray().put(JSONUtil.parse(deliveryRecord)));

    }

    @Override
    public void addBathInRecord(List<DeliveryInRecordAddParam> deliveryRecordAddParam) {
        bizProductService.validateProductIds(deliveryRecordAddParam.stream().map(DeliveryInRecordAddParam::getProductId).collect(Collectors.toList()));
        List<DeliveryRecord> records =  deliveryRecordAddParam.stream().map(v->{
            DeliveryRecordProcessCategoryEnum.validate(v.getProcessCategory());
            DeliveryRecord record =    BeanUtil.copyProperties(v,DeliveryRecord.class);
            record.setCategory(DeliveryRecordCategoryEnum.IN.getValue());
            return record;
        }).collect(Collectors.toList());
        this.saveBatch(records);
        CommonDataChangeEventCenter.doAddWithData(BizDataTypeEnum.BIZ_WAREHOUSES_DELIVERY_RECORD.getValue(), JSONUtil.parseArray(records));
    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(DeliveryRecordEditParam deliveryRecordEditParam) {
        DeliveryRecord deliveryRecord = this.queryEntity(deliveryRecordEditParam.getId());
        BeanUtil.copyProperties(deliveryRecordEditParam, deliveryRecord);
        this.updateById(deliveryRecord);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<DeliveryRecordIdParam> deliveryRecordIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(deliveryRecordIdParamList, DeliveryRecordIdParam::getId));
    }

    @Override
    public DeliveryRecord detail(DeliveryRecordIdParam deliveryRecordIdParam) {
        return this.queryEntity(deliveryRecordIdParam.getId());
    }

    @Override
    public DeliveryRecord queryEntity(String id) {
        DeliveryRecord deliveryRecord = this.getById(id);
        if(ObjectUtil.isEmpty(deliveryRecord)) {
            throw new CommonException("仓库出入库记录不存在，id值为：{}", id);
        }
        return deliveryRecord;
    }
}
