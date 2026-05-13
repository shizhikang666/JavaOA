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
package vip.xiaonuo.biz.modular.bizhistoryexcel.controller;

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
import vip.xiaonuo.biz.modular.bizhistoryexcel.entity.BizHistoryExcel;
import vip.xiaonuo.biz.modular.bizhistoryexcel.param.BizHistoryExcelAddParam;
import vip.xiaonuo.biz.modular.bizhistoryexcel.param.BizHistoryExcelEditParam;
import vip.xiaonuo.biz.modular.bizhistoryexcel.param.BizHistoryExcelIdParam;
import vip.xiaonuo.biz.modular.bizhistoryexcel.param.BizHistoryExcelPageParam;
import vip.xiaonuo.biz.modular.bizhistoryexcel.service.BizHistoryExcelService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 历史EXCLE数据表控制器
 *
 * @author 李治磊
 * @date  2026/01/08 17:54
 */
@Tag(name = "历史EXCLE数据表控制器")
@RestController
@Validated
public class BizHistoryExcelController {

    @Resource
    private BizHistoryExcelService bizHistoryExcelService;

    /**
     * 获取历史EXCLE数据表分页
     *
     * @author 李治磊
     * @date  2026/01/08 17:54
     */
    @Operation(summary = "获取历史EXCLE数据表分页")
    @SaCheckPermission("/biz/bizhistoryexcel/page")
    @GetMapping("/biz/bizhistoryexcel/page")
    public CommonResult<Page<BizHistoryExcel>> page(BizHistoryExcelPageParam bizHistoryExcelPageParam) {
        return CommonResult.data(bizHistoryExcelService.page(bizHistoryExcelPageParam));
    }

    /**
     * 添加历史EXCLE数据表
     *
     * @author 李治磊
     * @date  2026/01/08 17:54
     */
    @Operation(summary = "添加历史EXCLE数据表")
    @CommonLog("添加历史EXCLE数据表")
    @SaCheckPermission("/biz/bizhistoryexcel/add")
    @PostMapping("/biz/bizhistoryexcel/add")
    public CommonResult<String> add(@RequestBody @Valid BizHistoryExcelAddParam bizHistoryExcelAddParam) {
        bizHistoryExcelService.add(bizHistoryExcelAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑历史EXCLE数据表
     *
     * @author 李治磊
     * @date  2026/01/08 17:54
     */
    @Operation(summary = "编辑历史EXCLE数据表")
    @CommonLog("编辑历史EXCLE数据表")
    @SaCheckPermission("/biz/bizhistoryexcel/edit")
    @PostMapping("/biz/bizhistoryexcel/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizHistoryExcelEditParam bizHistoryExcelEditParam) {
        bizHistoryExcelService.edit(bizHistoryExcelEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除历史EXCLE数据表
     *
     * @author 李治磊
     * @date  2026/01/08 17:54
     */
    @Operation(summary = "删除历史EXCLE数据表")
    @CommonLog("删除历史EXCLE数据表")
    @SaCheckPermission("/biz/bizhistoryexcel/delete")
    @PostMapping("/biz/bizhistoryexcel/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizHistoryExcelIdParam> bizHistoryExcelIdParamList) {
        bizHistoryExcelService.delete(bizHistoryExcelIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取历史EXCLE数据表详情
     *
     * @author 李治磊
     * @date  2026/01/08 17:54
     */
    @Operation(summary = "获取历史EXCLE数据表详情")
    @SaCheckPermission("/biz/bizhistoryexcel/detail")
    @GetMapping("/biz/bizhistoryexcel/detail")
    public CommonResult<BizHistoryExcel> detail(@Valid BizHistoryExcelIdParam bizHistoryExcelIdParam) {
        return CommonResult.data(bizHistoryExcelService.detail(bizHistoryExcelIdParam));
    }
}
