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
package vip.xiaonuo.biz.modular.bizdebitnote.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.ListUtil;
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
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.modular.bizcollectionreceipt.entity.BizCollectionReceipt;
import vip.xiaonuo.biz.modular.bizdebitnote.param.*;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.entity.BizExpenditureRecord;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.param.BizExpenditureRecordQueryParam;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.service.BizExpenditureRecordService;
import vip.xiaonuo.biz.modular.bizpaymentrecord.entity.BizPaymentRecord;
import vip.xiaonuo.biz.modular.bizpaymentrecord.param.BizPaymentRecordQueryParam;
import vip.xiaonuo.biz.modular.bizpaymentrecord.service.BizPaymentRecordService;
import vip.xiaonuo.biz.modular.saleproject.entity.BizSaleProject;
import vip.xiaonuo.biz.modular.saleprojectinvoicing.entity.BizSaleProjectInvoicing;
import vip.xiaonuo.biz.modular.settlementaccount.entity.SettlementAccount;
import vip.xiaonuo.biz.modular.settlementaccount.enums.SettlementCategoryEnum;
import vip.xiaonuo.biz.modular.settlementaccount.enums.SettlementStatusEnum;
import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountCorrectParam;
import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountQueryParam;
import vip.xiaonuo.biz.modular.settlementaccount.service.SettlementAccountService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.bizdebitnote.entity.BizDebitNote;
import vip.xiaonuo.biz.modular.bizdebitnote.mapper.BizDebitNoteMapper;
import vip.xiaonuo.biz.modular.bizdebitnote.service.BizDebitNoteService;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 借款/代付单Service接口实现类
 *
 * @author 李治磊
 * @date  2024/10/29 16:29
 **/
@Service
public class BizDebitNoteServiceImpl extends MPJBaseServiceImpl<BizDebitNoteMapper, BizDebitNote> implements BizDebitNoteService {

    @Resource
    BizPaymentRecordService bizPaymentRecordService;

    @Resource
    SettlementAccountService settlementAccountService;


    @Resource
    BizExpenditureRecordService bizExpenditureRecordService;

