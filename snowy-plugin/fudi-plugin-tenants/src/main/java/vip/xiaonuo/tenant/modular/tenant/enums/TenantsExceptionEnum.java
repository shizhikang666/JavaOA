package vip.xiaonuo.tenant.modular.tenant.enums;

import lombok.Getter;

@Getter
public enum TenantsExceptionEnum {

    /** 错误处理 */
    TENANTS_EXCEPTION_Edit("系统租户不可编辑"),
    /** 错误处理 */
    TENANTS_EXCEPTION_DELETE("系统租户不可删除"),

    TENANTS_EXCEPTION_IS_EXIST("租户已存在");

    private final String value;

    TenantsExceptionEnum(String value) {
        this.value = value;
    }

}
