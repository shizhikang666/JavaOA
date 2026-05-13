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
package vip.xiaonuo.biz.modular.bizcollectionreceipt.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.bizcollectionreceipt.param.*;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.bizcollectionreceipt.entity.BizCollectionReceipt;
import vip.xiaonuo.biz.modular.bizcollectionreceipt.service.BizCollectionReceiptService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 代收款单控制器
 *
 * @author 李治磊
 * @date  2024/10/29 13:50
 */
@Tag(name = "代收款单控制器")
@RestController
@Validated
public class BizCollectionReceiptController {

    @Resource
    private BizCollectionReceiptService bizCollectionReceiptService;

    /**
     * 获取代收款单分页
     *
     * @author 李治磊
     * @date  2024/10/29 13:50
     */
    @Operation(summary = "获取代收款单分页")
    @SaCheckPermission("/biz/bizcollectionreceipt/page")
    @GetMapping("/biz/bizcollectionreceipt/page")
    public CommonResult<Page<BizCollectionReceipt>> page(BizCollectionReceiptPageParam bizCollectionReceiptPageParam) {
        return CommonResult.data(bizCollectionReceiptService.page(bizCollectionReceiptPageParam));
    }

    @Operation(summary = "获取代收款单列表")
    @SaCheckPermission("/biz/bizcollectionreceipt/list")
    @GetMapping("/biz/bizcollectionreceipt/list")
    public CommonResult<List<BizCollectionReceipt>> list(BizCollectionReceiptPageParam bizCollectionReceiptPageParam) {
        return CommonResult.data(bizCollectionReceiptService.queryList(bizCollectionReceiptPageParam));
    }


    @Operation(summary = "获取代收款单分页")
    @SaCheckPermission("/biz/bizcollectionreceipt/mark/success/edit")
    @CommonLog("标记已结算")
    @PostMapping("/biz/bizcollectionreceipt/mark/success/edit")
    public CommonResult<String> editStatus(@RequestBody @Valid BizCollectionReceiptIdParam param) {
        bizCollectionReceiptService.markSettlement(param.getId());
        return CommonResult.ok();

    }

    @Operation(summary = "批量支出归还代收款")
    @SaCheckPermission("/biz/bizcollectionreceipt/batchExpenditure/edit")
    @CommonLog("批量支出归还代收款")
    @PostMapping("/biz/bizcollectionreceipt/batchExpenditure/edit")
    public CommonResult<String> batchExpenditure(@RequestBody @Valid BizCollectionReceiptBatchExpenditure param) {
        bizCollectionReceiptService.batchExpenditure(param);
        return CommonResult.ok();

    }





    /**
     * 添加代收款单
     *
     * @author 李治磊
     * @date  2024/10/29 13:50
     */
//    @Operation(summary = "添加代收款单")
//    @CommonLog("添加代收款单")
//    @SaCheckPermission("/biz/bizcollectionreceipt/add")
//    @PostMapping("/biz/bizcollectionreceipt/add")
//    public CommonResult<String> add(@RequestBody @Valid BizCollectionReceiptAddParam bizCollectionReceiptAddParam) {
//        bizCollectionReceiptService.add(bizCollectionReceiptAddParam);
//        return CommonResult.ok();
//    }

    /**
     * 编辑代收款单
     *
     * @author 李治磊
     * @date  2024/10/29 13:50
     */
//    @Operation(summary = "编辑代收款单")
//    @CommonLog("编辑代收款单")
//    @SaCheckPermission("/biz/bizcollectionreceipt/edit")
//    @PostMapping("/biz/bizcollectionreceipt/edit")
//    public CommonResult<String> edit(@RequestBody @Valid BizCollectionReceiptEditParam bizCollectionReceiptEditParam) {
//        bizCollectionReceiptService.edit(bizCollectionReceiptEditParam);
//        return CommonResult.ok();
//    }

    /**
     * 删除代收款单
     *
     * @author 李治磊
     * @date  2024/10/29 13:50
     */
//    @Operation(summary = "删除代收款单")
//    @CommonLog("删除代收款单")
//    @SaCheckPermission("/biz/bizcollectionreceipt/delete")
//    @PostMapping("/biz/bizcollectionreceipt/delete")
//    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
//                                                   List<BizCollectionReceiptIdParam> bizCollectionReceiptIdParamList) {
//        bizCollectionReceiptService.delete(bizCollectionReceiptIdParamList);
//        return CommonResult.ok();
//    }

    /**
     * 获取代收款单详情
     *
     * @author 李治磊
     * @date  2024/10/29 13:50
     */
//    @Operation(summary = "获取代收款单详情")
//    @SaCheckPermission("/biz/bizcollectionreceipt/detail")
//    @GetMapping("/biz/bizcollectionreceipt/detail")
//    public CommonResult<BizCollectionReceipt> detail(@Valid BizCollectionReceiptIdParam bizCollectionReceiptIdParam) {
//        return CommonResult.data(bizCollectionReceiptService.detail(bizCollectionReceiptIdParam));
//    }
}