    @Override
    public Page<BizDebitNote> page(BizDebitNotePageParam bizDebitNotePageParam) {
        MPJLambdaWrapper<BizDebitNote> queryWrapper = new MPJLambdaWrapper<BizDebitNote>();
        queryWrapper.checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizDebitNotePageParam.getPlayStatus())) {
            queryWrapper.eq(BizDebitNote::getPlayStatus, bizDebitNotePageParam.getPlayStatus());
        }
        if(ObjectUtil.isNotEmpty(bizDebitNotePageParam.getStartCreateTime()) && ObjectUtil.isNotEmpty(bizDebitNotePageParam.getEndCreateTime())) {
            queryWrapper.between(BizDebitNote::getCreateTime, bizDebitNotePageParam.getStartCreateTime(), bizDebitNotePageParam.getEndCreateTime());
        }

        if(ObjectUtil.isNotEmpty(bizDebitNotePageParam.getRemark())){
            queryWrapper.like(BizDebitNote::getRemark, bizDebitNotePageParam.getRemark());
        }

        if(ObjectUtil.isAllNotEmpty(bizDebitNotePageParam.getSortField(), bizDebitNotePageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizDebitNotePageParam.getSortOrder());
            queryWrapper.orderBy(true, bizDebitNotePageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizDebitNotePageParam.getSortField()));
        } else {
            queryWrapper.orderByAsc(BizDebitNote::getId);
        }

        if(ObjectUtil.isNotEmpty(bizDebitNotePageParam.getAccountName())||ObjectUtil.isNotEmpty(bizDebitNotePageParam.getCategory())){
          queryWrapper.selectAll(BizDebitNote.class).leftJoin(BizExpenditureRecord.class, BizExpenditureRecord::getId, BizDebitNote::getExpenditureRecordId);

          if(ObjectUtil.isNotEmpty(bizDebitNotePageParam.getAccountName())){
              List<String> accountList =   settlementAccountService
                      .queryList(new SettlementAccountQueryParam().setName(bizDebitNotePageParam.getAccountName()))
                      .stream().map(SettlementAccount::getId).collect(Collectors.toList());
              if(ObjectUtil.isEmpty(accountList)){
                  return  CommonPageRequest.defaultPage();
              }
              queryWrapper.in(BizExpenditureRecord::getTargetId, accountList);
          }

          if(ObjectUtil.isNotEmpty(bizDebitNotePageParam.getCategory())){

              queryWrapper.eq(BizExpenditureRecord::getSettlementCategory,bizDebitNotePageParam.getCategory());

          }


        }







        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)){
            queryWrapper.in(BizDebitNote::getOrg,loginUserDataScope);

        }else {
            queryWrapper.eq(BizDebitNote::getCreateUser,StpUtil.getLoginId());
        }

        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public List<BizDebitNote> queryList(BizDebitNotePageParam bizDebitNotePageParam) {

        MPJLambdaWrapper<BizDebitNote> queryWrapper = new MPJLambdaWrapper<BizDebitNote>();

        queryWrapper.checkSqlInjection();

        if(ObjectUtil.isNotEmpty(bizDebitNotePageParam.getAccountName())||ObjectUtil.isNotEmpty(bizDebitNotePageParam.getCategory())){
            queryWrapper.selectAll(BizDebitNote.class).leftJoin(BizExpenditureRecord.class, BizExpenditureRecord::getId, BizDebitNote::getExpenditureRecordId);
            if(ObjectUtil.isNotEmpty(bizDebitNotePageParam.getAccountName())){
                List<String> accountList =   settlementAccountService
                        .queryList(new SettlementAccountQueryParam().setName(bizDebitNotePageParam.getAccountName()))
                        .stream().map(SettlementAccount::getId).collect(Collectors.toList());
                if(ObjectUtil.isEmpty(accountList)){
                    return ListUtil.empty();
                }
                queryWrapper.in(BizExpenditureRecord::getTargetId, accountList);
            }
            if(ObjectUtil.isNotEmpty(bizDebitNotePageParam.getCategory())){
                queryWrapper.eq(BizExpenditureRecord::getSettlementCategory,bizDebitNotePageParam.getCategory());
            }


        }
        if(ObjectUtil.isNotEmpty(bizDebitNotePageParam.getPlayStatus())) {
            queryWrapper.eq(BizDebitNote::getPlayStatus, bizDebitNotePageParam.getPlayStatus());
        }
        if(ObjectUtil.isNotEmpty(bizDebitNotePageParam.getStartCreateTime()) && ObjectUtil.isNotEmpty(bizDebitNotePageParam.getEndCreateTime())) {
            queryWrapper.between(BizDebitNote::getCreateTime, bizDebitNotePageParam.getStartCreateTime(), bizDebitNotePageParam.getEndCreateTime());
        }

        if(ObjectUtil.isNotEmpty(bizDebitNotePageParam.getRemark())){
            queryWrapper.like(BizDebitNote::getRemark, bizDebitNotePageParam.getRemark());
        }

        if(ObjectUtil.isAllNotEmpty(bizDebitNotePageParam.getSortField(), bizDebitNotePageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizDebitNotePageParam.getSortOrder());
            queryWrapper.orderBy(true, bizDebitNotePageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizDebitNotePageParam.getSortField()));
        } else {
            queryWrapper.orderByAsc(BizDebitNote::getId);
        }
        //效验数据范围
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)){
            queryWrapper.in(BizDebitNote::getOrg,loginUserDataScope);

        }else {
            queryWrapper.eq(BizDebitNote::getCreateUser,StpUtil.getLoginId());
        }

        return this.list(queryWrapper);
    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(@Valid  BizDebitNoteAddParam bizDebitNoteAddParam) {
        BizDebitNote bizDebitNote = BeanUtil.toBean(bizDebitNoteAddParam, BizDebitNote.class);
        bizDebitNote.setPlayStatus(SettlementStatusEnum.Unsettled.getValue());
        String org = settlementAccountService.queryEntity(bizExpenditureRecordService
                .queryEntity(bizDebitNoteAddParam.getExpenditureRecordId())
                .getTargetId()).getOrg();
        bizDebitNote.setOrg(org);
        this.save(bizDebitNote);
    }

    @Override
    @Transactional
    public void add(BizDebitNoteHistoryAddParam bizDebitNoteAddParam) {
        BizDebitNote bizDebitNote = BeanUtil.toBean(bizDebitNoteAddParam, BizDebitNote.class);
        String org =    settlementAccountService.queryEntity( bizDebitNoteAddParam.getAccountId()).getOrg();
        bizDebitNote.setOrg(org);
        bizDebitNote.setPlayStatus(SettlementStatusEnum.Unsettled.getValue());
        this.save(bizDebitNote);
        correctAmount(bizDebitNote.getId());


    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizDebitNoteEditParam bizDebitNoteEditParam) {
        BizDebitNote bizDebitNote = this.queryEntity(bizDebitNoteEditParam.getId());
        BeanUtil.copyProperties(bizDebitNoteEditParam, bizDebitNote);
        this.updateById(bizDebitNote);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizDebitNoteIdParam> bizDebitNoteIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizDebitNoteIdParamList, BizDebitNoteIdParam::getId));
    }

    @Override
    public BizDebitNote detail(BizDebitNoteIdParam bizDebitNoteIdParam) {
        return this.queryEntity(bizDebitNoteIdParam.getId());
    }

    @Override
    public BizDebitNote queryEntity(String id) {
        BizDebitNote bizDebitNote = this.getById(id);
        if(ObjectUtil.isEmpty(bizDebitNote)) {
            throw new CommonException("借款/代付单不存在，id值为：{}", id);
        }
        return bizDebitNote;
    }

    @Override
    @Transactional
    public void markSettlement(String id) {
           BizDebitNote debitNote = this.queryEntity(id);
           debitNote.setPlayStatus(SettlementStatusEnum.AlreadySettled.getValue());
          this.updateById(debitNote);
    }

    @Override
    @Transactional
    public void correctAmount(String id) {
        BizDebitNote debitNote = this.queryEntity(id);
        BizPaymentRecordQueryParam param =new BizPaymentRecordQueryParam();
        param.setObjectId(id);
        BigDecimal decimal = bizPaymentRecordService.countAmount(param).add(debitNote.getHistoryAmount());
        debitNote.setSettlementAmount(decimal);
        if(decimal.compareTo(debitNote.getAmount())==0){
            debitNote.setPlayStatus(SettlementStatusEnum.AlreadySettled.getValue());
        }else if (decimal.compareTo(debitNote.getAmount())>0){
            throw new CommonException("收款金额已超借款代付总金额,单号{} 金额{}",debitNote.getId(),debitNote.getAmount());
        }
        this.updateById(debitNote);





    }

    @Override
    @Transactional
    public void batchRepayment(BizDebitNoteBatchRepaymentParam param) {
        param.getItems().forEach(v->{
            SettlementAccountCorrectParam settlementAccountCorrectParam = new SettlementAccountCorrectParam();
            settlementAccountCorrectParam.setAmount(v.getAmount());
            settlementAccountCorrectParam.setPayer(param.getPayer());
            settlementAccountCorrectParam.setSettlementCategory(SettlementCategoryEnum.LoanRepayment.getValue());
            settlementAccountCorrectParam.setObjectId(v.getId());
            settlementAccountCorrectParam.setPayerTime(param.getPayerTime());
            settlementAccountCorrectParam.setRemark(param.getRemark());
            settlementAccountCorrectParam.setTargetId(param.getAccountId());
            settlementAccountService.SettlementAccountCorrectIncome(settlementAccountCorrectParam);
        });

    }


}
