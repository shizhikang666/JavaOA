package vip.xiaonuo.tenants.api;



import vip.xiaonuo.tenants.core.pojo.BaseTenant;

import java.util.List;

/**
 * 租户登录api
 */

public interface TenantsApi {

    BaseTenant getTenant(String tenantId);


    String getCurrentTenantId();

}
