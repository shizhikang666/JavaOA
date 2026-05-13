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
package vip.xiaonuo.biz.modular.bizcollectionreceipt.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.yulichang.base.MPJBaseServiceImpl;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.bizcollectionreceipt.param.*;
import vip.xiaonuo.biz.modular.bizdebitnote.entity.BizDebitNote;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.entity.BizExpenditureRecord;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.param.BizExpenditureRecordQueryParam;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.service.BizExpenditureRecordService;
import vip.xiaonuo.biz.modular.bizpaymentrecord.entity.BizPaymentRecord;
import vip.xiaonuo.biz.modular.settlementaccount.entity.SettlementAccount;
import vip.xiaonuo.biz.modular.settlementaccount.enums.SettlementCategoryEnum;
import vip.xiaonuo.biz.modular.settlementaccount.enums.SettlementStatusEnum;
import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountCorrectParam;
import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountQueryParam;
import vip.xiaonuo.biz.modular.settlementaccount.service.SettlementAccountService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.bizcollectionreceipt.entity.BizCollectionReceipt;
import vip.xiaonuo.biz.modular.bizcollectionreceipt.mapper.BizCollectionReceiptMapper;
import vip.xiaonuo.biz.modular.bizcollectionreceipt.service.BizCollectionReceiptService;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 代收款单Service接口实现类
 *
 * @author 李治磊
 * @date  2024/10/29 13:50
 **/
@Service
public class BizCollectionReceiptServiceImpl extends MPJBaseServiceImpl<BizCollectionReceiptMapper, BizCollectionReceipt> implements BizCollectionReceiptService {

    @Resource
    BizExpenditureRecordService expenditureRecordService;



    @Resource
    SettlementAccountService service;



