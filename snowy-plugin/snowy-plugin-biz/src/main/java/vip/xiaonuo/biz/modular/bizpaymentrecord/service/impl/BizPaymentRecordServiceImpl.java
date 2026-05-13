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
package vip.xiaonuo.biz.modular.bizpaymentrecord.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.core.enums.BizDataTypeEnum;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.entity.BizExpenditureRecord;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.param.BizExpenditureRecordQueryParam;
import vip.xiaonuo.biz.modular.bizpaymentrecord.param.*;
import vip.xiaonuo.biz.modular.bizprocess.enums.BizProcessCategoryEnums;
import vip.xiaonuo.biz.modular.org.entity.BizOrg;
import vip.xiaonuo.biz.modular.org.service.BizOrgService;
import vip.xiaonuo.biz.modular.settlementaccount.entity.SettlementAccount;
import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountQueryParam;
import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountStatementEditParam;
import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountTransferParam;
import vip.xiaonuo.biz.modular.settlementaccount.service.SettlementAccountService;
import vip.xiaonuo.biz.modular.settlementaccount.service.SettlementAccountStatementService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.listener.CommonDataChangeEventCenter;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.bizpaymentrecord.entity.BizPaymentRecord;
import vip.xiaonuo.biz.modular.bizpaymentrecord.mapper.BizPaymentRecordMapper;
import vip.xiaonuo.biz.modular.bizpaymentrecord.service.BizPaymentRecordService;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 收入记录表Service接口实现类
 *
 * @author 李治磊
 * @date  2024/09/12 13:41
 **/
@Service
@Validated
public class BizPaymentRecordServiceImpl extends ServiceImpl<BizPaymentRecordMapper, BizPaymentRecord> implements BizPaymentRecordService {


    @Resource
    SettlementAccountStatementService settlementAccountStatementService;

    @Resource
    @Lazy
    SettlementAccountService settlementAccountService;


    @Resource
    BizOrgService bizOrgService;

    @Override
    @Transactional
    public void editAccount(BizPaymentRecordEditAccountParam param) {
        BizPaymentRecord record =   this.queryEntity(param.getId());

        if(param.getCurrentTargetId().equals(param.getTargetId())){
            throw new CommonException("切换账号不能相同！");
        }
//
//        if(!record.getProcessId().equals(BizProcessCategoryEnums.Process_sys.getValue())){
//            throw  new CommonException("非系统流程不能更改！");
//        }
        SettlementAccount account =  settlementAccountService.queryEntity(param.getTargetId());
        settlementAccountService.transferNotCreatedRecord(new SettlementAccountTransferParam()
                .setExpensesAccountId(param.getCurrentTargetId())
                .setRevenueAccountId(param.getTargetId())
                .setAmount(record.getAmount())
                .setPayerTime(record.getPayerTime())

        );
        record.setTargetId(param.getTargetId());
        record.setOrg(account.getOrg());
        this.updateById(record);
        settlementAccountStatementService.edit( new SettlementAccountStatementEditParam().setId(record.getSerialId()).setAccountId(param.getTargetId()));
    }

