package vip.xiaonuo.tenants.core.pojo;


import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public abstract  class BaseTenant {
    private String tenantName;
    private String tenantId;

}
