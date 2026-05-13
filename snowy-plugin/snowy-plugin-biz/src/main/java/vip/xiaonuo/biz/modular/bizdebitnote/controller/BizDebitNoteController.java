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
package vip.xiaonuo.biz.modular.bizdebitnote.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.bizdebitnote.param.*;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.bizdebitnote.entity.BizDebitNote;
import vip.xiaonuo.biz.modular.bizdebitnote.service.BizDebitNoteService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 借款/代付单控制器
 *
 * @author 李治磊
 * @date  2024/10/29 16:29
 */
@Tag(name = "借款/代付单控制器")
@RestController
@Validated
public class BizDebitNoteController {

    @Resource
    private BizDebitNoteService bizDebitNoteService;

    /**
     * 获取借款/代付单分页
     *
     * @author 李治磊
     * @date  2024/10/29 16:29
     */
    @Operation(summary = "获取借款/代付单分页")
    @SaCheckPermission("/biz/bizdebitnote/page")
    @GetMapping("/biz/bizdebitnote/page")
    public CommonResult<Page<BizDebitNote>> page(BizDebitNotePageParam bizDebitNotePageParam) {
        return CommonResult.data(bizDebitNoteService.page(bizDebitNotePageParam));
    }


    @Operation(summary = "获取借款/代付单列表")
    @SaCheckPermission("/biz/bizdebitnote/list")
    @GetMapping("/biz/bizdebitnote/list")
    public CommonResult<List<BizDebitNote>> list(BizDebitNotePageParam bizDebitNotePageParam) {
        return CommonResult.data(bizDebitNoteService.queryList(bizDebitNotePageParam));
    }

    @Operation(summary = "新增历史借款单")
    @SaCheckPermission("/biz/bizdebitnote/history/add")
    @PostMapping("/biz/bizdebitnote/history/add")
    @CommonLog("新增历史借款单")
    public CommonResult<String> add(@RequestBody @Valid BizDebitNoteHistoryAddParam bizDebitNotePageParam) {
        bizDebitNoteService.add(bizDebitNotePageParam);
        return CommonResult.ok();
    }




    /**
     * 获取借款/代付单详情
     *
     * @author 李治磊
     * @date  2024/10/29 16:29
     */
    @Operation(summary = "获取借款/代付单详情")
    @SaCheckPermission("/biz/bizdebitnote/detail")
    @GetMapping("/biz/bizdebitnote/detail")
    public CommonResult<BizDebitNote> detail(@Valid BizDebitNoteIdParam bizDebitNoteIdParam) {
        return CommonResult.data(bizDebitNoteService.detail(bizDebitNoteIdParam));
    }


    @Operation(summary = "借款款标记已收款")
    @SaCheckPermission("/biz/bizdebitnote/mark/success/edit")
    @CommonLog("借款标记已结算")
    @PostMapping("/biz/bizdebitnote/mark/success/edit")
    public CommonResult<String> editStatus(@RequestBody @Valid BizDebitNoteIdParam param) {
        bizDebitNoteService.markSettlement(param.getId());
        return CommonResult.ok();

    }


    @Operation(summary = "一键批量还款，不走流程")
    @CommonLog("批量还款收账")
    @SaCheckPermission("/biz/bizdebitnote/batchRepayment/edit")
    @PostMapping("/biz/bizdebitnote/batchRepayment/edit")
    public CommonResult<String> batchRepayment(@RequestBody @Valid BizDebitNoteBatchRepaymentParam param){
        bizDebitNoteService.batchRepayment(param);
        return  CommonResult.ok();
    }









}
