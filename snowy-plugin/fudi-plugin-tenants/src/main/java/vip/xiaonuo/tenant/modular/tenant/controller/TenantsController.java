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
package vip.xiaonuo.tenant.modular.tenant.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaCheckSafe;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.enums.CommonExceptionEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.pojo.CommonResult;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import vip.xiaonuo.tenant.modular.tenant.entity.Tenants;
import vip.xiaonuo.tenant.modular.tenant.enums.TenantsExceptionEnum;
import vip.xiaonuo.tenant.modular.tenant.param.TenantsAddParam;
import vip.xiaonuo.tenant.modular.tenant.param.TenantsEditParam;
import vip.xiaonuo.tenant.modular.tenant.param.TenantsIdParam;
import vip.xiaonuo.tenant.modular.tenant.param.TenantsPageParam;
import vip.xiaonuo.tenant.modular.tenant.service.TenantsService;

import java.util.List;

/**
 * 租户表控制器
 *
 * @author 李治磊
 * @date  2024/07/03 13:39
 */
@Tag(name = "租户表控制器")
@RestController
@Validated
public class TenantsController {

    @Resource
    private TenantsService tenantsService;

    /**
     * 获取租户表分页
     *
     * @author 李治磊
     * @date  2024/07/03 13:39
     */
    @Operation(summary = "获取租户表分页")
    @GetMapping("/tenants/tenant/page")
    public CommonResult<Page<Tenants>> page(TenantsPageParam tenantsPageParam) {
        return CommonResult.data(tenantsService.page(tenantsPageParam));
    }




    /**
     * 添加租户表
     *
     * @author 李治磊
     * @date  2024/07/03 13:39
     */
    @Operation(summary = "添加租户表")
    @CommonLog("添加租户表")
    @PostMapping("/tenants/tenant/add")
    public CommonResult<String> add(@RequestBody @Valid TenantsAddParam tenantsAddParam) {
        tenantsService.add(tenantsAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑租户表
     *
     * @author 李治磊
     * @date  2024/07/03 13:39
     */
    @Operation(summary = "编辑租户表")
    @CommonLog("编辑租户表")
    @PostMapping("/tenants/tenant/edit")
    public CommonResult<String> edit(@RequestBody @Valid TenantsEditParam tenantsEditParam) {
        tenantsService.edit(tenantsEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除租户表
     *
     * @author 李治磊
     * @date  2024/07/03 13:39
     */
    @Operation(summary = "删除租户表")
    @CommonLog("删除租户表")
    @PostMapping("/tenants/tenant/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<TenantsIdParam> tenantsIdParamList) {

        if(!StpUtil.isSafe("tenants")) {
            throw  new CommonException(CommonExceptionEnum.ERROR408.getCode(),CommonExceptionEnum.ERROR408.getMessage(),"tenants");
        }



        tenantsService.delete(tenantsIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取租户表详情
     *
     * @author 李治磊
     * @date  2024/07/03 13:39
     */
    @Operation(summary = "获取租户表详情")
    @GetMapping("/tenants/tenant/detail")
    public CommonResult<Tenants> detail(@Valid TenantsIdParam tenantsIdParam) {
        return CommonResult.data(tenantsService.detail(tenantsIdParam));
    }
}
