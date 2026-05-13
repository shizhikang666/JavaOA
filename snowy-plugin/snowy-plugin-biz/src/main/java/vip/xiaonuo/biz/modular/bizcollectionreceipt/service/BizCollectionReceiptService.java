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
package vip.xiaonuo.biz.modular.bizcollectionreceipt.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.github.yulichang.base.MPJBaseService;
import vip.xiaonuo.biz.modular.bizcollectionreceipt.entity.BizCollectionReceipt;
import vip.xiaonuo.biz.modular.bizcollectionreceipt.param.*;

import java.util.List;

/**
 * 代收款单Service接口
 *
 * @author 李治磊
 * @date  2024/10/29 13:50
 **/
public interface BizCollectionReceiptService extends MPJBaseService<BizCollectionReceipt> {

    /**
     * 获取代收款单分页
     *
     * @author 李治磊
     * @date  2024/10/29 13:50
     */
    Page<BizCollectionReceipt> page(BizCollectionReceiptPageParam bizCollectionReceiptPageParam);


    List<BizCollectionReceipt> queryList(BizCollectionReceiptPageParam bizCollectionReceiptPageParam);


    /**
     * 添加代收款单
     *
     * @author 李治磊
     * @date  2024/10/29 13:50
     */
    void add(BizCollectionReceiptAddParam bizCollectionReceiptAddParam);





    /**
     * 编辑代收款单
     *
     * @author 李治磊
     * @date  2024/10/29 13:50
     */
    void edit(BizCollectionReceiptEditParam bizCollectionReceiptEditParam);

    /**
     * 删除代收款单
     *
     * @author 李治磊
     * @date  2024/10/29 13:50
     */
    void delete(List<BizCollectionReceiptIdParam> bizCollectionReceiptIdParamList);

    /**
     * 获取代收款单详情
     *
     * @author 李治磊
     * @date  2024/10/29 13:50
     */
    BizCollectionReceipt detail(BizCollectionReceiptIdParam bizCollectionReceiptIdParam);

    /**
     * 获取代收款单详情
     *
     * @author 李治磊
     * @date  2024/10/29 13:50
     **/
    BizCollectionReceipt queryEntity(String id);

    void  markSettlement(String id);
      void  correctAmount(String id);
      void  batchExpenditure(BizCollectionReceiptBatchExpenditure param);

}
