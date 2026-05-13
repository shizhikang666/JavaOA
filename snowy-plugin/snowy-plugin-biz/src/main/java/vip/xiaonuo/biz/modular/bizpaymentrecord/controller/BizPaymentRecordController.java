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
package vip.xiaonuo.biz.modular.bizpaymentrecord.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.bizpaymentrecord.param.*;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.bizpaymentrecord.entity.BizPaymentRecord;
import vip.xiaonuo.biz.modular.bizpaymentrecord.service.BizPaymentRecordService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 收入记录表控制器
 *
 * @author 李治磊
 * @date  2024/09/12 13:41
 */
@Tag(name = "收入记录表控制器")
@RestController
@Validated
public class BizPaymentRecordController {

    @Resource
    private BizPaymentRecordService bizPaymentRecordService;

    /**
     * 获取收入记录表分页
     *
     * @author 李治磊
     * @date  2024/09/12 13:41
     */
    @Operation(summary = "获取收入记录表分页")
    @SaCheckPermission("/biz/bizpaymentrecord/page")
    @GetMapping("/biz/bizpaymentrecord/page")
    public CommonResult<Page<BizPaymentRecord>> page(BizPaymentRecordPageParam bizPaymentRecordPageParam) {
        return CommonResult.data(bizPaymentRecordService.page(bizPaymentRecordPageParam));
    }

    @Operation(summary = "获取收入记录表列表")
    @SaCheckPermission("/biz/bizpaymentrecord/listdetails")
    @GetMapping("/biz/bizpaymentrecord/listdetails")
    public CommonResult<List<BizPaymentRecord>> list(BizPaymentRecordPageParam bizPaymentRecordPageParam) {
        return CommonResult.data(bizPaymentRecordService.list(bizPaymentRecordPageParam));
    }
    @Operation(summary = "获取收入记录表列表")
    @SaCheckPermission("/biz/bizpaymentrecord/list")
    @GetMapping("/biz/bizpaymentrecord/list")
    public CommonResult<List<BizPaymentRecord>> page(BizPaymentRecordQueryParam param) {
        return CommonResult.data(bizPaymentRecordService.queryList(param));
    }

    @Operation(summary = "修正收入记录")
    @SaCheckPermission("/biz/bizpaymentrecord/edit")
    @PostMapping("/biz/bizpaymentrecord/edit")
    public CommonResult<String> edit(@RequestBody @Valid  BizPaymentRecordEditParam param) {
        bizPaymentRecordService.edit(param);
        return CommonResult.ok();
    }


    @Operation(summary = "切换记录结算账户记录所在账户")
    @SaCheckPermission("/biz/bizpaymentrecord/edit/account")
    @PostMapping("/biz/bizpaymentrecord/edit/account")
    public CommonResult<String> edit(@RequestBody @Valid BizPaymentRecordEditAccountParam param) {
        bizPaymentRecordService.editAccount(param);
        return CommonResult.ok();
    }




}
