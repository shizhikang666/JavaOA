package vip.xiaonuo.tenant.core.enums;

import lombok.Getter;

@Getter
public enum TenantsDataTypeEnum {

    /**
     * 租户
     */
    TENANTS("Tenants");

    private final String value;

    TenantsDataTypeEnum(String value) {
        this.value = value;
    }

}
