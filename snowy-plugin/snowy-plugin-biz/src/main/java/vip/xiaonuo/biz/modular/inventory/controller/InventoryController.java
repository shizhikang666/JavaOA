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
package vip.xiaonuo.biz.modular.inventory.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.inventory.result.ProductInventory;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.inventory.entity.Inventory;
import vip.xiaonuo.biz.modular.inventory.param.InventoryAddParam;
import vip.xiaonuo.biz.modular.inventory.param.InventoryEditParam;
import vip.xiaonuo.biz.modular.inventory.param.InventoryIdParam;
import vip.xiaonuo.biz.modular.inventory.param.InventoryPageParam;
import vip.xiaonuo.biz.modular.inventory.service.InventoryService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 仓库库存控制器
 *
 * @author 李治磊
 * @date  2024/07/19 16:40
 */
@Tag(name = "仓库库存控制器")
@RestController
@Validated
public class InventoryController {

    @Resource
    private InventoryService inventoryService;

    /**
     * 获取仓库库存分页
     *
     * @author 李治磊
     * @date  2024/07/19 16:40
     */
    @Operation(summary = "获取仓库库存分页")
    @SaCheckPermission("/biz/inventory/page")
    @GetMapping("/biz/inventory/page")
    public CommonResult<Page<ProductInventory>> page(@Valid  InventoryPageParam inventoryPageParam) {
        return CommonResult.data(inventoryService.page(inventoryPageParam));
    }
    @Operation(summary = "获取仓库库存列表")
    @SaCheckPermission("/biz/inventory/list")
    @GetMapping("/biz/inventory/list")
    public CommonResult<List<ProductInventory>> list(@Valid  InventoryPageParam inventoryPageParam) {
        return CommonResult.data(inventoryService.list(inventoryPageParam));
    }

    /**
     * 获取仓库库存详情
     *
     * @author 李治磊
     * @date  2024/07/19 16:40
     */
    @Operation(summary = "获取仓库库存详情")
    @SaCheckPermission("/biz/inventory/detail")
    @GetMapping("/biz/inventory/detail")
    public CommonResult<Inventory> detail(@Valid InventoryIdParam inventoryIdParam) {
        return CommonResult.data(inventoryService.detail(inventoryIdParam));
    }

    @Operation(summary = "添加仓库库存信息")
    @SaCheckPermission("/biz/inventory/add")

    @PostMapping("/biz/inventory/add")
    public CommonResult<Inventory> add(@RequestBody @Valid InventoryAddParam inventoryIdParam) {
        inventoryService.add(inventoryIdParam);
        return CommonResult.ok();
    }




}
