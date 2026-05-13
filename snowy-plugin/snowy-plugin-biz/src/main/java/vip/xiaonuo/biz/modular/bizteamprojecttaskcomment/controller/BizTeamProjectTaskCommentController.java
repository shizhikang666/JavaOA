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
package vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.controller;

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
import vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.entity.BizTeamProjectTaskComment;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.param.BizTeamProjectTaskCommentAddParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.param.BizTeamProjectTaskCommentEditParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.param.BizTeamProjectTaskCommentIdParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.param.BizTeamProjectTaskCommentPageParam;
import vip.xiaonuo.biz.modular.bizteamprojecttaskcomment.service.BizTeamProjectTaskCommentService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 事项日志评论表控制器
 *
 * @author 李治磊
 * @date  2025/02/07 09:12
 */
@Tag(name = "事项日志评论表控制器")
@RestController
@Validated
public class BizTeamProjectTaskCommentController {

    @Resource
    private BizTeamProjectTaskCommentService bizTeamProjectTaskCommentService;

    /**
     * 获取事项日志评论表分页
     *
     * @author 李治磊
     * @date  2025/02/07 09:12
     */
    @Operation(summary = "获取事项日志评论表分页")
    @GetMapping("/biz/bizteamprojecttaskcomment/page")
    public CommonResult<Page<BizTeamProjectTaskComment>> page(BizTeamProjectTaskCommentPageParam bizTeamProjectTaskCommentPageParam) {
        return CommonResult.data(bizTeamProjectTaskCommentService.page(bizTeamProjectTaskCommentPageParam));
    }

    @Operation(summary = "获取事项日志评论表列表")
    @GetMapping("/biz/bizteamprojecttaskcomment/list")
    public CommonResult<List<BizTeamProjectTaskComment>> list(BizTeamProjectTaskCommentPageParam bizTeamProjectTaskCommentPageParam) {
        return CommonResult.data(bizTeamProjectTaskCommentService.list(bizTeamProjectTaskCommentPageParam));
    }

    /**
     * 添加事项日志评论表
     *
     * @author 李治磊
     * @date  2025/02/07 09:12
     */
    @Operation(summary = "添加事项日志评论表")
    @CommonLog("添加事项日志评论表")
    @PostMapping("/biz/bizteamprojecttaskcomment/add")
    public CommonResult<String> add(@RequestBody @Valid BizTeamProjectTaskCommentAddParam bizTeamProjectTaskCommentAddParam) {
        bizTeamProjectTaskCommentService.add(bizTeamProjectTaskCommentAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑事项日志评论表
     *
     * @author 李治磊
     * @date  2025/02/07 09:12
     */
    @Operation(summary = "编辑事项日志评论表")
    @CommonLog("编辑事项日志评论表")
    @SaCheckPermission("/biz/bizteamprojecttaskcomment/edit")
    @PostMapping("/biz/bizteamprojecttaskcomment/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizTeamProjectTaskCommentEditParam bizTeamProjectTaskCommentEditParam) {
        bizTeamProjectTaskCommentService.edit(bizTeamProjectTaskCommentEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除事项日志评论表
     *
     * @author 李治磊
     * @date  2025/02/07 09:12
     */
    @Operation(summary = "删除事项日志评论表")
    @CommonLog("删除事项日志评论表")
    @SaCheckPermission("/biz/bizteamprojecttaskcomment/delete")
    @PostMapping("/biz/bizteamprojecttaskcomment/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizTeamProjectTaskCommentIdParam> bizTeamProjectTaskCommentIdParamList) {
        bizTeamProjectTaskCommentService.delete(bizTeamProjectTaskCommentIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取事项日志评论表详情
     *
     * @author 李治磊
     * @date  2025/02/07 09:12
     */
    @Operation(summary = "获取事项日志评论表详情")
    @SaCheckPermission("/biz/bizteamprojecttaskcomment/detail")
    @GetMapping("/biz/bizteamprojecttaskcomment/detail")
    public CommonResult<BizTeamProjectTaskComment> detail(@Valid BizTeamProjectTaskCommentIdParam bizTeamProjectTaskCommentIdParam) {
        return CommonResult.data(bizTeamProjectTaskCommentService.detail(bizTeamProjectTaskCommentIdParam));
    }
}
