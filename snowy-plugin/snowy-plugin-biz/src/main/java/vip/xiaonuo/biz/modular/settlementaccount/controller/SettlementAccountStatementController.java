package vip.xiaonuo.biz.modular.settlementaccount.controller;/*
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


import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.settlementaccount.entity.SettlementAccountStatement;
import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountIdParam;
import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountStatementPageParam;
import vip.xiaonuo.biz.modular.settlementaccount.param.SettlementAccountStatementQueryParam;
import vip.xiaonuo.biz.modular.settlementaccount.service.SettlementAccountStatementService;
import vip.xiaonuo.common.pojo.CommonResult;



import jakarta.annotation.Resource;

import java.util.List;

/**
 * 账户流水表控制器
 *
 * @author 李治磊
 * @date  2024/08/22 16:57
 */
@Tag(name = "账户流水表控制器")
@RestController
@Validated
public class SettlementAccountStatementController {

    @Resource
    private SettlementAccountStatementService settlementAccountStatementService;

    /**
     * 获取账户流水表分页
     *
     * @author 李治磊
     * @date  2024/08/22 16:57
     */
    @Operation(summary = "获取账户流水信息分页")
    @SaCheckPermission("/biz/settlementaccountpayment/page")
    @GetMapping("/biz/settlementaccountpayment/page")
    public CommonResult<Page<SettlementAccountStatement>> page(SettlementAccountStatementPageParam bizSettlementAccountPaymentPageParam) {
        return CommonResult.data(settlementAccountStatementService.page(bizSettlementAccountPaymentPageParam));
    }


    @Operation(summary = "获取账户流水信息列表")
    @SaCheckPermission("/biz/settlementaccountpayment/list")
    @GetMapping("/biz/settlementaccountpayment/list")
    public CommonResult<List<SettlementAccountStatement>> list(SettlementAccountStatementQueryParam param) {
        return CommonResult.data(settlementAccountStatementService.queryList(param));
    }



}
