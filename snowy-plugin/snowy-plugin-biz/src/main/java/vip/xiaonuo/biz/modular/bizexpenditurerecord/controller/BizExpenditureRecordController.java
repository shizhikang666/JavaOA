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
package vip.xiaonuo.biz.modular.bizexpenditurerecord.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.param.*;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.entity.BizExpenditureRecord;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.service.BizExpenditureRecordService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 支出记录表控制器
 *
 * @author 李治磊
 * @date  2024/09/14 09:53
 */
@Tag(name = "支出记录表控制器")
@RestController
@Validated
public class BizExpenditureRecordController {

    @Resource
    private BizExpenditureRecordService bizExpenditureRecordService;

    /**
     * 获取支出记录表分页
     *
     * @author 李治磊
     * @date  2024/09/14 09:53
     */
    @Operation(summary = "获取支出记录表分页")
    @SaCheckPermission("/biz/bizexpenditurerecord/page")
    @GetMapping("/biz/bizexpenditurerecord/page")
    public CommonResult<Page<BizExpenditureRecord>> page(BizExpenditureRecordPageParam bizExpenditureRecordPageParam) {
        return CommonResult.data(bizExpenditureRecordService.page(bizExpenditureRecordPageParam));
    }


    @Operation(summary = "详细查询支出记录表集合")
    @SaCheckPermission("/biz/bizexpenditurerecord/listDetails")
    @GetMapping("/biz/bizexpenditurerecord/listDetails")
    public CommonResult<List<BizExpenditureRecord>> list(BizExpenditureRecordPageParam bizExpenditureRecordPageParam) {
        return CommonResult.data(bizExpenditureRecordService.list(bizExpenditureRecordPageParam));
    }


    /**
     * 获取支出记录表详情
     *
     * @author 李治磊
     * @date  2024/09/14 09:53
     */
    @Operation(summary = "获取支出记录表详情")
    @SaCheckPermission("/biz/bizexpenditurerecord/detail")
    @GetMapping("/biz/bizexpenditurerecord/detail")
    public CommonResult<BizExpenditureRecord> detail(@Valid BizExpenditureRecordIdParam bizExpenditureRecordIdParam) {
        return CommonResult.data(bizExpenditureRecordService.detail(bizExpenditureRecordIdParam));
    }


    @Operation(summary = "查询支出记录")
    @SaCheckPermission("/biz/bizexpenditurerecord/list")
    @GetMapping("/biz/bizexpenditurerecord/list")
    public CommonResult<List<BizExpenditureRecord>> detail(@Valid BizExpenditureRecordQueryParam param) {
        return CommonResult.data(bizExpenditureRecordService.queryEntityList(param));
    }

    @Operation(summary = "修正支出记录")
    @SaCheckPermission("/biz/bizexpenditurerecord/edit")
    @PostMapping("/biz/bizexpenditurerecord/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizExpenditureRecordEditParam param) {
        bizExpenditureRecordService.edit(param);
        return CommonResult.ok();
    }

    @Operation(summary = "切换支出记录所在的账户")
    @SaCheckPermission("/biz/bizexpenditurerecord/edit/account")
    @PostMapping("/biz/bizexpenditurerecord/edit/account")
    public CommonResult<String> edit(@RequestBody @Valid BizExpenditureRecordEditAccountParam param) {
        bizExpenditureRecordService.editAccount(param);
        return CommonResult.ok();
    }


}
