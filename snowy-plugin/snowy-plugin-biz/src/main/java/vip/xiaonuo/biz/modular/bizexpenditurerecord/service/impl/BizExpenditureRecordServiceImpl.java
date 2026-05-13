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
package vip.xiaonuo.biz.modular.bizexpenditurerecord.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import cn.hutool.core.collection.CollStreamUtil;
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
import vip.xiaonuo.biz.modular.bizexpenditurerecord.param.*;

import vip.xiaonuo.biz.modular.bizprocess.enums.BizProcessCategoryEnums;
import vip.xiaonuo.biz.modular.org.entity.BizOrg;

import vip.xiaonuo.biz.modular.org.service.BizOrgService;
import vip.xiaonuo.biz.modular.settlementaccount.entity.SettlementAccount;

import vip.xiaonuo.biz.modular.settlementaccount.enums.SettlementCategoryEnum;
import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountQueryParam;
import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountStatementEditParam;

import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountTransferParam;
import vip.xiaonuo.biz.modular.settlementaccount.service.SettlementAccountService;
import vip.xiaonuo.biz.modular.settlementaccount.service.SettlementAccountStatementService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.listener.CommonDataChangeEventCenter;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.entity.BizExpenditureRecord;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.mapper.BizExpenditureRecordMapper;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.service.BizExpenditureRecordService;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 支出记录表Service接口实现类
 *
 * @author 李治磊
 * @date  2024/09/14 09:53
 **/
@Service
@Validated
public class BizExpenditureRecordServiceImpl extends ServiceImpl<BizExpenditureRecordMapper, BizExpenditureRecord> implements BizExpenditureRecordService {

    @Resource
    private SettlementAccountStatementService settlementAccountStatementService;

    @Resource
    @Lazy
    private SettlementAccountService settlementAccountService;

    @Resource
    private BizOrgService bizOrgService;



