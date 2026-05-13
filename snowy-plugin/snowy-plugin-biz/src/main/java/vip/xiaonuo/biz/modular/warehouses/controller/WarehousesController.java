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
package vip.xiaonuo.biz.modular.warehouses.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.modular.org.service.BizOrgService;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.warehouses.entity.Warehouses;
import vip.xiaonuo.biz.modular.warehouses.param.WarehousesAddParam;
import vip.xiaonuo.biz.modular.warehouses.param.WarehousesEditParam;
import vip.xiaonuo.biz.modular.warehouses.param.WarehousesIdParam;
import vip.xiaonuo.biz.modular.warehouses.param.WarehousesPageParam;
import vip.xiaonuo.biz.modular.warehouses.service.WarehousesService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 系统仓库表控制器
 *
 * @author 李治磊
 * @date  2024/07/19 09:37
 */
@Tag(name = "系统仓库表控制器")
@RestController
@Validated
public class WarehousesController {

    @Resource
    private WarehousesService warehousesService;


    @Resource
    private BizOrgService bizOrgService;

    /**
     * 获取系统仓库表分页
     *
     * @author 李治磊
     * @date  2024/07/19 09:37
     */
    @Operation(summary = "获取系统仓库表分页")
    @SaCheckPermission("/biz/warehouses/page")
    @GetMapping("/biz/warehouses/page")
    public CommonResult<Page<Warehouses>> page(WarehousesPageParam warehousesPageParam) {
        return CommonResult.data(warehousesService.page(warehousesPageParam));
    }



    @Operation(summary = "获取仓库列表")
    @SaCheckPermission("/biz/warehouses/list")
    @GetMapping("/biz/warehouses/list")
    public CommonResult<List<Warehouses>> list(){
        return  CommonResult.data(warehousesService.queryList());
    }


    /**
     * 添加系统仓库表
     *
     * @author 李治磊
     * @date  2024/07/19 09:37
     */
    @Operation(summary = "添加系统仓库表")
    @CommonLog("添加系统仓库表")
    @SaCheckPermission("/biz/warehouses/add")
    @PostMapping("/biz/warehouses/add")
    public CommonResult<String> add(@RequestBody @Valid WarehousesAddParam warehousesAddParam) {
        warehousesService.add(warehousesAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑系统仓库表
     *
     * @author 李治磊
     * @date  2024/07/19 09:37
     */
    @Operation(summary = "编辑系统仓库表")
    @CommonLog("编辑系统仓库表")
    @SaCheckPermission("/biz/warehouses/edit")
    @PostMapping("/biz/warehouses/edit")
    public CommonResult<String> edit(@RequestBody @Valid WarehousesEditParam warehousesEditParam) {
        warehousesService.edit(warehousesEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除系统仓库表
     *
     * @author 李治磊
     * @date  2024/07/19 09:37
     */
    @Operation(summary = "删除系统仓库表")
    @CommonLog("删除系统仓库表")
    @SaCheckPermission("/biz/warehouses/delete")
    @PostMapping("/biz/warehouses/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<WarehousesIdParam> warehousesIdParamList) {
        warehousesService.delete(warehousesIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取系统仓库表详情
     *
     * @author 李治磊
     * @date  2024/07/19 09:37
     */
    @Operation(summary = "获取系统仓库表详情")
    @SaCheckPermission("/biz/warehouses/detail")
    @GetMapping("/biz/warehouses/detail")
    public CommonResult<Warehouses> detail(@Valid WarehousesIdParam warehousesIdParam) {
        return CommonResult.data(warehousesService.detail(warehousesIdParam));
    }
}
