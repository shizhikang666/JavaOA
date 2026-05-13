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
package vip.xiaonuo.biz.modular.bizpayroll.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.biz.modular.bizpayroll.param.*;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.bizpayroll.entity.BizPayroll;
import vip.xiaonuo.biz.modular.bizpayroll.service.BizPayrollService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.io.IOException;
import java.util.List;

/**
 * 工资单控制器
 *
 * @author 李治磊
 * @date  2024/11/01 16:58
 */
@Tag(name = "工资单控制器")
@RestController
@Validated
public class BizPayrollController {

    @Resource
    private BizPayrollService bizPayrollService;

    /**
     * 获取工资单分页
     *
     * @author 李治磊
     * @date  2024/11/01 16:58
     */
    @Operation(summary = "获取工资单分页")
    @SaCheckPermission("/biz/bizpayroll/page")
    @GetMapping("/biz/bizpayroll/page")
    public CommonResult<Page<BizPayroll>> page(BizPayrollPageParam bizPayrollPageParam) {
        return CommonResult.data(bizPayrollService.page(bizPayrollPageParam));
    }

    @Operation(summary = "获取当前登录用户的工资单")
    @GetMapping("/biz/bizpayroll/mypage")
    public CommonResult<Page<BizPayroll>> mypage(BizPayrollPageParam bizPayrollPageParam) {
        return CommonResult.data(bizPayrollService.page(bizPayrollPageParam));
    }



    @Operation(summary = "下载工资单导入模板")
    @GetMapping("/biz/bizpayroll/downloadImportTemplate")
    public  void download(HttpServletResponse response) throws IOException {
        bizPayrollService.downloadImportPayrollTemplate(response);
    }

    /**
     * 用户导入
     *
     * @author xuyuxiang
     * @date 2022/4/24 20:00
     */
    @Operation(summary = "工资单导入")
    @CommonLog("工资单导入")
    @PostMapping("/biz/bizpayroll/import")
    public CommonResult<JSONObject> importUser(@RequestPart("file") MultipartFile file, String orgId) {
        return CommonResult.data(bizPayrollService.importPayroll(file,orgId));
    }



    @Operation(summary = "导出工资单")
    @SaCheckPermission("/biz/bizpayroll/export")
    @GetMapping(value = "/biz/bizpayroll/export", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public void export(BizPayrollQueryParam param, HttpServletResponse response) throws IOException {
        bizPayrollService.export(param, response);
    }




    /**
     * 添加工资单
     * @author 李治磊
     * @date  2024/11/01 16:58
     */
    @Operation(summary = "生成工资单")
    @CommonLog("生成工资单")
    @SaCheckPermission("/biz/bizpayroll/generate/add")
    @PostMapping("/biz/bizpayroll/generate/add")
    public CommonResult<String> add(@RequestBody @Valid BizPayrollGenerateParam bizPayrollGenerateParam) {
        bizPayrollService.generate(bizPayrollGenerateParam);

        return CommonResult.ok();
    }

    /**
     * 编辑工资单
     *
     * @author 李治磊
     * @date  2024/11/01 16:58
     */
    @Operation(summary = "编辑工资单")
    @CommonLog("编辑工资单")
    @SaCheckPermission("/biz/bizpayroll/edit")
    @PostMapping("/biz/bizpayroll/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizPayrollEditParam bizPayrollEditParam) {
        bizPayrollService.edit(bizPayrollEditParam);
        return CommonResult.ok();
    }

    @Operation(summary = "批量编辑工资单")
    @CommonLog("批量编辑工资单")
    @SaCheckPermission("/biz/bizpayroll/bath/edit")
    @PostMapping("/biz/bizpayroll/bath/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizPayrollBathEditParam param) {
        bizPayrollService.bathEdit(param);
        return CommonResult.ok();
    }


    /**
     * 删除工资单
     *
     * @author 李治磊
     * @date  2024/11/01 16:58
     */
    @Operation(summary = "删除工资单")
    @CommonLog("删除工资单")
    @SaCheckPermission("/biz/bizpayroll/delete")
    @PostMapping("/biz/bizpayroll/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizPayrollIdParam> bizPayrollIdParamList) {
        bizPayrollService.delete(bizPayrollIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取工资单详情
     *
     * @author 李治磊
     * @date  2024/11/01 16:58
     */
    @Operation(summary = "获取工资单详情")
    @SaCheckPermission("/biz/bizpayroll/detail")
    @GetMapping("/biz/bizpayroll/detail")
    public CommonResult<BizPayroll> detail(@Valid BizPayrollIdParam bizPayrollIdParam) {
        return CommonResult.data(bizPayrollService.detail(bizPayrollIdParam));
    }
}