    @Override
    public Page<BizExpenditureRecord> page(BizExpenditureRecordPageParam bizExpenditureRecordPageParam) {
        QueryWrapper<BizExpenditureRecord> queryWrapper = new QueryWrapper<BizExpenditureRecord>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getObjectId())) {
            queryWrapper.lambda().eq(BizExpenditureRecord::getObjectId, bizExpenditureRecordPageParam.getObjectId());
        }
        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getTargetId())) {
            queryWrapper.lambda().eq(BizExpenditureRecord::getTargetId, bizExpenditureRecordPageParam.getTargetId());
        }
        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getSerialId())) {
            queryWrapper.lambda().eq(BizExpenditureRecord::getSerialId, bizExpenditureRecordPageParam.getSerialId());
        }
        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getProcessId())) {
            queryWrapper.lambda().eq(BizExpenditureRecord::getProcessId, bizExpenditureRecordPageParam.getProcessId());
        }
        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getSettlementCategory())) {
            queryWrapper.lambda().in(BizExpenditureRecord::getSettlementCategory, bizExpenditureRecordPageParam.getSettlementCategory());
        }
        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getPayer())) {
            queryWrapper.lambda().like(BizExpenditureRecord::getPayer, bizExpenditureRecordPageParam.getPayer());
        }
        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getBankName())) {
            queryWrapper.lambda().like(BizExpenditureRecord::getBankName, bizExpenditureRecordPageParam.getBankName());
        }
        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getBankAccount())) {
            queryWrapper.lambda().like(BizExpenditureRecord::getBankAccount, bizExpenditureRecordPageParam.getBankAccount());
        }
        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getRemark())) {
            queryWrapper.lambda().like(BizExpenditureRecord::getRemark, bizExpenditureRecordPageParam.getRemark());
        }
        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getStartPayerTime()) && ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getEndPayerTime())) {
            queryWrapper.lambda().between(BizExpenditureRecord::getPayerTime, bizExpenditureRecordPageParam.getStartPayerTime(), bizExpenditureRecordPageParam.getEndPayerTime());
        }
        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getStartCreateTime()) && ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getEndCreateTime())) {
            queryWrapper.lambda().between(BizExpenditureRecord::getCreateTime, bizExpenditureRecordPageParam.getStartCreateTime(), bizExpenditureRecordPageParam.getEndCreateTime());
        }
        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getAmount())){
            queryWrapper.lambda().like(BizExpenditureRecord::getAmount,bizExpenditureRecordPageParam.getAmount());
        }



        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getAccountName())){
              List<String> accountIds=   settlementAccountService.queryList(new SettlementAccountQueryParam().setName(bizExpenditureRecordPageParam.getAccountName())).stream().map(SettlementAccount::getId)
                    .collect(Collectors.toList());


                if(ObjectUtil.isEmpty(accountIds)){
                    return  CommonPageRequest.defaultPage();
                }

              queryWrapper.lambda().in(BizExpenditureRecord::getTargetId,accountIds);




        }

        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getOrgId())){
            queryWrapper.lambda().in(BizExpenditureRecord::getOrg,bizOrgService
                    .getChildListById(bizOrgService.getAllOrgList(),
                            bizExpenditureRecordPageParam.getOrgId(),true)
                    .stream().map(BizOrg::getId).collect(Collectors.toList()));
        }


        if(ObjectUtil.isAllNotEmpty(bizExpenditureRecordPageParam.getSortField(), bizExpenditureRecordPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizExpenditureRecordPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizExpenditureRecordPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizExpenditureRecordPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizExpenditureRecord::getId);
        }



        //晓燕数据范围

        if(ObjectUtil.isNotEmpty(  StpLoginUserUtil.getLoginUserDataScope())){
                    List<String> settlementList =  settlementAccountService.
                            queryList().stream()
                            .map(SettlementAccount::getId).collect(Collectors.toList());
                    if (ObjectUtil.isNotEmpty(settlementList)){
                        queryWrapper.lambda().in(BizExpenditureRecord::getTargetId,settlementList);
                    }else {
                        queryWrapper.lambda().eq(BizExpenditureRecord::getCreateUser,StpUtil.getLoginId());
                    }
             }else {
                    queryWrapper.lambda().eq(BizExpenditureRecord::getCreateUser,StpUtil.getLoginId());
            }









        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public List<BizExpenditureRecord> list(BizExpenditureRecordPageParam bizExpenditureRecordPageParam) {
        QueryWrapper<BizExpenditureRecord> queryWrapper = new QueryWrapper<BizExpenditureRecord>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getObjectId())) {
            queryWrapper.lambda().eq(BizExpenditureRecord::getObjectId, bizExpenditureRecordPageParam.getObjectId());
        }
        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getTargetId())) {
            queryWrapper.lambda().eq(BizExpenditureRecord::getTargetId, bizExpenditureRecordPageParam.getTargetId());
        }
        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getSerialId())) {
            queryWrapper.lambda().eq(BizExpenditureRecord::getSerialId, bizExpenditureRecordPageParam.getSerialId());
        }
        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getProcessId())) {
            queryWrapper.lambda().eq(BizExpenditureRecord::getProcessId, bizExpenditureRecordPageParam.getProcessId());
        }
        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getSettlementCategory())) {
            queryWrapper.lambda().in(BizExpenditureRecord::getSettlementCategory, bizExpenditureRecordPageParam.getSettlementCategory());
        }
        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getPayer())) {
            queryWrapper.lambda().like(BizExpenditureRecord::getPayer, bizExpenditureRecordPageParam.getPayer());
        }
        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getBankName())) {
            queryWrapper.lambda().like(BizExpenditureRecord::getBankName, bizExpenditureRecordPageParam.getBankName());
        }
        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getBankAccount())) {
            queryWrapper.lambda().like(BizExpenditureRecord::getBankAccount, bizExpenditureRecordPageParam.getBankAccount());
        }
        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getRemark())) {
            queryWrapper.lambda().like(BizExpenditureRecord::getRemark, bizExpenditureRecordPageParam.getRemark());
        }
        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getStartPayerTime()) && ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getEndPayerTime())) {
            queryWrapper.lambda().between(BizExpenditureRecord::getPayerTime, bizExpenditureRecordPageParam.getStartPayerTime(), bizExpenditureRecordPageParam.getEndPayerTime());
        }
        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getStartCreateTime()) && ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getEndCreateTime())) {
            queryWrapper.lambda().between(BizExpenditureRecord::getCreateTime, bizExpenditureRecordPageParam.getStartCreateTime(), bizExpenditureRecordPageParam.getEndCreateTime());
        }
        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getAmount())){
            queryWrapper.lambda().like(BizExpenditureRecord::getAmount,bizExpenditureRecordPageParam.getAmount());
        }

        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getAccountName())){
            List<String> accountIds=   settlementAccountService.queryList(new SettlementAccountQueryParam().setName(bizExpenditureRecordPageParam.getAccountName())).stream().map(SettlementAccount::getId)
                    .collect(Collectors.toList());

            if(ObjectUtil.isEmpty(accountIds)){
                return ListUtil.empty();
            }

            queryWrapper.lambda().in(BizExpenditureRecord::getTargetId,accountIds);

        }

        if(ObjectUtil.isNotEmpty(bizExpenditureRecordPageParam.getOrgId())){
            queryWrapper.lambda().in(BizExpenditureRecord::getOrg,bizOrgService
                    .getChildListById(bizOrgService.getAllOrgList(),
                            bizExpenditureRecordPageParam.getOrgId(),true)
                    .stream().map(BizOrg::getId).collect(Collectors.toList()));
        }


        if(ObjectUtil.isAllNotEmpty(bizExpenditureRecordPageParam.getSortField(), bizExpenditureRecordPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizExpenditureRecordPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizExpenditureRecordPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizExpenditureRecordPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizExpenditureRecord::getId);
        }



        //晓燕数据范围

        if(ObjectUtil.isNotEmpty(  StpLoginUserUtil.getLoginUserDataScope())){
            List<String> settlementList =  settlementAccountService.
                    queryList().stream()
                    .map(SettlementAccount::getId).collect(Collectors.toList());
            if (ObjectUtil.isNotEmpty(settlementList)){
                queryWrapper.lambda().in(BizExpenditureRecord::getTargetId,settlementList);
            }else {
                queryWrapper.lambda().eq(BizExpenditureRecord::getCreateUser,StpUtil.getLoginId());
            }
        }else {
            queryWrapper.lambda().eq(BizExpenditureRecord::getCreateUser,StpUtil.getLoginId());
        }









        return this.list(queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(@Valid  BizExpenditureRecordAddParam bizExpenditureRecordAddParam) {
        //获取结算账户所在组织
        String targetOrg =    settlementAccountService.queryEntity(bizExpenditureRecordAddParam.getTargetId()).getOrg();
        // 检查目标组织是否在父组织列表中
        boolean isOrgInParentList  =     bizOrgService.getParentListById(bizOrgService.getAllOrgList(), bizExpenditureRecordAddParam.getOrg(), true)
                .stream()
                .anyMatch(v -> v.getId().equals(targetOrg));
        if(!isOrgInParentList){
            bizExpenditureRecordAddParam.setOrg(targetOrg);
        }

        BizExpenditureRecord bizExpenditureRecord = BeanUtil.toBean(bizExpenditureRecordAddParam, BizExpenditureRecord.class);




        this.save(bizExpenditureRecord);
        CommonDataChangeEventCenter.doAddWithData(BizDataTypeEnum.BIZ_EXPENDITURE_RECORD.getValue(), JSONUtil.createArray().put(JSONUtil.parse(bizExpenditureRecord)));
    }

    @Override
    public BizExpenditureRecord detail(BizExpenditureRecordIdParam bizExpenditureRecordIdParam) {
        return this.queryEntity(bizExpenditureRecordIdParam.getId());
    }

    @Override
    public BizExpenditureRecord queryEntity(String id) {
        BizExpenditureRecord bizExpenditureRecord = this.getById(id);
        if(ObjectUtil.isEmpty(bizExpenditureRecord)) {
            throw new CommonException("支出记录表不存在，id值为：{}", id);
        }
        return bizExpenditureRecord;
    }

    @Override
    public List<BizExpenditureRecord> queryEntityList(BizExpenditureRecordQueryParam param) {

        QueryWrapper<BizExpenditureRecord> queryWrapper = new QueryWrapper<>();
        if(ObjectUtil.isNotEmpty(param.getObjectId())){
            queryWrapper.lambda().eq(BizExpenditureRecord::getObjectId,param.getObjectId());
        }

        if(ObjectUtil.isNotEmpty(param.getTargetId())){

            queryWrapper.lambda().eq(BizExpenditureRecord::getTargetId,param.getTargetId());
        }

        if(ObjectUtil.isNotEmpty(param.getSettlementCategory())){
            queryWrapper.lambda().eq(BizExpenditureRecord::getSettlementCategory,param.getSettlementCategory());
        }

        if(ObjectUtil.isNotEmpty(param.getPayerStartTime())&& ObjectUtil.isNotEmpty(param.getPayerEndTime())){
            queryWrapper.lambda().between(BizExpenditureRecord::getPayerTime,param.getPayerStartTime(),param.getPayerEndTime());
        }

        if(ObjectUtil.isNotEmpty(param.getObjectIds())){
            queryWrapper.lambda().in(BizExpenditureRecord::getObjectId,param.getObjectIds());
        }

        return this.list(queryWrapper);
    }


    @Override
    public BigDecimal countAmount(BizExpenditureRecordQueryParam param){

        QueryWrapper<BizExpenditureRecord> queryWrapper = new QueryWrapper<>();
        if(ObjectUtil.isNotEmpty(param.getObjectId())){

            queryWrapper.lambda().eq(BizExpenditureRecord::getObjectId,param.getObjectId());

        }
        if(ObjectUtil.isNotEmpty(param.getSettlementCategory())){
            queryWrapper.lambda().eq(BizExpenditureRecord::getSettlementCategory,param.getSettlementCategory());
        }
        queryWrapper.lambda().select(BizExpenditureRecord::getAmount);


        List<BizExpenditureRecord> records = this.list(queryWrapper);


            return   records.stream()
                    .map(BizExpenditureRecord::getAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);



    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void edit(BizExpenditureRecordEditParam param) {

        BizExpenditureRecord record =  queryEntity(param.getId());

        if(ObjectUtil.isNotEmpty(param.getSettlementCategory()) && !record.getSettlementCategory().equals(param.getSettlementCategory())){

            if(record.getSettlementCategory().equals(SettlementCategoryEnum.ReturnAndRefund.getValue())){
                throw  new RuntimeException("退货退款流程不允许更改分类！");
            }

            if(record.getSettlementCategory().equals(SettlementCategoryEnum.GOODS_EXPENDITURE.getValue())){
                throw  new RuntimeException("货物成本不允许更改分类！");
            }

            if(record.getSettlementCategory().equals(SettlementCategoryEnum.repayment.getValue())){
                throw  new RuntimeException("代收款还款不允许更改分类！");
            }

            if(param.getSettlementCategory().equals(SettlementCategoryEnum.CUSTOMER_REBATE.getValue())){
                throw  new RuntimeException("客户回扣不允许更改分类！");
            }

            if(param.getSettlementCategory().equals(SettlementCategoryEnum.ReturnAndRefund.getValue())){
                throw  new RuntimeException("退货退款流程不允许更改分类！");
            }

            if(param.getSettlementCategory().equals(SettlementCategoryEnum.repayment.getValue())){
                throw  new RuntimeException("代收款还款不允许更改分类！");
            }

            if(param.getSettlementCategory().equals(SettlementCategoryEnum.TravelExpenses.getValue())){
                throw  new RuntimeException("出差费用不允许更改分类！");
            }

        }


        if(ObjectUtil.isNotEmpty(record.getObjectId())){
            throw  new RuntimeException("已有关联单号不允许修改分类！");
        }



        BeanUtil.copyProperties(param, record, CopyOptions.create().setIgnoreNullValue(true));
        this.updateById(record);
        SettlementAccountStatementEditParam param1 = new SettlementAccountStatementEditParam();
        param1.setId(record.getSerialId());
        param1.setPayerTime(param.getPayerTime());
        settlementAccountStatementService.edit(param1);



    }

    @Override
    @Transactional
    public void editAccount(BizExpenditureRecordEditAccountParam param) {

        if(param.getCurrentTargetId().equals(param.getTargetId())){
            throw new CommonException("切换账号不能相同！");
        }

        BizExpenditureRecord record =   this.queryEntity(param.getId());

//        if(!record.getProcessId().equals(BizProcessCategoryEnums.Process_sys.getValue())){
//            throw  new CommonException("非系统流程不能更改！");
//        }

        settlementAccountService.transferNotCreatedRecord(
                new SettlementAccountTransferParam()
                .setRevenueAccountId(param.getCurrentTargetId())
                .setExpensesAccountId(param.getTargetId())
                        .setAmount(record.getAmount())
                        .setPayerTime(record.getPayerTime())
        );
        record.setTargetId(param.getTargetId());
        this.updateById(record);


        settlementAccountStatementService
                .edit( new SettlementAccountStatementEditParam().setId(record.getSerialId()).setAccountId(param.getTargetId()));


    }


}
