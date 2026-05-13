package vip.xiaonuo.biz.modular.bizprocess.result.base;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Map;

@Getter
@Setter
public class Variable {

    private String Name;

    /**
     * 变量值
     */
    private Object Value;

    /**
     * 字段标签（从表单定义获取）
     */
    private String Label;

    /**
     * 字段类型（如：string、long、boolean 等）
     */
    private String Type;

    /**
     * 字段属性（如：required=true 等）
     */
    private Map<String, String> properties;

}
