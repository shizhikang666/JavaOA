package vip.xiaonuo.auth.modular.login.enums;

import lombok.Getter;
import vip.xiaonuo.common.exception.CommonException;
@Getter
public enum AuthPasswordSafeMake {

    TENANT_SAFE("tenants","租户二级验证标识");

    private final String value;

    private final String name;
    AuthPasswordSafeMake(String value,String name) {
        this.value = value;
        this.name = name;
    }
    public static void validate(String value) {
        boolean flag = TENANT_SAFE.getValue().equals(value);
        if(!flag) {
            throw new CommonException("不支持的二级验证类型：{}", value);
        }
    }

}
