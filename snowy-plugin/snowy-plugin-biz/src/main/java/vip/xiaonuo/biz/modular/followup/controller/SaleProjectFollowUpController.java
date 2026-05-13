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
import vip.xiaonuo.biz.modular.followup.entity.SaleProjectFollowUp;
import vip.xiaonuo.biz.modular.followup.param.SaleProjectFollowUpAddParam;
import vip.xiaonuo.biz.modular.followup.param.SaleProjectFollowUpEditParam;
import vip.xiaonuo.biz.modular.followup.param.SaleProjectFollowUpIdParam;
import vip.xiaonuo.biz.modular.followup.param.SaleProjectFollowUpPageParam;
import vip.xiaonuo.biz.modular.followup.service.SaleProjectFollowUpService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 销售项目跟踪记录控制器
 *
 * @author 李治磊
 * @date  2024/07/29 09:01
 */
@Tag(name = "销售项目跟踪记录控制器")
@RestController
@Validated
public class SaleProjectFollowUpController {

    @Resource
    private SaleProjectFollowUpService saleProjectFollowUpService;

    /**
     * 获取销售项目跟踪记录分页
     *
     * @author 李治磊
     * @date  2024/07/29 09:01
     */
    @Operation(summary = "获取销售项目跟踪记录分页")
    @SaCheckPermission("/biz/saleprojectfollowup/page")
    @GetMapping("/biz/saleprojectfollowup/page")
    public CommonResult<Page<SaleProjectFollowUp>> page(SaleProjectFollowUpPageParam saleProjectFollowUpPageParam) {
        return CommonResult.data(saleProjectFollowUpService.page(saleProjectFollowUpPageParam));
    }

    /**
     * 添加销售项目跟踪记录
     *
     * @author 李治磊
     * @date  2024/07/29 09:01
     */
    @Operation(summary = "添加销售项目跟踪记录")
    @CommonLog("添加销售项目跟踪记录")
    @SaCheckPermission("/biz/saleprojectfollowup/add")
    @PostMapping("/biz/saleprojectfollowup/add")
    public CommonResult<String> add(@RequestBody @Valid SaleProjectFollowUpAddParam saleProjectFollowUpAddParam) {
        saleProjectFollowUpService.add(saleProjectFollowUpAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑销售项目跟踪记录
     *
     * @author 李治磊
     * @date  2024/07/29 09:01
     */
    @Operation(summary = "编辑销售项目跟踪记录")
    @CommonLog("编辑销售项目跟踪记录")
    @SaCheckPermission("/biz/saleprojectfollowup/edit")
    @PostMapping("/biz/saleprojectfollowup/edit")
    public CommonResult<String> edit(@RequestBody @Valid SaleProjectFollowUpEditParam saleProjectFollowUpEditParam) {
        saleProjectFollowUpService.edit(saleProjectFollowUpEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除销售项目跟踪记录
     *
     * @author 李治磊
     * @date  2024/07/29 09:01
     */
    @Operation(summary = "删除销售项目跟踪记录")
    @CommonLog("删除销售项目跟踪记录")
    @SaCheckPermission("/biz/saleprojectfollowup/delete")
    @PostMapping("/biz/saleprojectfollowup/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<SaleProjectFollowUpIdParam> saleProjectFollowUpIdParamList) {
        saleProjectFollowUpService.delete(saleProjectFollowUpIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取销售项目跟踪记录详情
     *
     * @author 李治磊
     * @date  2024/07/29 09:01
     */
    @Operation(summary = "获取销售项目跟踪记录详情")
    @SaCheckPermission("/biz/saleprojectfollowup/detail")
    @GetMapping("/biz/saleprojectfollowup/detail")
    public CommonResult<SaleProjectFollowUp> detail(@Valid SaleProjectFollowUpIdParam saleProjectFollowUpIdParam) {
        return CommonResult.data(saleProjectFollowUpService.detail(saleProjectFollowUpIdParam));
    }
}
