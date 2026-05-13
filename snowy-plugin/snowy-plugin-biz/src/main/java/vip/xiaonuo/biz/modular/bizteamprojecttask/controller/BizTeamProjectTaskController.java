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
package vip.xiaonuo.biz.modular.bizteamprojecttask.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.core.annotation.ResourcesCheckPermission;
import vip.xiaonuo.biz.modular.bizteamprojecttask.param.*;
import vip.xiaonuo.biz.modular.bizteamprojecttask.result.BizTeamProjectTaskDetail;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.bizteamprojecttask.entity.BizTeamProjectTask;
import vip.xiaonuo.biz.modular.bizteamprojecttask.service.BizTeamProjectTaskService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 事项任务表控制器
 *
 * @author 李治磊
 * @date  2025/02/07 09:10
 */
@Tag(name = "事项任务表控制器")
@RestController
@Validated
public class BizTeamProjectTaskController {
    @Resource
    private BizTeamProjectTaskService bizTeamProjectTaskService;
    /**
     * 获取事项任务表分页
     *
     * @author 李治磊
     * @date  2025/02/07 09:10
     */
    @Operation(summary = "获取事项任务表分页")
    @GetMapping("/biz/bizteamprojecttask/page")
    public CommonResult<Page<BizTeamProjectTask>> page(BizTeamProjectTaskPageParam bizTeamProjectTaskPageParam) {
        return CommonResult.data(bizTeamProjectTaskService.page(bizTeamProjectTaskPageParam));
    }



    @Operation(summary = "获取事项任务表列表")
    @GetMapping("/biz/bizteamprojecttask/list")
    public CommonResult<List<BizTeamProjectTask>> list(BizTeamProjectTaskPageParam bizTeamProjectTaskPageParam) {
        return CommonResult.data(bizTeamProjectTaskService.list(bizTeamProjectTaskPageParam));
    }



    /**
     * 添加事项任务表
     *
     * @author 李治磊
     * @date  2025/02/07 09:10
     */
    @Operation(summary = "添加事项任务表")
    @CommonLog("添加事项任务表")
    @PostMapping("/biz/bizteamprojecttask/add")
    @ResourcesCheckPermission(resourcesAttrName = "teamProjectId")
    public CommonResult<BizTeamProjectTask> add(@RequestBody @Valid BizTeamProjectTaskAddParam bizTeamProjectTaskAddParam) {

        return CommonResult.data(bizTeamProjectTaskService.add(bizTeamProjectTaskAddParam));
    }

    /**
     * 编辑事项任务表
     *
     * @author 李治磊
     * @date  2025/02/07 09:10
     */
    @Operation(summary = "编辑事项任务表")
    @CommonLog("编辑事项任务表")
    @PostMapping("/biz/bizteamprojecttask/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizTeamProjectTaskEditParam bizTeamProjectTaskEditParam) {
        bizTeamProjectTaskService.edit(bizTeamProjectTaskEditParam);
        return CommonResult.ok();
    }



    /**
     * 删除事项任务表
     *
     * @author 李治磊
     * @date  2025/02/07 09:10
     */
    @Operation(summary = "删除事项任务表")
    @CommonLog("删除事项任务表")
    @PostMapping("/biz/bizteamprojecttask/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizTeamProjectTaskIdParam> bizTeamProjectTaskIdParamList) {
        bizTeamProjectTaskService.delete(bizTeamProjectTaskIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取事项任务表详情
     *
     * @author 李治磊
     * @date  2025/02/07 09:10
     */
    @Operation(summary = "获取事项任务表详情")
    @GetMapping("/biz/bizteamprojecttask/detail")
    public CommonResult<BizTeamProjectTaskDetail> detail(@Valid BizTeamProjectTaskIdParam bizTeamProjectTaskIdParam) {
        return CommonResult.data(bizTeamProjectTaskService.detail(bizTeamProjectTaskIdParam));
    }

    @Operation(summary = "修改事项任务成员")
    @PostMapping("/biz/bizteamprojecttask/user/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizTeamProjectTaskUserEditParam param) {
        bizTeamProjectTaskService.editUser(param);
        return CommonResult.ok();
    }


}
