package vip.xiaonuo.biz.modular.bizprocess.enums;


import lombok.Getter;
import vip.xiaonuo.common.exception.CommonException;

/**
 * 产品管理枚举
 *
 * @author 李治磊
 * @date  2024/07/20 20:18
 **/
@Getter
public enum BizProcessTaskStateEnum {

    /** 任务状态 */
    AGREE("AGREE","同意"),
    REJECT("REJECT","拒绝");

    private final String value;
    private final String name;


    BizProcessTaskStateEnum(String value,String name) {
        this.value = value;
        this.name = name;
    }

    public static void validate(String value) {
        boolean flag = AGREE.getValue().equals(value) || REJECT.getValue().equals(value);
        if(!flag) {
            throw new CommonException("不支持的任务状态：{}", value);
        }
    }
}
