package vip.xiaonuo.biz.core.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.METHOD, ElementType.TYPE})
public @interface ResourcesCheckPermission
{
    /**
     * 需要校验的code
     */
    String code() default "";
    String resourcesAttrName() default "resourcesId";


}
