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
package vip.xiaonuo.biz.modular.saleprojectinvoice.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.validation.Valid;
import vip.xiaonuo.biz.modular.saleprojectinvoice.entity.BizSaleProjectInvoiceItem;
import vip.xiaonuo.biz.modular.saleprojectinvoice.param.*;

import java.util.List;

/**
 * 项目产品发货子单Service接口
 *
 * @author 李治磊
 * @date  2024/08/30 10:44
 **/
public interface BizSaleProjectInvoiceItemService extends IService<BizSaleProjectInvoiceItem> {

    /**
     * 获取项目产品发货子单分页
     *
     * @author 李治磊
     * @date  2024/08/30 10:44
     */
    Page<BizSaleProjectInvoiceItem> page(BizSaleProjectInvoiceItemPageParam bizSaleProjectInvoiceItemPageParam);

    /**
     * 添加项目产品发货子单
     *
     * @author 李治磊
     * @date  2024/08/30 10:44
     */
    void addBatch(@Valid  List<BizSaleProjectInvoiceItemAddParam>  params);

    List<BizSaleProjectInvoiceItem> queryByInvoiceId(BizSaleProjectInvoiceIdParam idParam);



    List<BizSaleProjectInvoiceItem> queryInInvoiceId( List<String> idParam);



    /**
     * 获取项目产品发货子单详情
     *
     * @author 李治磊
     * @date  2024/08/30 10:44
     **/
    BizSaleProjectInvoiceItem queryEntity(String id);
}
