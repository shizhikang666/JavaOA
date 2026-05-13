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
package vip.xiaonuo.biz.modular.bizteamprojectuser.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.bizteamproject.param.BizTeamProjectIdParam;
import vip.xiaonuo.biz.core.annotation.ResourcesCheckPermission;
import vip.xiaonuo.biz.modular.bizteamprojectuser.enums.BizTeamProjectUserRoleEnum;
import vip.xiaonuo.biz.modular.bizteamprojectuser.param.*;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.bizteamprojectuser.entity.BizTeamProjectUser;
import vip.xiaonuo.biz.modular.bizteamprojectuser.service.BizTeamProjectUserService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 团队项目表控制器
 *
 * @author 李治磊
 * @date  2025/01/18 16:35
 */
@Tag(name = "团队项目表控制器")
@RestController
@Validated
public class BizTeamProjectUserController {

    @Resource
    private BizTeamProjectUserService bizTeamProjectUserService;

    /**
     * 获取团队项目表分页
     *
     * @author 李治磊
     * @date  2025/01/18 16:35
     */
    @Operation(summary = "获取参与的团队项目表分页")
    @GetMapping("/biz/bizteamprojectuser/page")
    public CommonResult<Page<BizTeamProjectUser>> page(BizTeamProjectUserPageParam bizTeamProjectUserPageParam) {
        return CommonResult.data(bizTeamProjectUserService.page(bizTeamProjectUserPageParam));
    }






    @Operation(summary = "获取某个团队的所有参与者")
    @GetMapping("/biz/bizteamprojectuser/list")
    public  CommonResult<List<BizTeamProjectUser>> list(@Valid BizTeamProjectIdParam idParam){
            return  CommonResult.data(bizTeamProjectUserService.queryEntityList(new BizTeamProjectUserQueryParam().setTeamProjectId(idParam.getId())));
    }

    /**
     * 添加团队项目表
     *
     * @author 李治磊
     * @date  2025/01/18 16:35
     */
    @Operation(summary = "添加普通团队人员")
    @CommonLog("添加团队人员")
    @PostMapping("/biz/bizteamprojectuser/add")
    @ResourcesCheckPermission(resourcesAttrName = "teamProjectId",code = "addUser")
    public CommonResult<String> add(@RequestBody @Valid BizTeamProjectUserAddParam bizTeamProjectUserAddParam) {
        bizTeamProjectUserAddParam.setRoleType(BizTeamProjectUserRoleEnum.MEMBER.getValue());
        bizTeamProjectUserService.batchAdd(bizTeamProjectUserAddParam);
        return CommonResult.ok();
    }
    @Operation(summary = "添加普团队管理人员")
    @CommonLog("添加普团队管理人员")
    @PostMapping("/biz/bizteamprojectuser/manage/add")
    @ResourcesCheckPermission(resourcesAttrName = "teamProjectId",code = "addManage")
    public CommonResult<String> addManage(@RequestBody @Valid BizTeamProjectUserAddParam bizTeamProjectUserAddParam) {
        bizTeamProjectUserAddParam.setRoleType(BizTeamProjectUserRoleEnum.MANAGE.getValue());
        bizTeamProjectUserService.batchAdd(bizTeamProjectUserAddParam);
        return CommonResult.ok();
    }



    /**
     * 编辑团队项目表
     *
     * @author 李治磊
     * @date  2025/01/18 16:35
     */
    @Operation(summary = "编辑团队项目表")
    @CommonLog("编辑团队项目表")
    @SaCheckPermission("/biz/bizteamprojectuser/edit")
    @PostMapping("/biz/bizteamprojectuser/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizTeamProjectUserEditParam bizTeamProjectUserEditParam) {
        bizTeamProjectUserService.edit(bizTeamProjectUserEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除团队项目表
     *
     * @author 李治磊
     * @date  2025/01/18 16:35
     */
    @Operation(summary = "删除团队项目表")
    @CommonLog("删除团队项目表")
    @SaCheckPermission("/biz/bizteamprojectuser/delete")
    @PostMapping("/biz/bizteamprojectuser/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizTeamProjectUserIdParam> bizTeamProjectUserIdParamList) {
        bizTeamProjectUserService.delete(bizTeamProjectUserIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取团队项目表详情
     *
     * @author 李治磊
     * @date  2025/01/18 16:35
     */
    @Operation(summary = "获取团队项目表详情")
    @SaCheckPermission("/biz/bizteamprojectuser/detail")
    @GetMapping("/biz/bizteamprojectuser/detail")
    public CommonResult<BizTeamProjectUser> detail(@Valid BizTeamProjectUserIdParam bizTeamProjectUserIdParam) {
        return CommonResult.data(bizTeamProjectUserService.detail(bizTeamProjectUserIdParam));
    }





}
