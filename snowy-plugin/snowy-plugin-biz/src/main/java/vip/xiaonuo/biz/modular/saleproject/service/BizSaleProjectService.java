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
package vip.xiaonuo.biz.modular.saleproject.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.github.yulichang.base.MPJBaseService;
import jakarta.annotation.Resource;
import vip.xiaonuo.biz.modular.org.service.BizOrgService;
import vip.xiaonuo.biz.modular.saleproject.entity.BizSaleProject;
import vip.xiaonuo.biz.modular.saleproject.param.*;
import vip.xiaonuo.biz.modular.saleproject.result.BizSaleProjectCostItem;
import vip.xiaonuo.biz.modular.saleproject.result.BizSaleProjectCostResult;
import vip.xiaonuo.biz.modular.saleproject.result.BizSaleProjectDetail;

import vip.xiaonuo.biz.modular.saleprojectproductitem.entity.BizSaleProjectProductItem;

import java.math.BigDecimal;
import java.util.List;

/**
 * 销售项目Service接口
 *
 * @author 李治磊
 * @date  2024/07/26 19:45
 **/
public interface BizSaleProjectService extends MPJBaseService<BizSaleProject> {






    /**
     * 获取销售项目分页
     *
     * @author 李治磊
     * @date  2024/07/26 19:45
     */
    Page<BizSaleProject> page(BizSaleProjectPageParam bizSaleProjectPageParam);
    Page<BizSaleProject> publicPage(BizSaleProjectPageParam bizSaleProjectPageParam);
    List<BizSaleProjectDetail> listDetails(BizProjectListParam bizSaleProjectPageParam);
    List<BizSaleProject> queryList(BizSaleProjectQueryParam param);


    /**
     * 添加销售项目
     *
     * @author 李治磊
     * @date  2024/07/26 19:45
     */
    void add(BizSaleProjectAddParam bizSaleProjectAddParam);

    /**
     * 补录历史订单
     * @param addParam
     */
    void  add(BizHistoryProjectAddParam addParam);


    void  add(BizSpecialProjectAddParam addParam);

    /**
     * 编辑销售项目
     *
     * @author 李治磊
     * @date  2024/07/26 19:45
     */
    void edit(BizSaleProjectEditParam bizSaleProjectEditParam);


    void  editDealBizSaleProject(BizDealProjectEditParam bizSaleProjectEditParam);

    /**
     * 删除销售项目
     *
     * @author 李治磊
     * @date  2024/07/26 19:45
     */
    void delete(List<BizSaleProjectIdParam> bizSaleProjectIdParamList);

    void  repeal (List<BizSaleProjectRepealParam> bizSaleProjectIdParamList);

    /**
     * 获取销售项目详情
     *
     * @author 李治磊
     * @date  2024/07/26 19:45
     */
    BizSaleProjectDetail detail(BizSaleProjectIdParam bizSaleProjectIdParam);

    /**
     * 获取销售项目详情
     *
     * @author 李治磊
     * @date  2024/07/26 19:45
     **/
    BizSaleProject queryEntity(String id);
    BizSaleProject  queryEntityWithPermissionCheck(BizSaleProjectIdParam bizSaleProjectIdParam);


    //修改项目状态
    void  editProjectState(BizSaleProjectEditStateParam param);


    //同意项目单车
    void applyProject(BizProjectApplyParam param);

    //拒绝项目 回滚项目状态
    void  rejectProject(BizSaleProjectIdParam param);


    /**
     * 修正项目收款状态 会根据项目订单
     * @param id
     */
    void  projectPaymentStatusCorrector(String id);



    /**
     * 修正项目状态 会根据字表修正
     * @param id
     */
    void  projectStatusCorrector(String id);


    /**
     * 修正项目累积收款金额
     * @param id
     */
    void  projectTotalPriceCollectedCorrector(String id);


    /**
     * 修正项目客户回扣
     * @param id
     */
    void  projectTotalRebateAmount(String id);




    List<BizSaleProjectProductItem> projectProductItemList(BizSaleProjectIdParam idParam);

   void editProjectVisibility(BizProjectEditVisibilityParam param);
    void editProjectAmount(BizProjectEditAmountParam param);


   void  cancel(BizSaleProjectIdParam idParam);

   BigDecimal calculateSaleItemCostByWeightedAverage(BizSaleProjectIdParam param);
    BizSaleProjectCostResult calculateSaleItemCostByWeightedAverageDetail(BizSaleProjectIdParam param);


}