    @Override
    public Page<BizPaymentRecord> page(BizPaymentRecordPageParam bizPaymentRecordPageParam) {
        QueryWrapper<BizPaymentRecord> queryWrapper = new QueryWrapper<BizPaymentRecord>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizPaymentRecordPageParam.getObjectId())) {
            queryWrapper.lambda().eq(BizPaymentRecord::getObjectId, bizPaymentRecordPageParam.getObjectId());
        }

        if(ObjectUtil.isNotEmpty(bizPaymentRecordPageParam.getAmount())){
            queryWrapper.lambda().eq(BizPaymentRecord::getAmount,bizPaymentRecordPageParam.getAmount());

        }

        if(ObjectUtil.isNotEmpty(bizPaymentRecordPageParam.getTargetId())) {
            queryWrapper.lambda().eq(BizPaymentRecord::getTargetId, bizPaymentRecordPageParam.getTargetId());
        }
        if(ObjectUtil.isNotEmpty(bizPaymentRecordPageParam.getSerialId())) {
            queryWrapper.lambda().eq(BizPaymentRecord::getSerialId, bizPaymentRecordPageParam.getSerialId());
        }
        if(ObjectUtil.isNotEmpty(bizPaymentRecordPageParam.getProcessId())) {
            queryWrapper.lambda().eq(BizPaymentRecord::getProcessId, bizPaymentRecordPageParam.getProcessId());
        }
        if(ObjectUtil.isNotEmpty(bizPaymentRecordPageParam.getSettlementCategory())) {

            // 构建 IN 条件（精确匹配）
            queryWrapper.lambda()
                    .and(wrapper -> {
                        // 精确匹配所有传入的类别
                        wrapper.in(BizPaymentRecord::getSettlementCategory, bizPaymentRecordPageParam.getSettlementCategory());
                        // 加上所有类别的 LIKE 匹配
                        bizPaymentRecordPageParam.getSettlementCategory().forEach(category ->
                                wrapper.or().likeRight(BizPaymentRecord::getSettlementCategory, category + "%")
                        );


                    });

//
        }
        if(ObjectUtil.isNotEmpty(bizPaymentRecordPageParam.getStartPayerTime()) && ObjectUtil.isNotEmpty(bizPaymentRecordPageParam.getEndPayerTime())) {
            queryWrapper.lambda().between(BizPaymentRecord::getPayerTime, bizPaymentRecordPageParam.getStartPayerTime(), bizPaymentRecordPageParam.getEndPayerTime());
        }
        if(ObjectUtil.isNotEmpty(bizPaymentRecordPageParam.getStartCreateTime()) && ObjectUtil.isNotEmpty(bizPaymentRecordPageParam.getEndCreateTime())) {
            queryWrapper.lambda().between(BizPaymentRecord::getCreateTime, bizPaymentRecordPageParam.getStartCreateTime(), bizPaymentRecordPageParam.getEndCreateTime());
        }
        if(ObjectUtil.isAllNotEmpty(bizPaymentRecordPageParam.getSortField(), bizPaymentRecordPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizPaymentRecordPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizPaymentRecordPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizPaymentRecordPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizPaymentRecord::getId);
        }



        if(ObjectUtil.isNotEmpty(bizPaymentRecordPageParam.getAccountName())){
            List<String> accountIds=   settlementAccountService.queryList(new SettlementAccountQueryParam().setName(bizPaymentRecordPageParam.getAccountName())).stream().map(SettlementAccount::getId)
             .collect(Collectors.toList());
            if(ObjectUtil.isEmpty(accountIds)){
                return  CommonPageRequest.defaultPage();
            }

            queryWrapper.lambda().in(BizPaymentRecord::getTargetId,accountIds);

        }

        if(ObjectUtil.isNotEmpty(bizPaymentRecordPageParam.getOrgId())){
            queryWrapper.lambda().in(BizPaymentRecord::getOrg,bizOrgService
                    .getChildListById(bizOrgService.getAllOrgList(), bizPaymentRecordPageParam.getOrgId(),true)
                    .stream().map(BizOrg::getId).collect(Collectors.toList()));
        }



        //晓燕数据范围
        if(ObjectUtil.isNotEmpty(  StpLoginUserUtil.getLoginUserDataScope())){
            List<String> settlementList =  settlementAccountService.
                    queryList().stream()
                    .map(SettlementAccount::getId).collect(Collectors.toList());
            if (ObjectUtil.isNotEmpty(settlementList)){
                queryWrapper.lambda().in(BizPaymentRecord::getTargetId,settlementList);
            }else {
                queryWrapper.lambda().eq(BizPaymentRecord::getCreateUser, StpUtil.getLoginId());
            }
        }else {
            queryWrapper.lambda().eq(BizPaymentRecord::getCreateUser,StpUtil.getLoginId());
        }

        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public List<BizPaymentRecord> list(BizPaymentRecordPageParam bizPaymentRecordPageParam) {
        QueryWrapper<BizPaymentRecord> queryWrapper = new QueryWrapper<BizPaymentRecord>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizPaymentRecordPageParam.getObjectId())) {
            queryWrapper.lambda().eq(BizPaymentRecord::getObjectId, bizPaymentRecordPageParam.getObjectId());
        }

        if(ObjectUtil.isNotEmpty(bizPaymentRecordPageParam.getAmount())){
            queryWrapper.lambda().eq(BizPaymentRecord::getAmount,bizPaymentRecordPageParam.getAmount());

        }

        if(ObjectUtil.isNotEmpty(bizPaymentRecordPageParam.getTargetId())) {
            queryWrapper.lambda().eq(BizPaymentRecord::getTargetId, bizPaymentRecordPageParam.getTargetId());
        }
        if(ObjectUtil.isNotEmpty(bizPaymentRecordPageParam.getSerialId())) {
            queryWrapper.lambda().eq(BizPaymentRecord::getSerialId, bizPaymentRecordPageParam.getSerialId());
        }
        if(ObjectUtil.isNotEmpty(bizPaymentRecordPageParam.getProcessId())) {
            queryWrapper.lambda().eq(BizPaymentRecord::getProcessId, bizPaymentRecordPageParam.getProcessId());
        }
        if(ObjectUtil.isNotEmpty(bizPaymentRecordPageParam.getSettlementCategory())) {
            queryWrapper.lambda().in(BizPaymentRecord::getSettlementCategory,bizPaymentRecordPageParam.getSettlementCategory());
        }
        if(ObjectUtil.isNotEmpty(bizPaymentRecordPageParam.getStartPayerTime()) && ObjectUtil.isNotEmpty(bizPaymentRecordPageParam.getEndPayerTime())) {
            queryWrapper.lambda().between(BizPaymentRecord::getPayerTime, bizPaymentRecordPageParam.getStartPayerTime(), bizPaymentRecordPageParam.getEndPayerTime());
        }
        if(ObjectUtil.isNotEmpty(bizPaymentRecordPageParam.getStartCreateTime()) && ObjectUtil.isNotEmpty(bizPaymentRecordPageParam.getEndCreateTime())) {
            queryWrapper.lambda().between(BizPaymentRecord::getCreateTime, bizPaymentRecordPageParam.getStartCreateTime(), bizPaymentRecordPageParam.getEndCreateTime());
        }
        if(ObjectUtil.isAllNotEmpty(bizPaymentRecordPageParam.getSortField(), bizPaymentRecordPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizPaymentRecordPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizPaymentRecordPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizPaymentRecordPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizPaymentRecord::getId);
        }



        if(ObjectUtil.isNotEmpty(bizPaymentRecordPageParam.getAccountName())){
            List<String> accountIds=   settlementAccountService.queryList(new SettlementAccountQueryParam().setName(bizPaymentRecordPageParam.getAccountName())).stream().map(SettlementAccount::getId)
                    .collect(Collectors.toList());
            if(ObjectUtil.isEmpty(accountIds)){
                return ListUtil.empty();
            }

            queryWrapper.lambda().in(BizPaymentRecord::getTargetId,accountIds);

        }

        if(ObjectUtil.isNotEmpty(bizPaymentRecordPageParam.getOrgId())){
            queryWrapper.lambda().in(BizPaymentRecord::getOrg,bizOrgService
                    .getChildListById(bizOrgService.getAllOrgList(), bizPaymentRecordPageParam.getOrgId(),true)
                    .stream().map(BizOrg::getId).collect(Collectors.toList()));
        }



        //晓燕数据范围
        if(ObjectUtil.isNotEmpty(  StpLoginUserUtil.getLoginUserDataScope())){
            List<String> settlementList =  settlementAccountService.
                    queryList().stream()
                    .map(SettlementAccount::getId).collect(Collectors.toList());
            if (ObjectUtil.isNotEmpty(settlementList)){
                queryWrapper.lambda().in(BizPaymentRecord::getTargetId,settlementList);
            }else {
                queryWrapper.lambda().eq(BizPaymentRecord::getCreateUser, StpUtil.getLoginId());
            }
        }else {
            queryWrapper.lambda().eq(BizPaymentRecord::getCreateUser,StpUtil.getLoginId());
        }

        return this.list( queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(@Valid  BizPaymentRecordAddParam bizPaymentRecordAddParam) {

        String targetOrg =    settlementAccountService.queryEntity(bizPaymentRecordAddParam.getTargetId()).getOrg();
        // 检查目标组织是否在父组织列表中
        boolean isOrgInParentList  =     bizOrgService.getParentListById(bizOrgService.getAllOrgList(),
                        bizPaymentRecordAddParam.getOrg(), true)
                .stream()
                .anyMatch(v -> v.getId().equals(targetOrg));

        if(!isOrgInParentList){
            bizPaymentRecordAddParam.setOrg(targetOrg);
        }



        BizPaymentRecord bizPaymentRecord = BeanUtil.toBean(bizPaymentRecordAddParam, BizPaymentRecord.class);
        this.save(bizPaymentRecord);
        CommonDataChangeEventCenter.doAddWithData(BizDataTypeEnum.BIZ_PAYMENT_RECORD.getValue(), JSONUtil.createArray().put(bizPaymentRecord));


    }


    @Override
    public BizPaymentRecord detail(BizPaymentRecordIdParam bizPaymentRecordIdParam) {
        return this.queryEntity(bizPaymentRecordIdParam.getId());
    }

    @Override
    public List<BizPaymentRecord> queryListByObjectIdAndCategory(String objectId, String category) {
        QueryWrapper<BizPaymentRecord> queryWrapper = new QueryWrapper<BizPaymentRecord>();
        queryWrapper.lambda().eq(BizPaymentRecord::getSettlementCategory,category).eq(BizPaymentRecord::getObjectId,objectId);
        return this.list(queryWrapper);

    }

    @Override
    public BigDecimal countAmount(BizPaymentRecordQueryParam param) {

        QueryWrapper<BizPaymentRecord> queryWrapper = new QueryWrapper<>();
        if(ObjectUtil.isNotEmpty(param.getObjectId())){
            queryWrapper.lambda().eq(BizPaymentRecord::getObjectId,param.getObjectId());
        }
        if(ObjectUtil.isNotEmpty(param.getSettlementCategory())){
            queryWrapper.lambda().eq(BizPaymentRecord::getSettlementCategory,param.getSettlementCategory());
        }
        queryWrapper.lambda().select(BizPaymentRecord::getAmount);
        List<BizPaymentRecord> records = this.list(queryWrapper);
        return   records.stream()
                .map(BizPaymentRecord::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);


    }

    @Override
    public BizPaymentRecord queryEntity(String id) {
        BizPaymentRecord bizPaymentRecord = this.getById(id);
        if(ObjectUtil.isEmpty(bizPaymentRecord)) {
            throw new CommonException("收入记录表不存在，id值为：{}", id);
        }
        return bizPaymentRecord;
    }




    @Override
    public List<BizPaymentRecord> queryList(BizPaymentRecordQueryParam param) {
        QueryWrapper<BizPaymentRecord> queryWrapper = new QueryWrapper<>();
        if(ObjectUtil.isNotEmpty(param.getObjectId())){
            queryWrapper.lambda().eq(BizPaymentRecord::getObjectId,param.getObjectId());
        }
        if(ObjectUtil.isNotEmpty(param.getObjectIds())){
            queryWrapper.lambda().in(BizPaymentRecord::getObjectId,param.getObjectIds());
        }


        if(ObjectUtil.isNotEmpty(param.getTargetId())){
            queryWrapper.lambda().eq(BizPaymentRecord::getTargetId,param.getTargetId());
        }

        if(ObjectUtil.isNotEmpty(param.getSettlementCategory())){
            queryWrapper.lambda().eq(BizPaymentRecord::getSettlementCategory,param.getSettlementCategory());
        }



        if(ObjectUtil.isNotEmpty(param.getPayerStartTime())&&ObjectUtil.isNotEmpty(param.getPayerEndTime())){
            queryWrapper.lambda().between(BizPaymentRecord::getPayerTime,param.getPayerStartTime(),param.getPayerEndTime());
        }


        return this.list(queryWrapper);
    }



    @Override
    @Transactional(rollbackFor = Exception.class)
    public void edit(BizPaymentRecordEditParam param) {
      BizPaymentRecord paymentRecord =  queryEntity(param.getId());
      BeanUtil.copyProperties(param, paymentRecord);
      this.updateById(paymentRecord);
      SettlementAccountStatementEditParam param1 = new SettlementAccountStatementEditParam();
      param1.setId(paymentRecord.getSerialId());
      param1.setPayerTime(param.getPayerTime());
      settlementAccountStatementService.edit(param1);




    }
}
