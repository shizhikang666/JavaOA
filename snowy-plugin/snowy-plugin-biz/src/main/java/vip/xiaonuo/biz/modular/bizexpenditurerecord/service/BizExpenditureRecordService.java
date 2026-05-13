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
package vip.xiaonuo.biz.modular.bizexpenditurerecord.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.validation.Valid;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.entity.BizExpenditureRecord;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.param.*;
import vip.xiaonuo.biz.modular.bizpaymentrecord.entity.BizPaymentRecord;
import vip.xiaonuo.biz.modular.bizpaymentrecord.param.BizPaymentRecordEditAccountParam;
import vip.xiaonuo.biz.modular.bizprocess.enums.BizProcessCategoryEnums;
import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountTransferParam;
import vip.xiaonuo.common.exception.CommonException;

import java.math.BigDecimal;
import java.util.List;

/**
 * 支出记录表Service接口
 *
 * @author 李治磊
 * @date  2024/09/14 09:53
 **/

@Validated
public interface BizExpenditureRecordService extends IService<BizExpenditureRecord> {

    /**
     * 获取支出记录表分页
     *
     * @author 李治磊
     * @date  2024/09/14 09:53
     */
    Page<BizExpenditureRecord> page(BizExpenditureRecordPageParam bizExpenditureRecordPageParam);
    List<BizExpenditureRecord>  list(BizExpenditureRecordPageParam bizExpenditureRecordPageParam);

    /**
     * 添加支出记录表
     *
     * @author 李治磊
     * @date  2024/09/14 09:53
     */
    void add(@Valid  BizExpenditureRecordAddParam bizExpenditureRecordAddParam);



    /**
     * 获取支出记录表详情
     *
     * @author 李治磊
     * @date  2024/09/14 09:53
     */
    BizExpenditureRecord detail(BizExpenditureRecordIdParam bizExpenditureRecordIdParam);

    /**
     * 获取支出记录表详情
     *
     * @author 李治磊
     * @date  2024/09/14 09:53
     **/
    BizExpenditureRecord queryEntity(String id);

    List<BizExpenditureRecord> queryEntityList(BizExpenditureRecordQueryParam param);

   BigDecimal countAmount(BizExpenditureRecordQueryParam param);

   void  edit(BizExpenditureRecordEditParam param);

   void   editAccount(BizExpenditureRecordEditAccountParam param);
}
