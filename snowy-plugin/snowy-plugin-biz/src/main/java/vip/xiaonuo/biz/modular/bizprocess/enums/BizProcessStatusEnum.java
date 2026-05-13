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
public enum BizProcessStatusEnum {

    /** 任务状态 */
    end("end","已结束"),
    cancel("cancel","已取消"),
    progress("progress","进行中"),
    AGREE("AGREE","同意"),
    REJECT("REJECT","拒绝");


    private final String value;
    private final String name;


    BizProcessStatusEnum(String value,String name) {
        this.value = value;
        this.name = name;
    }

    public static void validate(String value) {
        boolean flag = end.getValue().equals(value) || progress.getValue().equals(value)||cancel.getValue().equals(value);
        if(!flag) {
            throw new CommonException("不支持的流程状态：{}", value);
        }
    }
}
