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
package vip.xiaonuo.biz.modular.bizpurchaseorder.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.bizpurchaseorder.param.*;
import vip.xiaonuo.biz.modular.bizpurchaseorder.result.BizPurchaseOrderDetail;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.bizpurchaseorder.entity.BizPurchaseOrder;
import vip.xiaonuo.biz.modular.bizpurchaseorder.service.BizPurchaseOrderService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 采购单控制器
 *
 * @author 李治磊
 * @date  2024/09/11 14:35
 */
@Tag(name = "采购单控制器")
@RestController
@Validated
public class BizPurchaseOrderController {

    @Resource
    private BizPurchaseOrderService bizPurchaseOrderService;

    /**
     * 获取采购单分页
     *
     * @author 李治磊
     * @date  2024/09/11 14:35
     */
    @Operation(summary = "获取采购单分页")
    @SaCheckPermission("/biz/bizpurchaseorder/page")
    @GetMapping("/biz/bizpurchaseorder/page")
    public CommonResult<Page<BizPurchaseOrder>> page(BizPurchaseOrderPageParam bizPurchaseOrderPageParam) {
        return CommonResult.data(bizPurchaseOrderService.page(bizPurchaseOrderPageParam));
    }



    @Operation(summary = "获取采购单详细列表")
    @SaCheckPermission("/biz/bizpurchaseorder/detail/list")
    @GetMapping("/biz/bizpurchaseorder/detail/list")
    public CommonResult<List<BizPurchaseOrder>> detailList(BizPurchaseOrderQueryParam queryParam) {
        return CommonResult.data(bizPurchaseOrderService.detailList(queryParam));
    }

    /**
     * 获取采购单分页
     *
     * @author 李治磊
     * @date  2024/09/11 14:35
     */
    @Operation(summary = "获取采购单列表")
    @SaCheckPermission("/biz/bizpurchaseorder/list")
    @GetMapping("/biz/bizpurchaseorder/list")
    public CommonResult<List<BizPurchaseOrder>> list(BizPurchaseOrderQueryParam param) {
        return CommonResult.data(bizPurchaseOrderService.list(param));
    }



    /**
     * 获取采购单详情
     *
     * @author 李治磊
     * @date  2024/09/11 14:35
     */
    @Operation(summary = "获取采购单详情")
    @SaCheckPermission("/biz/bizpurchaseorder/detail")
    @GetMapping("/biz/bizpurchaseorder/detail")
    public CommonResult<BizPurchaseOrderDetail> detail(@Valid BizPurchaseOrderIdParam bizPurchaseOrderIdParam) {
        return CommonResult.data(bizPurchaseOrderService.detail(bizPurchaseOrderIdParam));
    }


    @Operation(summary = "采购单作废标记")
    @SaCheckPermission("/biz/bizpurchaseorder/cancel")
    @CommonLog("作废请购单")
    @PostMapping("/biz/bizpurchaseorder/cancel")
    public CommonResult<BizPurchaseOrderDetail> cancel(@RequestBody @Valid BizPurchaseOrderIdParam bizPurchaseOrderIdParam) {
        bizPurchaseOrderService.cancel(bizPurchaseOrderIdParam);
        return CommonResult.ok();
    }


    @Operation(summary = "修改采购单")
    @SaCheckPermission("/biz/bizpurchaseorder/edit")
    @CommonLog("修改请购单")
    @PostMapping("/biz/bizpurchaseorder/edit")
    public CommonResult<BizPurchaseOrderDetail> edit(@RequestBody @Valid BizPurchaseOrderEditParam bizPurchaseOrderEditParam) {
        bizPurchaseOrderService.edit(bizPurchaseOrderEditParam);
        return CommonResult.ok();
    }

    @Operation(summary = "修改请购单")
    @SaCheckPermission("/biz/bizpurchaseorder/audit/edit")
    @CommonLog("修改请购单")
    @PostMapping("/biz/bizpurchaseorder/audit/edit")
    public CommonResult<BizPurchaseOrderDetail> editAudit(@RequestBody @Valid BizPurchaseOrderEditParam bizPurchaseOrderEditParam) {
        bizPurchaseOrderService.editAudit(bizPurchaseOrderEditParam);
        return CommonResult.ok();
    }

    @Operation(summary = "一键采购单入库")
    @SaCheckPermission("/biz/bizpurchaseorder/warehouse/one/add")
    @CommonLog("单独采购单一键采购单入库")
    @PostMapping("/biz/bizpurchaseorder/warehouse/one/add")
    public CommonResult<BizPurchaseOrderDetail> edit(@RequestBody @Valid BizPurchaseOrderInWareHouseOneParam param) {
        bizPurchaseOrderService.fastInWareOneHouse(param);
        return CommonResult.ok();
    }


    @Operation(summary = "一键采购单入库")
    @SaCheckPermission("/biz/bizpurchaseorder/warehouse/add")
    @CommonLog("一键采购单入库")
    @PostMapping("/biz/bizpurchaseorder/warehouse/add")
    public CommonResult<BizPurchaseOrderDetail> edit(@RequestBody @Valid BizPurchaseOrderInWareHouseFastParam param) {
        bizPurchaseOrderService.fastInWareHouse(param);
        return CommonResult.ok();
    }


}







