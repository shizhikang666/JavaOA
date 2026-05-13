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
package vip.xiaonuo.biz.modular.settlementaccount.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.param.BizExpenditureRecordAddParam;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.param.BizExpenditureRecordQueryParam;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.service.BizExpenditureRecordService;
import vip.xiaonuo.biz.modular.bizpaymentrecord.param.BizPaymentRecordAddParam;
import vip.xiaonuo.biz.modular.bizpaymentrecord.param.BizPaymentRecordQueryParam;
import vip.xiaonuo.biz.modular.bizpaymentrecord.service.BizPaymentRecordService;
import vip.xiaonuo.biz.modular.bizprocess.enums.BizProcessCategoryEnums;
import vip.xiaonuo.biz.modular.org.service.BizOrgService;
import vip.xiaonuo.biz.modular.saleproject.entity.BizSaleProject;
import vip.xiaonuo.biz.modular.settlementaccount.entity.SettlementAccountStatement;
import vip.xiaonuo.biz.modular.settlementaccount.enums.SettlementCategoryEnum;
import vip.xiaonuo.biz.modular.settlementaccount.enums.SettlementTypeEnum;
import vip.xiaonuo.biz.modular.settlementaccount.enums.SettlementAccountEnum;
import vip.xiaonuo.biz.modular.settlementaccount.param.*;
import vip.xiaonuo.biz.modular.settlementaccount.service.SettlementAccountStatementService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.settlementaccount.entity.SettlementAccount;
import vip.xiaonuo.biz.modular.settlementaccount.mapper.SettlementAccountMapper;
import vip.xiaonuo.biz.modular.settlementaccount.service.SettlementAccountService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

/**
 * 结算账户表Service接口实现类
 *
 * @author 系统
 * @date  2024/07/10 09:12
 **/
@Service
@Validated
public class SettlementAccountServiceImpl extends ServiceImpl<SettlementAccountMapper, SettlementAccount> implements SettlementAccountService {


    @Resource
    SettlementAccountStatementService settlementAccountStatementService;


    @Resource
    private BizExpenditureRecordService bizExpenditureRecordService;

    @Resource
    private BizPaymentRecordService bizPaymentRecordService;




