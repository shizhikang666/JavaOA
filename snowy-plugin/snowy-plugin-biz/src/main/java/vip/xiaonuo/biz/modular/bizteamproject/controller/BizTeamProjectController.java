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
package vip.xiaonuo.biz.modular.bizteamproject.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.bizteamproject.result.BizTeamProjectDetail;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.bizteamproject.entity.BizTeamProject;
import vip.xiaonuo.biz.modular.bizteamproject.param.BizTeamProjectAddParam;
import vip.xiaonuo.biz.modular.bizteamproject.param.BizTeamProjectEditParam;
import vip.xiaonuo.biz.modular.bizteamproject.param.BizTeamProjectIdParam;
import vip.xiaonuo.biz.modular.bizteamproject.param.BizTeamProjectPageParam;
import vip.xiaonuo.biz.modular.bizteamproject.service.BizTeamProjectService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 团队项目管理控制器
 *
 * @author 李治磊
 * @date  2025/01/18 15:51
 */
@Tag(name = "团队项目管理控制器")
@RestController
@Validated
public class BizTeamProjectController {

    @Resource
    private BizTeamProjectService bizTeamProjectService;

    /**
     * 获取团队项目管理分页
     *
     * @author 李治磊
     * @date  2025/01/18 15:51
     */
    @Operation(summary = "获取团队项目管理分页")

    @GetMapping("/biz/bizteamproject/page")
    public CommonResult<Page<BizTeamProject>> page(BizTeamProjectPageParam bizTeamProjectPageParam) {
        return CommonResult.data(bizTeamProjectService.page(bizTeamProjectPageParam));
    }

    /**
     * 添加团队项目管理
     *
     * @author 李治磊
     * @date  2025/01/18 15:51
     */
    @Operation(summary = "添加团队项目管理")
    @CommonLog("添加团队项目管理")

    @PostMapping("/biz/bizteamproject/add")
    public CommonResult<String> add(@RequestBody @Valid BizTeamProjectAddParam bizTeamProjectAddParam) {
        bizTeamProjectService.add(bizTeamProjectAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑团队项目管理
     *
     * @author 李治磊
     * @date  2025/01/18 15:51
     */
    @Operation(summary = "编辑团队项目管理")
    @CommonLog("编辑团队项目管理")
    @SaCheckPermission("/biz/bizteamproject/edit")
    @PostMapping("/biz/bizteamproject/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizTeamProjectEditParam bizTeamProjectEditParam) {
        bizTeamProjectService.edit(bizTeamProjectEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除团队项目管理
     *
     * @author 李治磊
     * @date  2025/01/18 15:51
     */
    @Operation(summary = "删除团队项目管理")
    @CommonLog("删除团队项目管理")

    @PostMapping("/biz/bizteamproject/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizTeamProjectIdParam> bizTeamProjectIdParamList) {
        bizTeamProjectService.delete(bizTeamProjectIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取团队项目管理详情
     *
     * @author 李治磊
     * @date  2025/01/18 15:51
     */
    @Operation(summary = "获取团队项目管理详情")

    @GetMapping("/biz/bizteamproject/detail")
    public CommonResult<BizTeamProjectDetail> detail(@Valid BizTeamProjectIdParam bizTeamProjectIdParam) {
        return CommonResult.data(bizTeamProjectService.detail(bizTeamProjectIdParam));
    }
}