    @Override
    public Page<BizCollectionReceipt> page(BizCollectionReceiptPageParam bizCollectionReceiptPageParam) {
        MPJLambdaWrapper<BizCollectionReceipt> queryWrapper = new MPJLambdaWrapper<BizCollectionReceipt>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizCollectionReceiptPageParam.getPlayStatus())) {
            queryWrapper.eq(BizCollectionReceipt::getPlayStatus, bizCollectionReceiptPageParam.getPlayStatus());
        }


        if(ObjectUtil.isNotEmpty(bizCollectionReceiptPageParam.getRemark())){
            queryWrapper.like(BizCollectionReceipt::getRemark, bizCollectionReceiptPageParam.getRemark());
        }
        if(ObjectUtil.isAllNotEmpty(bizCollectionReceiptPageParam.getSortField(), bizCollectionReceiptPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizCollectionReceiptPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizCollectionReceiptPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizCollectionReceiptPageParam.getSortField()));
        } else {
            queryWrapper.orderByAsc(BizCollectionReceipt::getId);
        }

        //验证权限
        List<String> settlementIds = service.queryList(new SettlementAccountQueryParam().setName(bizCollectionReceiptPageParam.getAccountName())).stream().map(SettlementAccount::getId).collect(Collectors.toList());


        if(ObjectUtil.isNotEmpty(settlementIds)){
            queryWrapper.selectAll(BizCollectionReceipt.class)
                    .leftJoin(BizPaymentRecord.class,BizPaymentRecord::getId,
                            BizCollectionReceipt::getPaymentRecordId).in(BizPaymentRecord::getTargetId, settlementIds);
        }else {
            queryWrapper.eq(BizCollectionReceipt::getCreateUser, StpUtil.getLoginId());
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public List<BizCollectionReceipt> queryList(BizCollectionReceiptPageParam bizCollectionReceiptPageParam) {
        MPJLambdaWrapper<BizCollectionReceipt> queryWrapper = new MPJLambdaWrapper<BizCollectionReceipt>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizCollectionReceiptPageParam.getPlayStatus())) {
            queryWrapper.eq(BizCollectionReceipt::getPlayStatus, bizCollectionReceiptPageParam.getPlayStatus());
        }
        if(ObjectUtil.isNotEmpty(bizCollectionReceiptPageParam.getRemark())){
            queryWrapper.like(BizCollectionReceipt::getRemark, bizCollectionReceiptPageParam.getRemark());
        }

        if(ObjectUtil.isAllNotEmpty(bizCollectionReceiptPageParam.getSortField(), bizCollectionReceiptPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizCollectionReceiptPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizCollectionReceiptPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizCollectionReceiptPageParam.getSortField()));
        } else {
            queryWrapper.orderByAsc(BizCollectionReceipt::getId);
        }

        List<String> settlementIds = service.queryList(
                new SettlementAccountQueryParam().setName(bizCollectionReceiptPageParam.getAccountName())
        ).stream().map(SettlementAccount::getId).collect(Collectors.toList());
        if(ObjectUtil.isNotEmpty(settlementIds)){
            queryWrapper.selectAll(BizCollectionReceipt.class)
                    .leftJoin(BizPaymentRecord.class,BizPaymentRecord::getId,
                            BizCollectionReceipt::getPaymentRecordId).in(BizPaymentRecord::getTargetId, settlementIds);
        }else {
            queryWrapper.eq(BizCollectionReceipt::getCreateUser, StpUtil.getLoginId());
        }
      return   this.list(queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(@Valid  BizCollectionReceiptAddParam bizCollectionReceiptAddParam) {
        BizCollectionReceipt bizCollectionReceipt = BeanUtil.toBean(bizCollectionReceiptAddParam, BizCollectionReceipt.class);
        bizCollectionReceipt.setPlayStatus(SettlementStatusEnum.Unsettled.getValue());
        this.save(bizCollectionReceipt);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizCollectionReceiptEditParam bizCollectionReceiptEditParam) {
        BizCollectionReceipt bizCollectionReceipt = this.queryEntity(bizCollectionReceiptEditParam.getId());
        BeanUtil.copyProperties(bizCollectionReceiptEditParam, bizCollectionReceipt);
        this.updateById(bizCollectionReceipt);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizCollectionReceiptIdParam> bizCollectionReceiptIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizCollectionReceiptIdParamList, BizCollectionReceiptIdParam::getId));
    }

    @Override
    public BizCollectionReceipt detail(BizCollectionReceiptIdParam bizCollectionReceiptIdParam) {
        return this.queryEntity(bizCollectionReceiptIdParam.getId());
    }

    @Override
    public BizCollectionReceipt queryEntity(String id) {
        BizCollectionReceipt bizCollectionReceipt = this.getById(id);
        if(ObjectUtil.isEmpty(bizCollectionReceipt)) {
            throw new CommonException("代收款单不存在，id值为：{}", id);
        }
        return bizCollectionReceipt;
    }

    @Override
    @Transactional
    public void markSettlement(String id) {
       BizCollectionReceipt collectionReceipt = this.queryEntity(id);
       collectionReceipt.setPlayStatus(SettlementStatusEnum.AlreadySettled.getValue());
        this.updateById(collectionReceipt);
    }

    @Override
    @Transactional
    public  void  correctAmount(String id){
        BizCollectionReceipt collectionReceipt = this.queryEntity(id);
        BizExpenditureRecordQueryParam param =new BizExpenditureRecordQueryParam();
        param.setObjectId(id);
        BigDecimal decimal = expenditureRecordService.countAmount(param);
        collectionReceipt.setSettlementAmount(decimal);
        if(decimal.compareTo(collectionReceipt.getAmount())==0){
                collectionReceipt.setPlayStatus(SettlementStatusEnum.AlreadySettled.getValue());
        }else if (decimal.compareTo(collectionReceipt.getAmount())>0){

                throw new CommonException("支出金额已超出代收款总金额");

        }
        this.updateById(collectionReceipt);

    }

    @Override
    public void batchExpenditure(BizCollectionReceiptBatchExpenditure param) {
        param.getItems().forEach(v->{
                SettlementAccountCorrectParam settlementAccountCorrectParam = new SettlementAccountCorrectParam();
                settlementAccountCorrectParam.setAmount(v.getAmount());
                settlementAccountCorrectParam.setPayer(param.getPayer());
                settlementAccountCorrectParam.setSettlementCategory(SettlementCategoryEnum.repayment.getValue());
                settlementAccountCorrectParam.setObjectId(v.getId());
                settlementAccountCorrectParam.setPayerTime(param.getPayerTime());
                settlementAccountCorrectParam.setRemark(param.getRemark());
                settlementAccountCorrectParam.setTargetId(param.getAccountId());
                service.SettlementAccountCorrectExpenses(settlementAccountCorrectParam);
        });
    }


}
