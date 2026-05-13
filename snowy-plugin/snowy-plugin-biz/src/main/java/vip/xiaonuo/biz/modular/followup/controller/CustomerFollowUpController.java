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
package vip.xiaonuo.biz.modular.followup.controller;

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
import vip.xiaonuo.biz.modular.followup.entity.CustomerFollowUp;
import vip.xiaonuo.biz.modular.followup.param.CustomerFollowUpAddParam;
import vip.xiaonuo.biz.modular.followup.param.CustomerFollowUpEditParam;
import vip.xiaonuo.biz.modular.followup.param.CustomerFollowUpIdParam;
import vip.xiaonuo.biz.modular.followup.param.CustomerFollowUpPageParam;
import vip.xiaonuo.biz.modular.followup.service.CustomerFollowUpService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 客户跟踪记录控制器
 *
 * @author 李治磊
 * @date  2024/07/24 18:10
 */
@Tag(name = "客户跟踪记录控制器")
@RestController
@Validated
public class CustomerFollowUpController {

    @Resource
    private CustomerFollowUpService customerFollowUpService;




    /**
     * 获取客户跟踪记录分页
     *
     * @author 李治磊
     * @date  2024/07/24 18:10
     */
    @Operation(summary = "获取客户跟踪记录分页")
    @SaCheckPermission("/biz/customerfollowup/page")
    @GetMapping("/biz/customerfollowup/page")
    public CommonResult<Page<CustomerFollowUp>> page(CustomerFollowUpPageParam customerFollowUpPageParam) {
        return CommonResult.data(customerFollowUpService.page(customerFollowUpPageParam));
    }



    /**
     * 添加客户跟踪记录
     *
     * @author 李治磊
     * @date  2024/07/24 18:10
     */
    @Operation(summary = "添加客户跟踪记录")
    @CommonLog("添加客户跟踪记录")
    @SaCheckPermission("/biz/customerfollowup/add")
    @PostMapping("/biz/customerfollowup/add")
    public CommonResult<String> add(@RequestBody @Valid CustomerFollowUpAddParam customerFollowUpAddParam) {
        customerFollowUpService.add(customerFollowUpAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑客户跟踪记录
     *
     * @author 李治磊
     * @date  2024/07/24 18:10
     */
    @Operation(summary = "编辑客户跟踪记录")
    @CommonLog("编辑客户跟踪记录")
    @SaCheckPermission("/biz/customerfollowup/edit")
    @PostMapping("/biz/customerfollowup/edit")
    public CommonResult<String> edit(@RequestBody @Valid CustomerFollowUpEditParam customerFollowUpEditParam) {
        customerFollowUpService.edit(customerFollowUpEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除客户跟踪记录
     *
     * @author 李治磊
     * @date  2024/07/24 18:10
     */
    @Operation(summary = "删除客户跟踪记录")
    @CommonLog("删除客户跟踪记录")
    @SaCheckPermission("/biz/customerfollowup/delete")
    @PostMapping("/biz/customerfollowup/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<CustomerFollowUpIdParam> customerFollowUpIdParamList) {
        customerFollowUpService.delete(customerFollowUpIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取客户跟踪记录详情
     *
     * @author 李治磊
     * @date  2024/07/24 18:10
     */
    @Operation(summary = "获取客户跟踪记录详情")
    @SaCheckPermission("/biz/customerfollowup/detail")
    @GetMapping("/biz/customerfollowup/detail")
    public CommonResult<CustomerFollowUp> detail(@Valid CustomerFollowUpIdParam customerFollowUpIdParam) {
        return CommonResult.data(customerFollowUpService.detail(customerFollowUpIdParam));
    }
}
