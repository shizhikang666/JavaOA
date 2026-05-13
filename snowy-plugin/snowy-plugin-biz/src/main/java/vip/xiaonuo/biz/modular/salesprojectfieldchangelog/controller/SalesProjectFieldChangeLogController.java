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
package vip.xiaonuo.biz.modular.salesprojectfieldchangelog.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.salesprojectfieldchangelog.entity.SalesProjectFieldChangeLog;
import vip.xiaonuo.biz.modular.salesprojectfieldchangelog.param.SalesProjectFieldChangeLogAddParam;
import vip.xiaonuo.biz.modular.salesprojectfieldchangelog.param.SalesProjectFieldChangeLogEditParam;
import vip.xiaonuo.biz.modular.salesprojectfieldchangelog.param.SalesProjectFieldChangeLogIdParam;
import vip.xiaonuo.biz.modular.salesprojectfieldchangelog.param.SalesProjectFieldChangeLogPageParam;
import vip.xiaonuo.biz.modular.salesprojectfieldchangelog.service.SalesProjectFieldChangeLogService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 销售项目字段变更日志表控制器
 *
 * @author 李治磊
 * @date  2026/01/26 16:57
 */
@Tag(name = "销售项目字段变更日志表控制器")
@RestController
@Validated
public class SalesProjectFieldChangeLogController {

    @Resource
    private SalesProjectFieldChangeLogService salesProjectFieldChangeLogService;

    /**
     * 获取销售项目字段变更日志表分页
     *
     * @author 李治磊
     * @date  2026/01/26 16:57
     */
    @Operation(summary = "获取销售项目字段变更日志表分页")
    @SaCheckPermission("/biz/salesprojectfieldchangelog/page")
    @GetMapping("/biz/salesprojectfieldchangelog/page")
    public CommonResult<Page<SalesProjectFieldChangeLog>> page(SalesProjectFieldChangeLogPageParam salesProjectFieldChangeLogPageParam) {
        return CommonResult.data(salesProjectFieldChangeLogService.page(salesProjectFieldChangeLogPageParam));
    }

    /**
     * 添加销售项目字段变更日志表
     *
     * @author 李治磊
     * @date  2026/01/26 16:57
     */
    @Operation(summary = "添加销售项目字段变更日志表")
    @CommonLog("添加销售项目字段变更日志表")
    @SaCheckPermission("/biz/salesprojectfieldchangelog/add")
    @PostMapping("/biz/salesprojectfieldchangelog/add")
    public CommonResult<String> add(@RequestBody @Valid SalesProjectFieldChangeLogAddParam salesProjectFieldChangeLogAddParam) {
        salesProjectFieldChangeLogService.add(salesProjectFieldChangeLogAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑销售项目字段变更日志表
     *
     * @author 李治磊
     * @date  2026/01/26 16:57
     */
    @Operation(summary = "编辑销售项目字段变更日志表")
    @CommonLog("编辑销售项目字段变更日志表")
    @SaCheckPermission("/biz/salesprojectfieldchangelog/edit")
    @PostMapping("/biz/salesprojectfieldchangelog/edit")
    public CommonResult<String> edit(@RequestBody @Valid SalesProjectFieldChangeLogEditParam salesProjectFieldChangeLogEditParam) {
        salesProjectFieldChangeLogService.edit(salesProjectFieldChangeLogEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除销售项目字段变更日志表
     *
     * @author 李治磊
     * @date  2026/01/26 16:57
     */
    @Operation(summary = "删除销售项目字段变更日志表")
    @CommonLog("删除销售项目字段变更日志表")
    @SaCheckPermission("/biz/salesprojectfieldchangelog/delete")
    @PostMapping("/biz/salesprojectfieldchangelog/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<SalesProjectFieldChangeLogIdParam> salesProjectFieldChangeLogIdParamList) {
        salesProjectFieldChangeLogService.delete(salesProjectFieldChangeLogIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取销售项目字段变更日志表详情
     *
     * @author 李治磊
     * @date  2026/01/26 16:57
     */
    @Operation(summary = "获取销售项目字段变更日志表详情")
    @SaCheckPermission("/biz/salesprojectfieldchangelog/detail")
    @GetMapping("/biz/salesprojectfieldchangelog/detail")
    public CommonResult<SalesProjectFieldChangeLog> detail(@Valid SalesProjectFieldChangeLogIdParam salesProjectFieldChangeLogIdParam) {
        return CommonResult.data(salesProjectFieldChangeLogService.detail(salesProjectFieldChangeLogIdParam));
    }
}
