package vip.xiaonuo.biz.modular.bizproduct.enums;

import lombok.Getter;

@Getter
public enum BizProductEnum {
    ENABLE("ENABLE");


    private final String value;

    BizProductEnum(String value) {
        this.value = value;
    }
}
