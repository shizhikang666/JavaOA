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
package vip.xiaonuo.biz.modular.bizdebitnote.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.github.yulichang.base.MPJBaseService;
import vip.xiaonuo.biz.modular.bizdebitnote.entity.BizDebitNote;
import vip.xiaonuo.biz.modular.bizdebitnote.param.*;

import java.util.List;

/**
 * 借款/代付单Service接口
 *
 * @author 李治磊
 * @date  2024/10/29 16:29
 **/
public interface BizDebitNoteService extends MPJBaseService<BizDebitNote> {

    /**
     * 获取借款/代付单分页
     *
     * @author 李治磊
     * @date  2024/10/29 16:29
     */
    Page<BizDebitNote> page(BizDebitNotePageParam bizDebitNotePageParam);


    List<BizDebitNote> queryList(BizDebitNotePageParam bizDebitNotePageParam);

    /**
     * 添加借款/代付单
     *
     * @author 李治磊
     * @date  2024/10/29 16:29
     */
    void add(BizDebitNoteAddParam bizDebitNoteAddParam);


    void add(BizDebitNoteHistoryAddParam bizDebitNoteAddParam);

    /**
     * 编辑借款/代付单
     *
     * @author 李治磊
     * @date  2024/10/29 16:29
     */
    void edit(BizDebitNoteEditParam bizDebitNoteEditParam);

    /**
     * 删除借款/代付单
     *
     * @author 李治磊
     * @date  2024/10/29 16:29
     */
    void delete(List<BizDebitNoteIdParam> bizDebitNoteIdParamList);

    /**
     * 获取借款/代付单详情
     *
     * @author 李治磊
     * @date  2024/10/29 16:29
     */
    BizDebitNote detail(BizDebitNoteIdParam bizDebitNoteIdParam);

    /**
     * 获取借款/代付单详情
     *
     * @author 李治磊
     * @date  2024/10/29 16:29
     **/
    BizDebitNote queryEntity(String id);

    void  markSettlement(String id);

    void  correctAmount(String id);

    void  batchRepayment(BizDebitNoteBatchRepaymentParam param);

}
