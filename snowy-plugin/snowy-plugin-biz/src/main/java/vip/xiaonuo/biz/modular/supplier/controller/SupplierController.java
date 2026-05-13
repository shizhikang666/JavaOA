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
package vip.xiaonuo.biz.modular.supplier.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.supplier.param.*;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.supplier.entity.Supplier;
import vip.xiaonuo.biz.modular.supplier.service.SupplierService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 供应商控制器
 *
 * @author 李治磊
 * @date  2024/07/15 17:50
 */
@Tag(name = "供应商控制器")
@RestController
@Validated
public class SupplierController {

    @Resource
    private SupplierService supplierService;

    /**
     * 获取供应商分页
     *
     * @author 李治磊
     * @date  2024/07/15 17:50
     */
    @Operation(summary = "获取供应商分页")
    @SaCheckPermission("/biz/supplier/page")
    @GetMapping("/biz/supplier/page")
    public CommonResult<Page<Supplier>> page(SupplierPageParam supplierPageParam) {
        return CommonResult.data(supplierService.page(supplierPageParam));
    }
    @Operation(summary = "获取供应列表")
    @SaCheckPermission("/biz/supplier/page")
    @GetMapping("/biz/supplier/list")
    public CommonResult<List<Supplier>> list(SupplierPageParam supplierPageParam) {
        return CommonResult.data(supplierService.list(supplierPageParam));
    }
    @Operation(summary = "更具供应商名字查询供应商信息，名字必须长度大于2")
    @SaCheckPermission("/biz/supplier/page")
    @GetMapping("/biz/supplier/list/query/name")
    public CommonResult<List<Supplier>> list( SupplierQueryParam pamram) {
        return CommonResult.data(supplierService.queryListByName(pamram));
    }





    /**
     * 添加供应商
     *
     * @author 李治磊
     * @date  2024/07/15 17:50
     */
    @Operation(summary = "添加供应商")
    @CommonLog("添加供应商")
    @SaCheckPermission("/biz/supplier/add")
    @PostMapping("/biz/supplier/add")
    public CommonResult<String> add(@RequestBody @Valid SupplierAddParam supplierAddParam) {
        supplierService.add(supplierAddParam);
        return CommonResult.ok();
    }








    /**
     * 编辑供应商
     *
     * @author 李治磊
     * @date  2024/07/15 17:50
     */
    @Operation(summary = "编辑供应商")
    @CommonLog("编辑供应商")
    @SaCheckPermission("/biz/supplier/edit")
    @PostMapping("/biz/supplier/edit")
    public CommonResult<String> edit(@RequestBody @Valid SupplierEditParam supplierEditParam) {
        supplierService.edit(supplierEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除供应商
     *
     * @author 李治磊
     * @date  2024/07/15 17:50
     */
    @Operation(summary = "删除供应商")
    @CommonLog("删除供应商")
    @SaCheckPermission("/biz/supplier/delete")
    @PostMapping("/biz/supplier/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<SupplierIdParam> supplierIdParamList) {
        supplierService.delete(supplierIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取供应商详情
     *
     * @author 李治磊
     * @date  2024/07/15 17:50
     */
    @Operation(summary = "获取供应商详情")
    @SaCheckPermission("/biz/supplier/detail")
    @GetMapping("/biz/supplier/detail")
    public CommonResult<Supplier> detail(@Valid SupplierIdParam supplierIdParam) {
        return CommonResult.data(supplierService.detail(supplierIdParam));
    }
}
