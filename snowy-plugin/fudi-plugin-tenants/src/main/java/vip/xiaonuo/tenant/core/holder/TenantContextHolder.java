package vip.xiaonuo.tenant.core.holder;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.ObjectUtil;
import net.sf.jsqlparser.expression.StringValue;
import vip.xiaonuo.auth.core.util.StpClientUtil;

public class TenantContextHolder {

    private static final ThreadLocal<String> currentTenant = new ThreadLocal<>();

    public static void setCurrentTenant(String tenantId) {
        currentTenant.set(tenantId);
    }

    public static String getCurrentTenant() {

        try {
            try {
                String TenantId = (String) StpUtil.getTokenSession().get("loginTenant");
                if (ObjectUtil.isNotEmpty(TenantId)) {
                    return TenantId;
                } else {
                    return currentTenant.get();
                }
            } catch (Exception e) {
                String TenantId = (String) StpClientUtil.getTokenSession().get("loginTenant");
                if (ObjectUtil.isNotEmpty(TenantId)) {
                    return TenantId;
                } else {
                    return currentTenant.get();
                }
            }
        } catch (Exception e) {
            return currentTenant.get();
        }





    }

    public static void clear() {
        currentTenant.remove();
    }
}
