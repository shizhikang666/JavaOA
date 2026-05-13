package vip.xiaonuo.tenant.modular.tenant.provider;


import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import jakarta.annotation.Resource;
import net.sf.jsqlparser.expression.StringValue;
import org.springframework.stereotype.Service;

import vip.xiaonuo.auth.core.util.StpClientUtil;
import vip.xiaonuo.tenant.core.holder.TenantContextHolder;
import vip.xiaonuo.tenant.modular.tenant.entity.Tenants;
import vip.xiaonuo.tenant.modular.tenant.result.BaseTenantResult;
import vip.xiaonuo.tenant.modular.tenant.service.TenantsService;
import vip.xiaonuo.tenants.api.TenantsApi;
import vip.xiaonuo.tenants.core.pojo.BaseTenant;

@Service
public  class TenantsApiProvider implements TenantsApi {
    @Resource
    private TenantsService tenantsService;

    @Override
    public BaseTenant getTenant(String tenantId) {
       Tenants tenants = tenantsService.getById(tenantId);
        BaseTenant baseTenant =null;
       if(!BeanUtil.isEmpty(tenants)){
           baseTenant =  BeanUtil.copyProperties(tenants, BaseTenantResult.class);
       }
       return  baseTenant;
    }

    @Override
    public String getCurrentTenantId() {
        return TenantContextHolder.getCurrentTenant();

    }
}