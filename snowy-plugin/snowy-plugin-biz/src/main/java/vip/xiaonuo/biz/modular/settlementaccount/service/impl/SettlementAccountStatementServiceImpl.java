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

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import vip.xiaonuo.biz.modular.settlementaccount.entity.SettlementAccountStatement;
import vip.xiaonuo.biz.modular.settlementaccount.mapper.SettlementAccountStatementMapper;
import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountStatementEditParam;
import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountStatementIdParam;
import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountStatementPageParam;
import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountStatementQueryParam;
import vip.xiaonuo.biz.modular.settlementaccount.service.SettlementAccountStatementService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;

import java.util.List;

/**
 * 账户流水表Service接口实现类
 *
 * @author 李治磊
 * @date  2024/08/22 16:57
 **/
@Service
public class SettlementAccountStatementServiceImpl
        extends
        ServiceImpl<SettlementAccountStatementMapper, SettlementAccountStatement>
        implements SettlementAccountStatementService {

    @Override
    public Page<SettlementAccountStatement> page(SettlementAccountStatementPageParam bizSettlementAccountPaymentPageParam) {
        QueryWrapper<SettlementAccountStatement> queryWrapper = new QueryWrapper<SettlementAccountStatement>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizSettlementAccountPaymentPageParam.getAccountId())) {
            queryWrapper.lambda().eq(SettlementAccountStatement::getAccountId, bizSettlementAccountPaymentPageParam.getAccountId());
        }
        if(ObjectUtil.isNotEmpty(bizSettlementAccountPaymentPageParam.getStartPlayTime()) && ObjectUtil.isNotEmpty(bizSettlementAccountPaymentPageParam.getEndPlayTime())) {
            queryWrapper.lambda().between(SettlementAccountStatement::getPayerTime, bizSettlementAccountPaymentPageParam.getStartPlayTime(), bizSettlementAccountPaymentPageParam.getEndPlayTime());
        }
        if(ObjectUtil.isNotEmpty(bizSettlementAccountPaymentPageParam.getStartCreateTime()) && ObjectUtil.isNotEmpty(bizSettlementAccountPaymentPageParam.getEndCreateTime())) {
            queryWrapper.lambda().between(SettlementAccountStatement::getCreateTime, bizSettlementAccountPaymentPageParam.getStartCreateTime(), bizSettlementAccountPaymentPageParam.getEndCreateTime());
        }
        if(ObjectUtil.isAllNotEmpty(bizSettlementAccountPaymentPageParam.getSortField(), bizSettlementAccountPaymentPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizSettlementAccountPaymentPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizSettlementAccountPaymentPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizSettlementAccountPaymentPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(SettlementAccountStatement::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }



    @Override
    public SettlementAccountStatement detail(SettlementAccountStatementIdParam settlementAccountStatementIdParam) {
        return null;
    }

    @Override
    public SettlementAccountStatement queryEntity(String id) {

        if(ObjectUtil.isEmpty(id)){
            throw  new CommonException("流水编号{}不存在",id);
        }
        return  this.getById(id);

    }

    @Override
    public List<SettlementAccountStatement> queryList(SettlementAccountStatementQueryParam param) {
        QueryWrapper<SettlementAccountStatement> queryWrapper = new QueryWrapper<SettlementAccountStatement>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(param.getAccountId())) {
            queryWrapper.lambda().eq(SettlementAccountStatement::getAccountId, param.getAccountId());
        }
        if(ObjectUtil.isNotEmpty(param.getStartPlayTime()) && ObjectUtil.isNotEmpty(param.getEndPlayTime())) {
            queryWrapper.lambda().between(SettlementAccountStatement::getPayerTime, param.getStartPlayTime(), param.getEndPlayTime());
        }
        if(ObjectUtil.isNotEmpty(param.getStartCreateTime()) && ObjectUtil.isNotEmpty(param.getEndCreateTime())) {
            queryWrapper.lambda().between(SettlementAccountStatement::getCreateTime, param.getStartCreateTime(), param.getEndCreateTime());
        }
        if(ObjectUtil.isAllNotEmpty(param.getSortField(), param.getSortOrder())) {
            CommonSortOrderEnum.validate(param.getSortOrder());
            queryWrapper.orderBy(true, param.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(param.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(SettlementAccountStatement::getId);
        }


        return this.list(queryWrapper);
    }

    @Override
    public void edit(SettlementAccountStatementEditParam param) {
        if(ObjectUtil.isEmpty(param.getId())){
                throw  new CommonException("ID不能为空！");
        }
         SettlementAccountStatement    settlementAccountStatement  = this.queryEntity(param.getId()) ;
         BeanUtil.copyProperties(param, settlementAccountStatement, CopyOptions.create().setIgnoreNullValue(true));
         this.updateById(settlementAccountStatement);



    }


}
