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
package vip.xiaonuo.biz.modular.bizteamprojecttaskcategory.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.core.annotation.ResourcesCheckPermission;
import vip.xiaonuo.biz.core.annotation.ResourcesValue;
import vip.xiaonuo.biz.core.handler.ResourcesValueValidator;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcategory.entity.BizTeamProjectTaskCategory;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcategory.param.BizTeamProjectTaskCategoryAddParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcategory.param.BizTeamProjectTaskCategoryEditParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcategory.param.BizTeamProjectTaskCategoryIdParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcategory.param.BizTeamProjectTaskCategoryPageParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcategory.service.BizTeamProjectTaskCategoryService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 事项任务分类控制器
 *
 * @author 李治磊
 * @date  2025/02/25 13:47
 */
@Tag(name = "事项任务分类控制器")
@RestController
@Validated
public class BizTeamProjectTaskCategoryController {

    @Resource
    private BizTeamProjectTaskCategoryService bizTeamProjectTaskCategoryService;

    /**
     * 获取事项任务分类分页
     *
     * @author 李治磊
     * @date  2025/02/25 13:47
     */
    @Operation(summary = "获取事项任务分类分页")
    @GetMapping("/biz/bizteamprojecttaskcategory/page")
    @ResourcesCheckPermission(resourcesAttrName = "teamProjectId")
    public CommonResult<Page<BizTeamProjectTaskCategory>> page(BizTeamProjectTaskCategoryPageParam bizTeamProjectTaskCategoryPageParam) {
        return CommonResult.data(bizTeamProjectTaskCategoryService.page(bizTeamProjectTaskCategoryPageParam));
    }

    @Operation(summary = "获取事项任务分类列表")
    @GetMapping("/biz/bizteamprojecttaskcategory/list")
    @ResourcesCheckPermission(resourcesAttrName = "teamProjectId")
    public CommonResult<List<BizTeamProjectTaskCategory>> list(BizTeamProjectTaskCategoryPageParam bizTeamProjectTaskCategoryPageParam) {
        return CommonResult.data(bizTeamProjectTaskCategoryService.list(bizTeamProjectTaskCategoryPageParam));
    }



    /**
     * 添加事项任务分类
     *
     * @author 李治磊
     * @date  2025/02/25 13:47
     */
    @Operation(summary = "添加事项任务分类")
    @CommonLog("添加事项任务分类")
    @PostMapping("/biz/bizteamprojecttaskcategory/add")
    public CommonResult<BizTeamProjectTaskCategory> add(@RequestBody @Valid @ResourcesValue(resourcesAttrName = "teamProjectId") BizTeamProjectTaskCategoryAddParam bizTeamProjectTaskCategoryAddParam) {
       ;
        return CommonResult.data( bizTeamProjectTaskCategoryService.add(bizTeamProjectTaskCategoryAddParam));
    }

    /**
     * 编辑事项任务分类
     *
     * @author 李治磊
     * @date  2025/02/25 13:47
     */
    @Operation(summary = "编辑事项任务分类")
    @CommonLog("编辑事项任务分类")
    @ResourcesCheckPermission(resourcesAttrName = "teamProjectId")
    @PostMapping("/biz/bizteamprojecttaskcategory/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizTeamProjectTaskCategoryEditParam bizTeamProjectTaskCategoryEditParam) {
        bizTeamProjectTaskCategoryService.edit(bizTeamProjectTaskCategoryEditParam);
        return CommonResult.ok();
    }


    @Operation(summary = "排序事项任务分类")
    @PostMapping("/biz/bizteamprojecttaskcategory/sort/edit")
    public CommonResult<String> edit(@RequestBody @Valid @NotEmpty(message = "集合不能为空") List<BizTeamProjectTaskCategoryIdParam> bizTeamProjectTaskCategoryIdParamList) {
        bizTeamProjectTaskCategoryService.sort(bizTeamProjectTaskCategoryIdParamList);
        return CommonResult.ok();
    }




    /**
     * 删除事项任务分类
     *
     * @author 李治磊
     * @date  2025/02/25 13:47
     */
    @Operation(summary = "删除事项任务分类")
    @CommonLog("删除事项任务分类")
    @PostMapping("/biz/bizteamprojecttaskcategory/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空") List<BizTeamProjectTaskCategoryIdParam> bizTeamProjectTaskCategoryIdParamList) {
        bizTeamProjectTaskCategoryService.delete(bizTeamProjectTaskCategoryIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取事项任务分类详情
     *
     * @author 李治磊
     * @date  2025/02/25 13:47
     */
    @Operation(summary = "获取事项任务分类详情")
    @ResourcesCheckPermission(resourcesAttrName = "teamProjectId")
    @GetMapping("/biz/bizteamprojecttaskcategory/detail")
    public CommonResult<BizTeamProjectTaskCategory> detail(@Valid BizTeamProjectTaskCategoryIdParam bizTeamProjectTaskCategoryIdParam) {
        return CommonResult.data(bizTeamProjectTaskCategoryService.detail(bizTeamProjectTaskCategoryIdParam));
    }
}
