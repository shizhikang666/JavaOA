package vip.xiaonuo.biz.core.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import vip.xiaonuo.biz.core.handler.ResourcesValueValidator;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// 定义注解
@Target({ ElementType.METHOD, ElementType.PARAMETER,ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ResourcesValueValidator.class) // 关联验证器
public @interface ResourcesValue {
    String message() default ""; // 验证失败时的提示信息
    String code() default "";

    String resourcesAttrName() default "resourcesId";
    Class<?>[] groups() default {}; // 组（用于分组验证）
    Class<? extends Payload>[] payload() default {}; // 负载（可用于存储附加信息）
}
