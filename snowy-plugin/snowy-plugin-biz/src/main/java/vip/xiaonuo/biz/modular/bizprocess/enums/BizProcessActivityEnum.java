package vip.xiaonuo.biz.modular.bizprocess.enums;


import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.exception.CommonException;

@Getter
public enum BizProcessActivityEnum {

    Activity_REJECT("Activity_REJECT","取消任务流程");





    private final String value;
    private final String name;


    BizProcessActivityEnum(String value,String name) {
        this.value = value;
        this.name = name;
    }

    public static void validate(String value) {
        boolean flag = Activity_REJECT.getValue().equals(value);

        if(!flag) {
            throw new CommonException("不支持的活动：{}", value);
        }
    }
}
