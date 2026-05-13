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
package vip.xiaonuo.biz.modular.bizleaveapplication.controller;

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
import vip.xiaonuo.biz.modular.bizleaveapplication.entity.BizLeaveApplication;
import vip.xiaonuo.biz.modular.bizleaveapplication.param.BizLeaveApplicationAddParam;
import vip.xiaonuo.biz.modular.bizleaveapplication.param.BizLeaveApplicationEditParam;
import vip.xiaonuo.biz.modular.bizleaveapplication.param.BizLeaveApplicationIdParam;
import vip.xiaonuo.biz.modular.bizleaveapplication.param.BizLeaveApplicationPageParam;
import vip.xiaonuo.biz.modular.bizleaveapplication.service.BizLeaveApplicationService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 请假出差单控制器
 *
 * @author 李治磊
 * @date  2024/10/30 16:38
 */
@Tag(name = "请假出差单控制器")
@RestController
@Validated
public class BizLeaveApplicationController {

    @Resource
    private BizLeaveApplicationService bizLeaveApplicationService;

    /**
     * 获取请假出差单分页
     *
     * @author 李治磊
     * @date  2024/10/30 16:38
     */
    @Operation(summary = "获取请假出差单分页")
    @SaCheckPermission("/biz/bizleaveapplication/page")
    @GetMapping("/biz/bizleaveapplication/page")
    public CommonResult<Page<BizLeaveApplication>> page(BizLeaveApplicationPageParam bizLeaveApplicationPageParam) {
        return CommonResult.data(bizLeaveApplicationService.page(bizLeaveApplicationPageParam));
    }

    @Operation(summary = "获取当前登录用户的请假出差单分页")
    @GetMapping("/biz/bizleaveapplication/my/page")
    public CommonResult<Page<BizLeaveApplication>> myPage(BizLeaveApplicationPageParam bizLeaveApplicationPageParam) {
        return CommonResult.data(bizLeaveApplicationService.myPage(bizLeaveApplicationPageParam));
    }



    /**
     * 添加请假出差单
     *
     * @author 李治磊
     * @date  2024/10/30 16:38
     */
//    @Operation(summary = "添加请假出差单")
//    @CommonLog("添加请假出差单")
//    @SaCheckPermission("/biz/bizleaveapplication/add")
//    @PostMapping("/biz/bizleaveapplication/add")
//    public CommonResult<String> add(@RequestBody @Valid BizLeaveApplicationAddParam bizLeaveApplicationAddParam) {
//        bizLeaveApplicationService.add(bizLeaveApplicationAddParam);
//        return CommonResult.ok();
//    }

    /**
     * 编辑请假出差单
     *
     * @author 李治磊
     * @date  2024/10/30 16:38
     */
    @Operation(summary = "编辑请假出差单")
    @CommonLog("编辑请假出差单")
    @SaCheckPermission("/biz/bizleaveapplication/edit")
    @PostMapping("/biz/bizleaveapplication/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizLeaveApplicationEditParam bizLeaveApplicationEditParam) {
        bizLeaveApplicationService.edit(bizLeaveApplicationEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除请假出差单
     *
     * @author 李治磊
     * @date  2024/10/30 16:38
     */
    @Operation(summary = "删除请假出差单")
    @CommonLog("删除请假出差单")
    @SaCheckPermission("/biz/bizleaveapplication/delete")
    @PostMapping("/biz/bizleaveapplication/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizLeaveApplicationIdParam> bizLeaveApplicationIdParamList) {
        bizLeaveApplicationService.delete(bizLeaveApplicationIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取请假出差单详情
     *
     * @author 李治磊
     * @date  2024/10/30 16:38
     */
    @Operation(summary = "获取请假出差单详情")
    @SaCheckPermission("/biz/bizleaveapplication/detail")
    @GetMapping("/biz/bizleaveapplication/detail")
    public CommonResult<BizLeaveApplication> detail(@Valid BizLeaveApplicationIdParam bizLeaveApplicationIdParam) {
        return CommonResult.data(bizLeaveApplicationService.detail(bizLeaveApplicationIdParam));
    }




}
