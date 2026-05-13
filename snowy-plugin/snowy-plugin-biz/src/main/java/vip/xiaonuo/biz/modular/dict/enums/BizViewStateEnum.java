package vip.xiaonuo.biz.modular.dict.enums;


import lombok.Getter;
import vip.xiaonuo.common.exception.CommonException;

@Getter
public enum BizViewStateEnum {
    VISIBLE("VISIBLE");

    private final String value;

    BizViewStateEnum(String value) {
        this.value = value;
    }

    public static void validate(String value) {
        boolean flag = VISIBLE.getValue().equals(value);
        if(!flag) {
            throw new CommonException("不支持的字典分类：{}", value);
        }
    }

}
