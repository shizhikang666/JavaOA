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
package vip.xiaonuo.biz.modular.saleproject.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.saleproject.param.*;
import vip.xiaonuo.biz.modular.saleproject.result.BizSaleProjectCostItem;
import vip.xiaonuo.biz.modular.saleproject.result.BizSaleProjectCostResult;
import vip.xiaonuo.biz.modular.saleproject.result.BizSaleProjectDetail;

import vip.xiaonuo.biz.modular.saleprojectproductitem.entity.BizSaleProjectProductItem;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.saleproject.entity.BizSaleProject;
import vip.xiaonuo.biz.modular.saleproject.service.BizSaleProjectService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.math.BigDecimal;
import java.util.List;

/**
 * 销售项目控制器
 *
 * @author 李治磊
 * @date  2024/07/26 19:45
 */
@Tag(name = "销售项目控制器")
@RestController
@Validated
public class BizSaleProjectController {

    @Resource
    private BizSaleProjectService bizSaleProjectService;

    @Operation(summary = "添加历史订单数据")
    @CommonLog("添加历史订单数据")
    @SaCheckPermission("/biz/saleproject/history/add")
    @PostMapping("/biz/saleproject/history/add")
    public CommonResult<String> add(@RequestBody @Valid BizHistoryProjectAddParam addParam) {
        bizSaleProjectService.add(addParam);
        return CommonResult.ok();
    }


    @Operation(summary = "添加特殊销售项目用于报销")
    @CommonLog("添加特殊销售项目用于报销")
    @SaCheckPermission("/biz/saleproject/special/add")
    @PostMapping("/biz/saleproject/special/add")
    public CommonResult<String> add(@RequestBody @Valid BizSpecialProjectAddParam addParam) {
        bizSaleProjectService.add(addParam);
        return CommonResult.ok();
    }


    /**
     * 获取销售项目分页
     *
     * @author 李治磊
     * @date  2024/07/26 19:45
     */
    @Operation(summary = "获取销售项目分页")
    @SaCheckPermission("/biz/saleproject/page")
    @GetMapping("/biz/saleproject/page")
    public CommonResult<Page<BizSaleProject>> page(BizSaleProjectPageParam bizSaleProjectPageParam) {
        return CommonResult.data(bizSaleProjectService.page(bizSaleProjectPageParam));
    }
    @Operation(summary = "获取销售项目案例分页")
    @SaCheckPermission("/biz/saleproject/case/page")
    @GetMapping("/biz/saleproject/case/page")
    public CommonResult<Page<BizSaleProject>> casePage(BizSaleProjectPageParam bizSaleProjectPageParam) {
        bizSaleProjectPageParam.setIsCase(true);
        return CommonResult.data(bizSaleProjectService.page(bizSaleProjectPageParam));

    }



    @Operation(summary = "运营专属获取销售项目分页")
    @SaCheckPermission("/biz/saleproject/operation/page")
    @GetMapping("/biz/saleproject/operation/page")
    public CommonResult<Page<BizSaleProject>> operationPage(BizSaleProjectPageParam bizSaleProjectPageParam) {
        return CommonResult.data(bizSaleProjectService.page(bizSaleProjectPageParam));
    }




    @Operation(summary = "获取销售项目列表及其产品")
    @SaCheckPermission("/biz/saleproject/page")
    @GetMapping("/biz/saleproject/list/detail")
    public CommonResult<List<BizSaleProjectDetail>> list(BizProjectListParam param) {
        return CommonResult.data(bizSaleProjectService.listDetails(param));
    }




    @Operation(summary = "获取公开销售项目分页")
    @SaCheckPermission("/biz/saleproject/page")
    @GetMapping("/biz/saleproject/public/page")
    public CommonResult<Page<BizSaleProject>> publicPage(BizSaleProjectPageParam bizSaleProjectPageParam) {
        return CommonResult.data(bizSaleProjectService.publicPage(bizSaleProjectPageParam));
    }



    @Operation(summary = "修改销售项目显示状态")
    @PostMapping("/biz/saleproject/visibility/edit")
    @SaCheckPermission("/biz/saleproject/edit")
    public CommonResult<String> editProjectVisibility(@RequestBody @Valid BizProjectEditVisibilityParam param) {
        bizSaleProjectService.editProjectVisibility(param);
        return CommonResult.ok();
    }

    @Operation(summary = "修改销售成交额")
    @PostMapping("/biz/saleproject/amount/edit")
    @CommonLog("添加历史订单数据")
    @SaCheckPermission("/biz/saleproject/amount/edit")
    public CommonResult<String> editProjectAmount(@RequestBody @Valid BizProjectEditAmountParam param) {
        bizSaleProjectService.editProjectAmount(param);
        return CommonResult.ok();
    }



