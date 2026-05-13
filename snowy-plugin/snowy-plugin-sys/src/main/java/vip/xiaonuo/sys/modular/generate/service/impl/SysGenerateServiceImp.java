package vip.xiaonuo.sys.modular.generate.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.plugins.IgnoreStrategy;
import com.baomidou.mybatisplus.core.plugins.InterceptorIgnoreHelper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.util.CommonAvatarUtil;
import vip.xiaonuo.common.util.CommonCryptogramUtil;
import vip.xiaonuo.tenants.api.DevConfigApi;
import vip.xiaonuo.sys.core.enums.SysBuildInEnum;
import vip.xiaonuo.sys.modular.generate.param.SysGenerateDataParams;
import vip.xiaonuo.sys.modular.generate.service.SysGenerateService;
import vip.xiaonuo.sys.modular.org.entity.SysOrg;
import vip.xiaonuo.sys.modular.org.enums.SysOrgCategoryEnum;
import vip.xiaonuo.sys.modular.org.service.SysOrgService;
import vip.xiaonuo.sys.modular.position.entity.SysPosition;
import vip.xiaonuo.sys.modular.position.enums.SysPositionCategoryEnum;
import vip.xiaonuo.sys.modular.position.service.SysPositionService;
import vip.xiaonuo.sys.modular.resource.entity.SysMenu;
import vip.xiaonuo.sys.modular.resource.entity.SysModule;
import vip.xiaonuo.sys.modular.resource.enums.SysResourceCategoryEnum;
import vip.xiaonuo.sys.modular.resource.service.SysMenuService;
import vip.xiaonuo.sys.modular.resource.service.SysModuleService;
import vip.xiaonuo.sys.modular.role.entity.SysRole;
import vip.xiaonuo.sys.modular.role.enums.SysRoleCategoryEnum;
import vip.xiaonuo.sys.modular.role.param.SysRoleGrantResourceParam;
import vip.xiaonuo.sys.modular.role.service.SysRoleService;
import vip.xiaonuo.sys.modular.user.entity.SysUser;
import vip.xiaonuo.sys.modular.user.enums.SysUserStatusEnum;
import vip.xiaonuo.sys.modular.user.param.SysUserGrantRoleParam;
import vip.xiaonuo.sys.modular.user.service.SysUserService;

import java.util.List;

@Service
public class SysGenerateServiceImp  implements SysGenerateService {
    @Resource
    private SysRoleService sysRoleService;

    @Resource
    private SysModuleService sysModuleService;

    @Resource
    private SysMenuService sysMenuService;

    @Resource
    private SysOrgService sysOrgService;

    @Resource
    private SysPositionService sysPositionService;

    @Resource
    private DevConfigApi devConfigApi;


    @Resource
    private SysUserService sysUserService;


    private static final String SNOWY_SYS_DEFAULT_PASSWORD_KEY = "SNOWY_SYS_DEFAULT_PASSWORD";


    /**
     *
     * 新增系统配置的租户
     * @param sysGenerateDataParams
     */

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void generateTenantSysData(SysGenerateDataParams sysGenerateDataParams) {
        //先创建一个超管角色
        SysRole sysRole =  new SysRole();
        sysRole.setTenantId(sysGenerateDataParams.getTenantId());
        sysRole.setCategory(SysRoleCategoryEnum.GLOBAL.getValue());
        sysRole.setName(SysBuildInEnum.BUILD_IN_ROLE_CODE.getName());
        sysRole.setCode(SysBuildInEnum.BUILD_IN_ROLE_CODE.getValue());
        sysRoleService.save(sysRole);
        //获取为系统模块的
        SysModule sysModule =  sysModuleService.getOne(new QueryWrapper<SysModule>().lambda().eq(SysModule::getCategory, SysResourceCategoryEnum.MODULE.getValue()).eq(SysModule::getCode,SysBuildInEnum.BUILD_IN_MODULE_CODE.getValue()));
        SysRoleGrantResourceParam sysRoleGrantResourceParam = new SysRoleGrantResourceParam();
        sysRoleGrantResourceParam.setId(sysRole.getId());
        List<SysRoleGrantResourceParam.SysRoleGrantResource> menuList = sysMenuService.list(new QueryWrapper<SysMenu>().lambda().eq(SysMenu::getModule,sysModule.getId())).stream().map(v->{
            SysRoleGrantResourceParam.SysRoleGrantResource resource =   new SysRoleGrantResourceParam.SysRoleGrantResource();
            resource.setMenuId(v.getId());
            resource.setButtonInfo(CollUtil.newArrayList());

            return  resource;
        }).toList();
        sysRoleGrantResourceParam.setGrantInfoList(menuList);
        try{
            //忽略多租户
            InterceptorIgnoreHelper.handle(IgnoreStrategy.builder().tenantLine(true).build());
            // 执行逻辑 ..
            sysRoleService.grantResource(sysRoleGrantResourceParam);
        } finally {
            // 关闭忽略策略
            InterceptorIgnoreHelper.clearIgnoreStrategy();
        }


        //添加默认组织
        SysOrg sysOrg = new SysOrg();
        sysOrg.setName(sysGenerateDataParams.getTenantName());
        sysOrg.setTenantId(sysGenerateDataParams.getTenantId());
        sysOrg.setCategory(SysOrgCategoryEnum.COMPANY.getValue());
        sysOrg.setParentId("0");
        sysOrg.setSortCode(1);

        sysOrgService.save(sysOrg);


        //
        SysPosition sysPosition = new SysPosition();
        sysPosition.setName(sysGenerateDataParams.getTenantName());
        sysPosition.setCategory(SysPositionCategoryEnum.HIGH.getValue());
        sysPosition.setTenantId(sysGenerateDataParams.getTenantId());
        sysPosition.setOrgId(sysOrg.getId());
        sysPosition.setSortCode(1);

        sysPositionService.save(sysPosition);

        //
        SysUser sysUser = new SysUser();
        sysUser.setAvatar(CommonAvatarUtil.generateImg(SysBuildInEnum.BUILD_IN_USER_ACCOUNT.getName()));
        sysUser.setName(SysBuildInEnum.BUILD_IN_USER_ACCOUNT.getName());
        sysUser.setAccount(SysBuildInEnum.BUILD_IN_USER_ACCOUNT.getValue());
        sysUser.setPassword(CommonCryptogramUtil.doHashValue(devConfigApi.getValueByKey(SNOWY_SYS_DEFAULT_PASSWORD_KEY)));
        sysUser.setTenantId(sysGenerateDataParams.getTenantId());
        sysUser.setOrgId(sysOrg.getId());
        sysUser.setOrgName(sysOrg.getName());
        sysUser.setPositionId(sysPosition.getId());
        sysUser.setUserStatus(SysUserStatusEnum.ENABLE.getValue());
        sysUserService.save(sysUser);
        SysUserGrantRoleParam sysUserGrantRoleParam = new SysUserGrantRoleParam();
        sysUserGrantRoleParam.setRoleIdList(CollUtil.newArrayList(sysRole.getId()));
        sysUserGrantRoleParam.setId(sysUser.getId());
        try{
            //忽略多租户
            InterceptorIgnoreHelper.handle(IgnoreStrategy.builder().tenantLine(true).build());
            // 执行逻辑 ..
            sysUserService.grantRole(sysUserGrantRoleParam);

        } finally {
            // 关闭忽略策略
            InterceptorIgnoreHelper.clearIgnoreStrategy();
        }


    }
}
