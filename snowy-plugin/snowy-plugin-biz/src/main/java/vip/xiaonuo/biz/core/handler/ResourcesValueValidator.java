package vip.xiaonuo.biz.core.handler;

import cn.hutool.core.lang.Dict;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import jakarta.annotation.Resources;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import vip.xiaonuo.biz.core.annotation.ResourcesValue;
import vip.xiaonuo.biz.modular.bizresources.service.BizResourceService;

// 定义验证器
public class ResourcesValueValidator implements ConstraintValidator<ResourcesValue, Object> {


     @Resource
    BizResourceService bizResourceService;

     String attrName;
     String code ;
    @Override
    public void initialize(ResourcesValue constraintAnnotation) {
        // 可以在这里进行初始化操作，如果需要的

          this.attrName =      constraintAnnotation.resourcesAttrName();

        this.code = constraintAnnotation.code();
    }

    @Override
    public boolean isValid(Object value, ConstraintValidatorContext constraintValidatorContext) {
        // 示例：验证字符串是否为 "valid"
        if (value == null || ObjectUtil.isEmpty( value)) {
            return false;
        }
        try {
            if(value instanceof  String){
                bizResourceService.checkPermissionCode((String) value,code);
                return true;
            }
            Dict d =  Dict.parse(value);
            bizResourceService.checkPermissionCode((String)d.get( this.attrName),code);
        }catch (Exception e){
            return  false;
        }

        return  true;


    }


}