    @Override
    public Page<SettlementAccount> page(SettlementAccountPageParam settlementAccountPageParam) {
        QueryWrapper<SettlementAccount> queryWrapper = new QueryWrapper<SettlementAccount>().checkSqlInjection();

        if(ObjectUtil.isNotEmpty(settlementAccountPageParam.getOrgId())){
            queryWrapper.lambda().eq(SettlementAccount::getOrg,settlementAccountPageParam.getOrgId());
        }


        if(ObjectUtil.isNotEmpty(settlementAccountPageParam.getAccountName())) {
            queryWrapper.lambda().like(SettlementAccount::getAccountName, settlementAccountPageParam.getAccountName());
        }
        if(ObjectUtil.isNotEmpty(settlementAccountPageParam.getAccountNumber())) {
            queryWrapper.lambda().like(SettlementAccount::getAccountNumber, settlementAccountPageParam.getAccountNumber());
        }
        if(ObjectUtil.isNotEmpty(settlementAccountPageParam.getAccountStatus())) {
            queryWrapper.lambda().eq(SettlementAccount::getAccountStatus, settlementAccountPageParam.getAccountStatus());
        }

        if(ObjectUtil.isAllNotEmpty(settlementAccountPageParam.getSortField(), settlementAccountPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(settlementAccountPageParam.getSortOrder());
            queryWrapper.orderBy(true, settlementAccountPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(settlementAccountPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(SettlementAccount::getSortCode);
        }


        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            //关联项目负责人所属机构
            queryWrapper.lambda().in(SettlementAccount::getOrg,loginUserDataScope);
        } else {
            //只能看到我负责的客户id，不能看到我创建的
            queryWrapper.lambda().eq(SettlementAccount::getCreateUser, StpUtil.getLoginIdAsString());

        }










        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(SettlementAccountAddParam settlementAccountAddParam) {
        SettlementAccountEnum.validate(settlementAccountAddParam.getAccountStatus());
        SettlementAccount settlementAccount = BeanUtil.toBean(settlementAccountAddParam, SettlementAccount.class);
        boolean  isExit =  count(new QueryWrapper<SettlementAccount>().lambda().eq(SettlementAccount::getAccountName,settlementAccount.getAccountName()))>0;
        if(isExit){
            throw  new CommonException("账户名称已存在");
        }
        settlementAccount.setCurrentAmount(settlementAccount.getInitialAmount());
        this.save(settlementAccount);
    }




    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(SettlementAccountEditParam settlementAccountEditParam) {
        SettlementAccount settlementAccount = this.queryEntity(settlementAccountEditParam.getId());
        if(ObjectUtil.isNotEmpty(settlementAccount.getAccountStatus())){
            SettlementAccountEnum.validate(settlementAccountEditParam.getAccountStatus());
        }
        if(!settlementAccountEditParam.getAccountName().equals(settlementAccount.getAccountName())){
                boolean isExists = nameExists(settlementAccountEditParam.getAccountName());
                if(isExists){
                    throw new CommonException("账户名称已存在！");
                }
        }
        UpdateWrapper<SettlementAccount> updateWrapper = new UpdateWrapper<>();
        if(ObjectUtil.isNotEmpty(settlementAccountEditParam.getAccountName())){
            updateWrapper.lambda().set(SettlementAccount::getAccountName,settlementAccountEditParam.getAccountName());
        }
        if(ObjectUtil.isNotEmpty(settlementAccountEditParam.getSortCode())){
            updateWrapper.lambda().set(SettlementAccount::getSortCode,settlementAccountEditParam.getSortCode());
        }
        if(ObjectUtil.isNotEmpty(settlementAccountEditParam.getAccountStatus())){
            updateWrapper.lambda().set(SettlementAccount::getAccountStatus,settlementAccountEditParam.getAccountStatus());
        }

        if(ObjectUtil.isNotEmpty(settlementAccountEditParam.getOrg())){
            updateWrapper.lambda().set(SettlementAccount::getOrg,settlementAccountEditParam.getOrg());
        }


        updateWrapper.lambda().eq(SettlementAccount::getId,settlementAccountEditParam.getId());
        this.update(updateWrapper);
    }


    @Override
    public boolean nameExists(String name) {
        // 查询用户名是否存在
        return count(new QueryWrapper<SettlementAccount>().lambda().eq(SettlementAccount::getAccountName, name)) > 0;
    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<SettlementAccountIdParam> settlementAccountIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(settlementAccountIdParamList, SettlementAccountIdParam::getId));
    }

    @Override
    public SettlementAccount detail(SettlementAccountIdParam settlementAccountIdParam) {
        return this.queryEntity(settlementAccountIdParam.getId());
    }

    @Override
    public SettlementAccount queryEntity(String id) {
        SettlementAccount settlementAccount = this.getById(id);
        if(ObjectUtil.isEmpty(settlementAccount)) {
            throw new CommonException("结算账户表不存在，id值为：{}", id);
        }
        return settlementAccount;
    }

    @Override
    public String queryName(SettlementAccountIdParam param) {

        QueryWrapper<SettlementAccount> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SettlementAccount::getId, param.getId()).select(SettlementAccount::getAccountName);
        SettlementAccount settlementAccount = this.getById(param.getId());
        if(ObjectUtil.isEmpty(settlementAccount)) {
            throw new CommonException("结算账户表不存在，id值为：{}", param.getId());
        }

        return  settlementAccount.getAccountName();
    }

    @Override
    public List<SettlementAccount> queryEnableList() {
        QueryWrapper<SettlementAccount> queryWrapper = new QueryWrapper<SettlementAccount>().checkSqlInjection();
        queryWrapper.lambda().eq(SettlementAccount::getAccountStatus,SettlementAccountEnum.ENABLE.getValue());
        queryWrapper.lambda().orderByAsc(SettlementAccount::getSortCode);


        // 校验数据范围
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            //关联项目负责人所属机构
            queryWrapper.lambda().in(SettlementAccount::getOrg,loginUserDataScope);
        } else {
            //只能看到我负责的客户id，不能看到我创建的
            queryWrapper.lambda().eq(SettlementAccount::getCreateUser, StpUtil.getLoginIdAsString());

        }


        return    this.list(queryWrapper);
    }

