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
package vip.xiaonuo.biz.modular.bizteamprojectcomment.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.core.annotation.ResourcesCheckPermission;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.bizteamprojectcomment.entity.BizTeamProjectComment;
import vip.xiaonuo.biz.modular.bizteamprojectcomment.param.BizTeamProjectCommentAddParam;
import vip.xiaonuo.biz.modular.bizteamprojectcomment.param.BizTeamProjectCommentIdParam;
import vip.xiaonuo.biz.modular.bizteamprojectcomment.param.BizTeamProjectCommentPageParam;
import vip.xiaonuo.biz.modular.bizteamprojectcomment.service.BizTeamProjectCommentService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 事项任务表控制器
 *
 * @author 李治磊
 * @date  2025/01/21 16:43
 */
@Tag(name = "事项任务表控制器")
@RestController
@Validated
public class BizTeamProjectCommentController {

    @Resource
    private BizTeamProjectCommentService bizTeamProjectCommentService;

    /**
     * 获取事项任务表分页
     *
     * @author 李治磊
     * @date  2025/01/21 16:43
     */
    @Operation(summary = "获取事项任务表分页")
    @GetMapping("/biz/bizteamprojectcomment/page")
    @ResourcesCheckPermission(resourcesAttrName = "teamProjectId")
    public CommonResult<Page<BizTeamProjectComment>> page(BizTeamProjectCommentPageParam bizTeamProjectCommentPageParam) {
        return CommonResult.data(bizTeamProjectCommentService.page(bizTeamProjectCommentPageParam));
    }

    @Operation(summary = "获取事项任务表列表")
    @GetMapping("/biz/bizteamprojectcomment/list")
    @ResourcesCheckPermission(resourcesAttrName = "teamProjectId")
    public CommonResult<List<BizTeamProjectComment>> list(BizTeamProjectCommentPageParam bizTeamProjectCommentPageParam) {
        return CommonResult.data(bizTeamProjectCommentService.list(bizTeamProjectCommentPageParam));
    }

    /**
     * 添加事项任务表
     *
     * @author 李治磊
     * @date  2025/01/21 16:43
     */
    @Operation(summary = "添加事项任务表")
    @CommonLog("添加事项评论")
    @PostMapping("/biz/bizteamprojectcomment/add")
    @ResourcesCheckPermission(resourcesAttrName = "teamProjectId",code = "addComment")
    public CommonResult<String> add(@RequestBody @Valid BizTeamProjectCommentAddParam bizTeamProjectCommentAddParam) {
        bizTeamProjectCommentService.add(bizTeamProjectCommentAddParam);
        return CommonResult.ok();
    }


    /**
     * 删除事项任务表
     *
     * @author 李治磊
     * @date  2025/01/21 16:43
     */
    @Operation(summary = "删除事项任务表")
    @CommonLog("删除事项任务表")
    @PostMapping("/biz/bizteamprojectcomment/delete")
    @ResourcesCheckPermission(resourcesAttrName = "teamProjectId",code = "delComment")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空") List<BizTeamProjectCommentIdParam> bizTeamProjectCommentIdParamList) {
        bizTeamProjectCommentService.delete(bizTeamProjectCommentIdParamList);
        return CommonResult.ok();
    }




}