    /**
     * 添加销售项目
     *
     * @author 李治磊
     * @date  2024/07/26 19:45
     */
    @Operation(summary = "创建销售项目")
    @CommonLog("创建销售项目")
    @SaCheckPermission("/biz/saleproject/add")
    @PostMapping("/biz/saleproject/add")
    public CommonResult<String> add(@RequestBody @Valid BizSaleProjectAddParam bizSaleProjectAddParam) {
        bizSaleProjectService.add(bizSaleProjectAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑销售项目
     *
     * @author 李治磊
     * @date  2024/07/26 19:45
     */
    @Operation(summary = "编辑销售项目")
    @CommonLog("编辑销售项目")
    @SaCheckPermission("/biz/saleproject/edit")
    @PostMapping("/biz/saleproject/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizSaleProjectEditParam bizSaleProjectEditParam) {
        bizSaleProjectService.edit(bizSaleProjectEditParam);
        return CommonResult.ok();
    }

    @Operation(summary = "编辑已成交销售项目")
    @CommonLog("编辑已成交销售项目")
    @SaCheckPermission("/biz/saleproject/deal/edit")
    @PostMapping("/biz/saleproject/deal/edit")
    public CommonResult<String> editDealSale(@RequestBody @Valid BizDealProjectEditParam bizSaleProjectEditParam) {
        bizSaleProjectService.editDealBizSaleProject(bizSaleProjectEditParam);
        return CommonResult.ok();
    }


    /**
     * 删除销售项目
     *
     * @author 李治磊
     * @date  2024/07/26 19:45
     */
    @Operation(summary = "删除销售项目")
    @CommonLog("删除销售项目")
    @SaCheckPermission("/biz/saleproject/delete")
    @PostMapping("/biz/saleproject/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizSaleProjectIdParam> bizSaleProjectIdParamList) {
        bizSaleProjectService.delete(bizSaleProjectIdParamList);
        return CommonResult.ok();
    }

    @Operation(summary = "废除销售项目")
    @CommonLog("废除销售项目")
    @SaCheckPermission("/biz/saleproject/repeal")
    @PostMapping("/biz/saleproject/repeal")
    public CommonResult<String> repeal(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                       List<BizSaleProjectRepealParam> bizSaleProjectIdParamList) {
        bizSaleProjectService.repeal(bizSaleProjectIdParamList);
        return CommonResult.ok();
    }




    /**
     * 获取销售项目详情
     *
     * @author 李治磊
     * @date  2024/07/26 19:45
     */
    @Operation(summary = "获取销售项目详情")
    @SaCheckPermission("/biz/saleproject/detail")
    @GetMapping("/biz/saleproject/detail")
    public CommonResult<BizSaleProjectDetail> detail( @Valid BizSaleProjectIdParam bizSaleProjectIdParam) {
        return CommonResult.data(bizSaleProjectService.detail(bizSaleProjectIdParam));
    }


    @Operation(summary = "获取销售项目产品")
    @SaCheckPermission("/biz/saleproject/product")
    @GetMapping("/biz/saleproject/product")
    public CommonResult<List<BizSaleProjectProductItem>> productItemList(@Valid BizSaleProjectIdParam bizSaleProjectIdParam) {
        return CommonResult.data(bizSaleProjectService.projectProductItemList(bizSaleProjectIdParam));
    }

    @Operation(summary = "回退未发货的成交销售单状态")
    @SaCheckPermission("/biz/saleproject/cancel")
    @PostMapping("/biz/saleproject/cancel")
    public CommonResult<String> cancel( @RequestBody @Valid BizSaleProjectIdParam bizSaleProjectIdParam) {

        bizSaleProjectService.cancel(bizSaleProjectIdParam);
        return CommonResult.ok();
    }



    @Operation(summary = "计算销售项目的成本")
    @SaCheckPermission("/biz/saleproject/cost")
    @PostMapping("/biz/saleproject/cost")
    public CommonResult<BigDecimal> cost(@RequestBody @Valid BizSaleProjectIdParam bizSaleProjectIdParam) {
        return CommonResult.data(  bizSaleProjectService.calculateSaleItemCostByWeightedAverage(bizSaleProjectIdParam));
    }

    @Operation(summary = "计算销售项目的成本详情")
    @SaCheckPermission("/biz/saleproject/cost/details")
    @PostMapping("/biz/saleproject/cost/details")
    public CommonResult<BizSaleProjectCostResult> costDetails(@RequestBody @Valid BizSaleProjectIdParam bizSaleProjectIdParam) {
        return CommonResult.data(  bizSaleProjectService.calculateSaleItemCostByWeightedAverageDetail(bizSaleProjectIdParam));
    }

}
