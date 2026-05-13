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
package vip.xiaonuo.biz.modular.bizpaymentrecord.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.param.BizExpenditureRecordQueryParam;
import vip.xiaonuo.biz.modular.bizpaymentrecord.entity.BizPaymentRecord;
import vip.xiaonuo.biz.modular.bizpaymentrecord.param.*;

import java.math.BigDecimal;
import java.util.List;

/**
 * 收入记录表Service接口
 *
 * @author 李治磊
 * @date  2024/09/12 13:41
 **/
@Validated
public interface BizPaymentRecordService extends IService<BizPaymentRecord> {

    void  editAccount(BizPaymentRecordEditAccountParam param);



    /**
     * 获取收入记录表分页
     *
     * @author 李治磊
     * @date  2024/09/12 13:41
     */
    Page<BizPaymentRecord> page(BizPaymentRecordPageParam bizPaymentRecordPageParam);

    List<BizPaymentRecord> list(BizPaymentRecordPageParam bizPaymentRecordPageParam);

    /**
     * 添加收入记录表
     *
     * @author 李治磊
     * @date  2024/09/12 13:41
     */
    void add(@Valid BizPaymentRecordAddParam bizPaymentRecordAddParam);


    /**
     * 获取收入记录表详情
     *
     * @author 李治磊
     * @date  2024/09/12 13:41
     */
    BizPaymentRecord detail(BizPaymentRecordIdParam bizPaymentRecordIdParam);


    List<BizPaymentRecord> queryListByObjectIdAndCategory(String objectId,String category);


    BigDecimal countAmount(BizPaymentRecordQueryParam param);


    /**
     * 获取收入记录表详情
     *
     * @author 李治磊
     * @date  2024/09/12 13:41
     **/
    BizPaymentRecord queryEntity(String id);

    List<BizPaymentRecord> queryList(BizPaymentRecordQueryParam param);


    void  edit(BizPaymentRecordEditParam param);


}
