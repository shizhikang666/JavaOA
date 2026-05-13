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
package vip.xiaonuo.biz.modular.settlementaccount.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.param.BizExpenditureRecordAddParam;
import vip.xiaonuo.biz.modular.settlementaccount.param.*;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.settlementaccount.entity.SettlementAccount;
import vip.xiaonuo.biz.modular.settlementaccount.service.SettlementAccountService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 结算账户表控制器
 *
 * @author 系统
 * @date  2024/07/10 09:12
 */
@Tag(name = "结算账户表控制器")
@RestController
@Validated
public class SettlementAccountController {

    @Resource
    private SettlementAccountService settlementAccountService;

    /**
     * 获取结算账户表分页
     *
     * @author 系统
     * @date  2024/07/10 09:12
     */
    @Operation(summary = "获取结算账户表分页")
    @SaCheckPermission("/biz/settlementaccount/page")
    @GetMapping("/biz/settlementaccount/page")
    public CommonResult<Page<SettlementAccount>> page(SettlementAccountPageParam settlementAccountPageParam) {
        return CommonResult.data(settlementAccountService.page(settlementAccountPageParam));
    }


    @Operation(summary = "获取所有启用的结算账户")
    @SaCheckPermission("/biz/settlementaccount/page")
    @GetMapping("/biz/settlementaccount/list")
    public  CommonResult<List<SettlementAccount>> list(){
        return  CommonResult.data(settlementAccountService.queryEnableList());
    }


    @Operation(summary = "快速添加支出记录")
    @SaCheckPermission("/biz/settlementaccount/expenses/add")
    @PostMapping("/biz/settlementaccount/expenses/add")
    public CommonResult<String> expenses(@RequestBody @Valid SettlementAccountCorrectParam param){

        settlementAccountService.SettlementAccountCorrectExpenses(param);


        return  CommonResult.ok();
    }


    @Operation(summary = "快速添加收入记录")
    @SaCheckPermission("/biz/settlementaccount/payment/add")
    @PostMapping("/biz/settlementaccount/payment/add")
    public CommonResult<String> income(@RequestBody @Valid SettlementAccountCorrectParam param){

        settlementAccountService.SettlementAccountCorrectIncome(param);


        return  CommonResult.ok();
    }










    @Operation(summary = "同公司账号快速转账")
    @SaCheckPermission("/biz/settlementaccount/transfer/add")
    @PostMapping("/biz/settlementaccount/transfer/add")
    public CommonResult<String> income(@RequestBody @Valid SettlementAccountTransferParam param){

//        settlementAccountService.SettlementAccountCorrectIncome(param);

        settlementAccountService.transfer(param);

        return  CommonResult.ok();
    }






    /**
     * 添加结算账户表
     *
     * @author 系统
     * @date  2024/07/10 09:12
     */
    @Operation(summary = "添加结算账户表")
    @CommonLog("添加结算账户表")
    @SaCheckPermission("/biz/settlementaccount/add")
    @PostMapping("/biz/settlementaccount/add")
    public CommonResult<String> add(@RequestBody @Valid SettlementAccountAddParam settlementAccountAddParam) {
        settlementAccountService.add(settlementAccountAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑结算账户表
     *
     * @author 系统
     * @date  2024/07/10 09:12
     */
    @Operation(summary = "编辑结算账户表")
    @CommonLog("编辑结算账户表")
    @SaCheckPermission("/biz/settlementaccount/edit")
    @PostMapping("/biz/settlementaccount/edit")
    public CommonResult<String> edit(@RequestBody @Valid SettlementAccountEditParam settlementAccountEditParam) {
        settlementAccountService.edit(settlementAccountEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除结算账户表
     *
     * @author 系统
     * @date  2024/07/10 09:12
     */
//    @Operation(summary = "删除结算账户表")
//    @CommonLog("删除结算账户表")
//    @SaCheckPermission("/biz/settlementaccount/delete")
//    @PostMapping("/biz/settlementaccount/delete")
//    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
//                                                   List<SettlementAccountIdParam> settlementAccountIdParamList) {
//        settlementAccountService.delete(settlementAccountIdParamList);
//        return CommonResult.ok();
//    }

    /**
     * 获取结算账户表详情
     *
     * @author 系统
     * @date  2024/07/10 09:12
     */
    @Operation(summary = "获取结算账户表详情")
    @SaCheckPermission("/biz/settlementaccount/detail")
    @GetMapping("/biz/settlementaccount/detail")
    public CommonResult<SettlementAccount> detail(@Valid SettlementAccountIdParam settlementAccountIdParam) {
        return CommonResult.data(settlementAccountService.detail(settlementAccountIdParam));
    }


    @Operation(summary = "更具结算账户id获取结算账户名称")
    @GetMapping("/biz/settlementaccount/queryName")
    public CommonResult<String> queryName(@Valid SettlementAccountIdParam settlementAccountIdParam) {
        return CommonResult.data(settlementAccountService.queryName(settlementAccountIdParam));
    }





    @Operation(summary = "启用禁用结算账户")
    @PostMapping("/biz/settlementaccount/edit/status")
    @SaCheckPermission(value = {"/biz/settlementaccount/edit/status","/biz/settlementaccount/edit"},mode = SaMode.OR)
    public CommonResult<String> enable(@RequestBody @Valid SettlementAccountEditParam settlementAccountEditParam) {
        settlementAccountService.updateSettlementAccountStatus(settlementAccountEditParam);
        return  CommonResult.ok();

    }


}
