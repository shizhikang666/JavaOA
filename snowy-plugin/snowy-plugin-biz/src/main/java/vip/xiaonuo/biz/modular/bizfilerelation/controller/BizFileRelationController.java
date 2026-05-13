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
package vip.xiaonuo.biz.modular.bizfilerelation.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.bizfilerelation.param.*;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.bizfilerelation.entity.BizFileRelation;
import vip.xiaonuo.biz.modular.bizfilerelation.service.BizFileRelationService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 业务文件关系控制器
 *
 * @author 李治磊
 * @date  2024/09/02 16:59
 */
@Tag(name = "业务文件关系控制器")
@RestController
@Validated
public class BizFileRelationController {

    @Resource
    private BizFileRelationService bizFileRelationService;

    /**
     * 获取业务文件关系分页
     *
     * @author 李治磊
     * @date  2024/09/02 16:59
     */
    @Operation(summary = "获取业务文件关系分页")
    @SaCheckPermission("/biz/bizfilerelation/page")
    @GetMapping("/biz/bizfilerelation/page")
    public CommonResult<Page<BizFileRelation>> page(BizFileRelationPageParam bizFileRelationPageParam) {
        return CommonResult.data(bizFileRelationService.page(bizFileRelationPageParam));
    }


    @Operation(summary = "获取业务文件关系列表")
    @SaCheckPermission("/biz/bizfilerelation/page")
    @GetMapping("/biz/bizfilerelation/list")
    public CommonResult<List<BizFileRelation>> list(BizFileRelationListParam bizFileRelationListParam) {
        return CommonResult.data(bizFileRelationService.list(bizFileRelationListParam));
    }


    /**
     * 添加业务文件关系
     *
     * @author 李治磊
     * @date  2024/09/02 16:59
     */
    @Operation(summary = "添加业务文件关系")
    @CommonLog("业务文件上传")
    @SaCheckPermission("/biz/bizfilerelation/add")
    @PostMapping("/biz/bizfilerelation/add")
    public CommonResult<String> add(@RequestBody @Valid BizFileRelationAddParam bizFileRelationAddParam) {
        bizFileRelationService.add(bizFileRelationAddParam);
        return CommonResult.ok();
    }






    /**
     * 获取业务文件关系详情
     *
     * @author 李治磊
     * @date  2024/09/02 16:59
     */
    @Operation(summary = "获取业务文件关系详情")
    @SaCheckPermission("/biz/bizfilerelation/detail")
    @GetMapping("/biz/bizfilerelation/detail")
    public CommonResult<BizFileRelation> detail(@Valid BizFileRelationIdParam bizFileRelationIdParam) {
        return CommonResult.data(bizFileRelationService.detail(bizFileRelationIdParam));
    }


    @Operation(summary = "删除案例库文件关")
    @SaCheckPermission("/biz/bizfilerelation/projectCase/del")
    @GetMapping("/biz/bizfilerelation/projectCase/del")
    public CommonResult<String> delete(@Valid BizFileRelationIdParam bizFileRelationIdParam) {
        bizFileRelationService.delete(List.of(bizFileRelationIdParam));
        return CommonResult.ok();
    }



}
