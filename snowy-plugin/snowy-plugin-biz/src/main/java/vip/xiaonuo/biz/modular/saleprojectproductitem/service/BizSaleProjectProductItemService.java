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
package vip.xiaonuo.biz.modular.saleprojectproductitem.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.validation.Valid;
import vip.xiaonuo.biz.modular.saleprojectproductitem.entity.BizSaleProjectProductItem;
import vip.xiaonuo.biz.modular.saleprojectproductitem.param.*;

import java.util.List;

/**
 * 销售项目产品子表Service接口
 *
 * @author 李治磊
 * @date  2024/07/30 11:04
 **/
public interface BizSaleProjectProductItemService extends IService<BizSaleProjectProductItem> {

    /**
     * 获取销售项目产品子表分页
     *
     * @author 李治磊
     * @date  2024/07/30 11:04
     */
    Page<BizSaleProjectProductItem> page(BizSaleProjectProductItemPageParam bizSaleProjectProductItemPageParam);

    /**
     * 添加销售项目产品子表
     *
     * @author 李治磊
     * @date  2024/07/30 11:04
     */
    void add(BizSaleProjectProductItemAddParam bizSaleProjectProductItemAddParam);

    /**
     * 解除原有产品添加关系并追加关系
     * @param bizSaleProjectProductItemAddParamList 关联产品参数列表
     */
    void unbindAndAddBatch(String projectId ,@Valid List<BizSaleProjectProductItemAddParam> bizSaleProjectProductItemAddParamList);


    /**
     * z追加不发单
     * @param bizSaleProjectProductItemAddParamList
     */

    void  addBathWithReissueOrder(@Valid List<BizSaleProjectProductItemAddWhitReissueOrderParam> bizSaleProjectProductItemAddParamList);


    //批量设置某个项目为代发货状态
    void  batchProjectItemProductStateWithWait(String projectId);


    List<BizSaleProjectProductItem> listByProjectId (String projectId);

    List<BizSaleProjectProductItem> listInProjectId (List<String> ids);


    List<BizSaleProjectProductItem> queryList (BizSaleProjectProductQueryParam queryParam);


    /**
     * 批量更新发货数量
     * @param paramList
     */
    void  batchUpdateDelivery(@Valid  List<BizSaleProjectProductItemUpdateDeliveryParam> paramList);



    /**
     * 编辑销售项目产品子表
     *
     * @author 李治磊
     * @date  2024/07/30 11:04
     */
    void edit(BizSaleProjectProductItemEditParam bizSaleProjectProductItemEditParam);

    /**
     * 删除销售项目产品子表
     *
     * @author 李治磊
     * @date  2024/07/30 11:04
     */
    void delete(List<BizSaleProjectProductItemIdParam> bizSaleProjectProductItemIdParamList);

    /**
     * 获取销售项目产品子表详情
     *
     * @author 李治磊
     * @date  2024/07/30 11:04
     */
    BizSaleProjectProductItem detail(BizSaleProjectProductItemIdParam bizSaleProjectProductItemIdParam);

    void  editMark(BizSaleProjectProductEditMarkParam param);

    /**
     * 获取销售项目产品子表详情
     *
     * @author 李治磊
     * @date  2024/07/30 11:04
     **/
    BizSaleProjectProductItem queryEntity(String id);
    BizSaleProjectProductItem queryEntity(BizSaleProjectProductItemQueryParam param);

    List<BizSaleProjectProductItem> queryList(List<String> id);
}
