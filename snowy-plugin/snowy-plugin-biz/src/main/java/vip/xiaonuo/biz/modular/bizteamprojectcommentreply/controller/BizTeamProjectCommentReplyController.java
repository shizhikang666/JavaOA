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
package vip.xiaonuo.biz.modular.bizteamprojectcommentreply.controller;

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
import vip.xiaonuo.biz.modular.bizteamprojectcommentreply.entity.BizTeamProjectCommentReply;
import vip.xiaonuo.biz.modular.bizteamprojectcommentreply.param.BizTeamProjectCommentReplyAddParam;
import vip.xiaonuo.biz.modular.bizteamprojectcommentreply.param.BizTeamProjectCommentReplyEditParam;
import vip.xiaonuo.biz.modular.bizteamprojectcommentreply.param.BizTeamProjectCommentReplyIdParam;
import vip.xiaonuo.biz.modular.bizteamprojectcommentreply.param.BizTeamProjectCommentReplyPageParam;
import vip.xiaonuo.biz.modular.bizteamprojectcommentreply.service.BizTeamProjectCommentReplyService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 时间轴回复表控制器
 *
 * @author 李治磊
 * @date  2025/01/23 11:36
 */
@Tag(name = "时间轴回复表控制器")
@RestController
@Validated
public class BizTeamProjectCommentReplyController {

    @Resource
    private BizTeamProjectCommentReplyService bizTeamProjectCommentReplyService;


    /**
     * 添加时间轴回复表
     *
     * @author 李治磊
     * @date  2025/01/23 11:36
     */
    @Operation(summary = "添加时间轴回复表")
    @PostMapping("/biz/bizteamprojectcommentreply/add")
    public CommonResult<String> add(@RequestBody @Valid BizTeamProjectCommentReplyAddParam bizTeamProjectCommentReplyAddParam) {
        bizTeamProjectCommentReplyService.add(bizTeamProjectCommentReplyAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑时间轴回复表
     *
     * @author 李治磊
     * @date  2025/01/23 11:36
     */
    @Operation(summary = "编辑时间轴回复表")
    @PostMapping("/biz/bizteamprojectcommentreply/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizTeamProjectCommentReplyEditParam bizTeamProjectCommentReplyEditParam) {
        bizTeamProjectCommentReplyService.edit(bizTeamProjectCommentReplyEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除时间轴回复表
     *
     * @author 李治磊
     * @date  2025/01/23 11:36
     */
    @Operation(summary = "删除时间轴回复表")
    @SaCheckPermission("/biz/bizteamprojectcommentreply/delete")
    @PostMapping("/biz/bizteamprojectcommentreply/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizTeamProjectCommentReplyIdParam> bizTeamProjectCommentReplyIdParamList) {
        bizTeamProjectCommentReplyService.delete(bizTeamProjectCommentReplyIdParamList);
        return CommonResult.ok();
    }


}
