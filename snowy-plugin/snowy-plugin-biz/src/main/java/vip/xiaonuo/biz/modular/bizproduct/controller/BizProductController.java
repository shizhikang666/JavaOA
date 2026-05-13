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
package vip.xiaonuo.biz.modular.bizproduct.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vip.xiaonuo.biz.modular.bizproduct.param.*;
import vip.xiaonuo.biz.modular.bizproduct.result.BizProductChildren;
import vip.xiaonuo.biz.modular.bizproduct.result.BizProductDetailsResult;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.bizproduct.entity.BizProduct;
import vip.xiaonuo.biz.modular.bizproduct.service.BizProductService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 产品管理控制器
 *
 * @author 李治磊
 * @date  2024/07/20 20:18
 */
@Tag(name = "产品管理控制器")
@RestController
@Validated
public class BizProductController {

    @Resource
    private BizProductService bizProductService;

    /**
     * 获取产品管理分页
     *
     * @author 李治磊
     * @date  2024/07/20 20:18
     */
    @Operation(summary = "获取产品分页")
    @SaCheckPermission("/biz/bizproduct/page")
    @GetMapping("/biz/bizproduct/page")
    public CommonResult<Page<BizProduct>> page( BizProductPageParam bizProductPageParam) {
        return CommonResult.data(bizProductService.page(bizProductPageParam));
    }

    @Operation(summary = "获取所有产品列表")
    @SaCheckPermission("/biz/bizproduct/list")
    @GetMapping("/biz/bizproduct/list")
    public CommonResult<List<BizProduct>> list( BizProductPageParam bizProductPageParam) {
        return CommonResult.data(bizProductService.queryList(bizProductPageParam));
    }

    /**
     * 添加产品管理
     *
     * @author 李治磊
     * @date  2024/07/20 20:18
     */
    @Operation(summary = "添加产品")
    @CommonLog("添加单品产品")
    @SaCheckPermission("/biz/bizproduct/add")
    @PostMapping("/biz/bizproduct/add")
    public CommonResult<String> add(@RequestBody @Valid BizProductAddParam bizProductAddParam) {
        bizProductService.add(bizProductAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑产品管理
     *
     * @author 李治磊
     * @date  2024/07/20 20:18
     */
    @Operation(summary = "编辑产品管理")
    @CommonLog("编辑产品管理")
    @SaCheckPermission("/biz/bizproduct/edit")
    @PostMapping("/biz/bizproduct/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizProductEditParam bizProductEditParam) {
        bizProductService.edit(bizProductEditParam);
        return CommonResult.ok();
    }

    @Operation(summary = "编辑对账产品")
    @CommonLog("编辑对账产品")
    @SaCheckPermission("/biz/bizproduct/reconciliation/edit")
    @PostMapping("/biz/bizproduct/reconciliation/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizProductReconciliationEditParam bizProductEditParam) {
        bizProductService.editReconciliation(bizProductEditParam);
        return CommonResult.ok();
    }


    /**
     * 删除产品管理
     *
     * @author 李治磊
     * @date  2024/07/20 20:18
     */
    @Operation(summary = "删除产品")
    @CommonLog("删除产品")
    @SaCheckPermission("/biz/bizproduct/delete")
    @PostMapping("/biz/bizproduct/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                           List<BizProductIdParam> bizProductIdParamList) {
        bizProductService.delete(bizProductIdParamList);
        return CommonResult.ok();
    }

    @Operation(summary = "获取产品的子集，用于前端组合获取套件信息")

    @PostMapping("/biz/bizproduct/children")
    public CommonResult<List<BizProductChildren>> getChildren(@RequestBody @Valid @NotEmpty(message = "集合不能为空") List<BizProductIdParam> bizProductIdParamList) {
        return  CommonResult.data(bizProductService.getChildren(bizProductIdParamList));
    }


    /**
     * 获取产品管理详情
     *
     * @author 李治磊
     * @date  2024/07/20 20:18
     */
    @Operation(summary = "获取产品详情")
    @SaCheckPermission("/biz/bizproduct/detail")
    @GetMapping("/biz/bizproduct/detail")
    public CommonResult<BizProductDetailsResult> detail(@Valid BizProductIdParam bizProductIdParam) {
        return CommonResult.data(bizProductService.detail(bizProductIdParam));
    }


    @Operation(summary = "编辑产品状态")
    @SaCheckPermission("/biz/bizproduct/edit/status")
    @PostMapping("/biz/bizproduct/edit/status")
    public CommonResult<BizProductDetailsResult> edit(@RequestBody @Valid BizProductEditStatus param) {
        bizProductService.editStatus(param);
        return CommonResult.ok();
    }






}