    @Override
    public List<SettlementAccount> queryList() {
        QueryWrapper<SettlementAccount> queryWrapper = new QueryWrapper<SettlementAccount>().checkSqlInjection();
        queryWrapper.lambda().orderByAsc(SettlementAccount::getSortCode);
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            //关联项目负责人所属机构
            queryWrapper.lambda().in(SettlementAccount::getOrg,loginUserDataScope);
        } else {

            queryWrapper.lambda().eq(SettlementAccount::getCreateUser, StpUtil.getLoginIdAsString());
        }
        return    this.list(queryWrapper);
    }

    @Override
    public List<SettlementAccount> queryList(SettlementAccountQueryParam param) {
        QueryWrapper<SettlementAccount> queryWrapper = new QueryWrapper<SettlementAccount>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(param.getName())){
            queryWrapper.lambda().like(SettlementAccount::getAccountName,param.getName());
        }


        queryWrapper.lambda().orderByAsc(SettlementAccount::getSortCode);
        List<String> loginUserDataScope = StpLoginUserUtil.getLoginUserDataScope();
        if(ObjectUtil.isNotEmpty(loginUserDataScope)) {
            //关联项目负责人所属机构
            queryWrapper.lambda().in(SettlementAccount::getOrg,loginUserDataScope);
        } else {

            queryWrapper.lambda().eq(SettlementAccount::getCreateUser, StpUtil.getLoginIdAsString());
        }
        return    this.list(queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateSettlementAccountStatus(SettlementAccountEditParam settlementAccountEditParam) {
        UpdateWrapper<SettlementAccount> wrapper = new UpdateWrapper<>();
        SettlementAccountEnum.validate(settlementAccountEditParam.getAccountStatus());
        wrapper.lambda().set(SettlementAccount::getAccountStatus, settlementAccountEditParam.getAccountStatus()).
                eq(SettlementAccount::getId,settlementAccountEditParam.getId());
        this.update(wrapper);

    }

    @Override
    @Transactional
    public SettlementAccountStatement addAmount(@Valid  SettlementAccountCalculateAmountParam param) {

        SettlementAccount settlementAccount =  this.getById(param.getAccountId());
        if(ObjectUtil.isEmpty(settlementAccount)){
            throw  new CommonException("账户不存在");
        }
        SettlementAccountStatement payment =    BeanUtil.copyProperties(param, SettlementAccountStatement.class);
        payment.setSettlementType(SettlementTypeEnum.INCOME.getValue());
        BigDecimal currentAmount =   settlementAccount.getCurrentAmount();
        payment.setBeforeAmount(new BigDecimal(currentAmount.toString()));
        BigDecimal  resultAmount =   currentAmount.add(payment.getAmount());
        payment.setAfterAmount(resultAmount);
        settlementAccountStatementService.save(payment);
        settlementAccount.setCurrentAmount(resultAmount);
        this.updateById(settlementAccount);
        return  payment;
    }

    @Override
    @Transactional
    public SettlementAccountStatement subtractAmount(@Valid  SettlementAccountCalculateAmountParam param) {
        SettlementAccount settlementAccount =  this.getById(param.getAccountId());
        if(ObjectUtil.isEmpty(settlementAccount)){
            throw  new CommonException("账户不存在");
        }
        SettlementAccountStatement payment =    BeanUtil.copyProperties(param, SettlementAccountStatement.class);
        payment.setSettlementType(SettlementTypeEnum.EXPEND.getValue());
        BigDecimal currentAmount =   settlementAccount.getCurrentAmount();
        payment.setBeforeAmount(new BigDecimal(currentAmount.toString()));
        BigDecimal  resultAmount =   currentAmount.subtract(payment.getAmount());
        payment.setAfterAmount(resultAmount);
        settlementAccountStatementService.save(payment);
        settlementAccount.setCurrentAmount(resultAmount);
        this.updateById(settlementAccount);
        return  payment;
    }

    @Override
    @Transactional
    public void SettlementAccountCorrectExpenses(SettlementAccountCorrectParam param) {
        SettlementAccount settlementAccount =  this.getById(param.getTargetId());
        if(ObjectUtil.isEmpty(settlementAccount)){
            throw  new CommonException("账户不存在");
        }
        SettlementAccountStatement payment =    BeanUtil.copyProperties(param, SettlementAccountStatement.class);
        payment.setAccountId(settlementAccount.getId());
        payment.setSettlementType(SettlementTypeEnum.EXPEND.getValue());
        BigDecimal currentAmount =   settlementAccount.getCurrentAmount();
        payment.setBeforeAmount(new BigDecimal(currentAmount.toString()));
        payment.setProcessCategory(BizProcessCategoryEnums.Process_sys.getValue());
        payment.setProcessId(BizProcessCategoryEnums.Process_sys.getValue());
        BigDecimal  resultAmount =   currentAmount.subtract(payment.getAmount());
        payment.setAfterAmount(resultAmount);
        payment.setSettlementType(SettlementTypeEnum.EXPEND.getValue());
        settlementAccountStatementService.save(payment);
        BizExpenditureRecordAddParam expenditureRecordAddParam =   BeanUtil.copyProperties(param, BizExpenditureRecordAddParam.class);
        expenditureRecordAddParam.setProcessId(payment.getProcessId());
        expenditureRecordAddParam.setSerialId(payment.getId());
        expenditureRecordAddParam.setUser(payment.getCreateUser());
        expenditureRecordAddParam.setOrg(settlementAccount.getOrg());

        bizExpenditureRecordService.add(expenditureRecordAddParam);
        settlementAccount.setCurrentAmount(resultAmount);
        this.updateById(settlementAccount);


    }


    @Override
    @Transactional
    public void SettlementAccountCorrectIncome(SettlementAccountCorrectParam param) {
        SettlementAccount settlementAccount =  this.getById(param.getTargetId());
        if(ObjectUtil.isEmpty(settlementAccount)){
            throw  new CommonException("账户不存在");
        }
        SettlementAccountStatement payment =    BeanUtil.copyProperties(param, SettlementAccountStatement.class);
        payment.setAccountId(settlementAccount.getId());
        BigDecimal currentAmount =   settlementAccount.getCurrentAmount();
        payment.setBeforeAmount(new BigDecimal(currentAmount.toString()));
        payment.setProcessCategory(BizProcessCategoryEnums.Process_sys.getValue());
        payment.setProcessId(BizProcessCategoryEnums.Process_sys.getValue());
        BigDecimal  resultAmount =   currentAmount.add(payment.getAmount());
        payment.setSettlementType(SettlementTypeEnum.INCOME.getValue());
        payment.setAfterAmount(resultAmount);
        settlementAccountStatementService.save(payment);
        BizPaymentRecordAddParam bizPaymentRecordAddParam =   BeanUtil.copyProperties(param, BizPaymentRecordAddParam.class);
        bizPaymentRecordAddParam.setProcessId(payment.getProcessId());
        bizPaymentRecordAddParam.setSerialId(payment.getId());
        bizPaymentRecordAddParam.setUser(StpLoginUserUtil.getLoginUser().getId());
        bizPaymentRecordAddParam.setOrg(settlementAccount.getOrg());
        bizPaymentRecordService.add(bizPaymentRecordAddParam);
        settlementAccount.setCurrentAmount(resultAmount);
        this.updateById(settlementAccount);



    }

    @Override
    @Transactional
    public void transfer(SettlementAccountTransferParam param) {

        if(param.getRevenueAccountId().equals(param.getExpensesAccountId())){
            throw  new CommonException("转账账户不能相同");
        }
        SettlementAccount  expensesAccount =   this.queryEntity(param.getExpensesAccountId());
        SettlementAccount revenueAccount = this.queryEntity(param.getRevenueAccountId());
        SettlementAccountCorrectParam expensesParam = getSettlementAccountCorrectParam(param, revenueAccount, expensesAccount);
        SettlementAccountCorrectExpenses(expensesParam);
        SettlementAccountCorrectParam incomeParam =  getSettlementAccountCorrectParam(param, expensesAccount, revenueAccount);
        SettlementAccountCorrectIncome(incomeParam);
    }

    @Override
    @Transactional
    public void transferNotCreatedRecord(SettlementAccountTransferParam param) {


        if(param.getRevenueAccountId().equals(param.getExpensesAccountId())){
            throw  new CommonException("转账账户不能相同");
        }
        //支出账号
        SettlementAccount  expensesAccount =   this.queryEntity(param.getExpensesAccountId());
        //入帐号
        SettlementAccount revenueAccount = this.queryEntity(param.getRevenueAccountId());
        expensesAccount.setCurrentAmount(   expensesAccount.getCurrentAmount().subtract(param.getAmount()));
        revenueAccount.setCurrentAmount(   revenueAccount.getCurrentAmount().add(param.getAmount()));
        this.updateById(revenueAccount);
        this.updateById(expensesAccount);




    }

    @Override
    @Transactional
    public void archive(SettlementAccountIdParam param) {
         SettlementAccount settlementAccount =   this.queryEntity(param.getId());
         LocalDateTime dateTime =  LocalDateTimeUtil.offset(LocalDateTime.now(),4, ChronoUnit.MONTHS);
            //当前日期的前四个月的结束
         Date endTime =  DateUtil.endOfMonth(DateUtil.date(dateTime));
         //创建
         if(endTime.before(settlementAccount.getCreateTime())){
             //    throw new CommonException("创建时间再归档日期之后无法归档{}",settlementAccount.getAccountName());
             return;
         }
         if(ObjectUtil.isNotEmpty(settlementAccount.getArchiveTime())&&(settlementAccount.getArchiveTime().after(endTime))){
             throw new CommonException("上次归档日期小于三个月无法归档{}",settlementAccount.getAccountName());
         }
         Date startTime =  ObjectUtil.isNotEmpty(settlementAccount.getArchiveTime())?settlementAccount.getArchiveTime():settlementAccount.getCreateTime();

        BigDecimal initialAmount = ObjectUtil.isNotEmpty(settlementAccount.getArchiveTime())?settlementAccount.getArchiveAmount():settlementAccount.getInitialAmount();
        AtomicReference<BigDecimal> amountRef = new AtomicReference<>(initialAmount);
        BizExpenditureRecordQueryParam queryParam = new BizExpenditureRecordQueryParam();
        queryParam.setTargetId(settlementAccount.getId());
        queryParam.setPayerStartTime(DateUtil.formatTime(startTime));
        queryParam.setPayerEndTime(DateUtil.formatTime(startTime));
        bizExpenditureRecordService.queryEntityList(queryParam).forEach(v->{
            BigDecimal currentAmount = amountRef.get();
            BigDecimal expenditureAmount = Optional.ofNullable(v.getAmount()).orElse(BigDecimal.ZERO);
            amountRef.set(currentAmount.subtract(expenditureAmount));
        });

        BizPaymentRecordQueryParam paymentRecordQueryParam =   BeanUtil.copyProperties(queryParam,BizPaymentRecordQueryParam.class);
        bizPaymentRecordService.queryList(paymentRecordQueryParam).forEach(v->{
            BigDecimal currentAmount = amountRef.get();
            BigDecimal amount = Optional.ofNullable(v.getAmount()).orElse(BigDecimal.ZERO);
            amountRef.set(currentAmount.add(amount));
        });
        BigDecimal amount = amountRef.get();
        settlementAccount.setArchiveAmount(amount);
        settlementAccount.setArchiveTime(endTime);
    }



    private static @NotNull SettlementAccountCorrectParam getSettlementAccountCorrectParam(SettlementAccountTransferParam param, SettlementAccount revenueAccount, SettlementAccount expensesAccount) {
        SettlementAccountCorrectParam expensesParam  = new SettlementAccountCorrectParam();
        expensesParam.setBankAccount(revenueAccount.getAccountNumber());
        expensesParam.setPayer(revenueAccount.getAccountName());
        expensesParam.setAmount(param.getAmount());
        expensesParam.setRemark(param.getRemark());
        expensesParam.setSettlementCategory(SettlementCategoryEnum.dealings.getValue());
        expensesParam.setPayerTime(param.getPayerTime());
        expensesParam.setTargetId(expensesAccount.getId());
        expensesParam.setObjectId(revenueAccount.getId());
        return expensesParam;
    }


}
