package vip.xiaonuo.biz.core.handler;

import cn.dev33.satoken.annotation.handler.SaAnnotationHandlerInterface;
import cn.dev33.satoken.context.SaHolder;
import cn.dev33.satoken.exception.NotPermissionException;
import cn.dev33.satoken.exception.SaTokenException;
import cn.dev33.satoken.util.SaTokenConsts;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.extra.servlet.ServletUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.github.xiaoymin.knife4j.core.util.CommonUtils;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.expression.Expression;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.util.ContentCachingRequestWrapper;
import vip.xiaonuo.biz.core.annotation.ResourcesCheckPermission;
import vip.xiaonuo.biz.modular.bizresources.service.BizResourceService;
import vip.xiaonuo.common.util.CommonServletUtil;

import java.io.BufferedReader;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

@Slf4j
@Component
public class ResourcesCheckPermissionHandler implements SaAnnotationHandlerInterface<ResourcesCheckPermission>{

    @Resource
    private BizResourceService bizResourceService;

    private final SpelExpressionParser parser = new SpelExpressionParser();

    @Override
    public Class<ResourcesCheckPermission> getHandlerAnnotationClass() {
        return ResourcesCheckPermission.class;
    }


    @Override
    public void checkMethod(ResourcesCheckPermission annotation, Method method) {
        try {

            // 获取资源ID

            String resourceId =  CommonServletUtil.getParamFromRequest(annotation.resourcesAttrName());



//            // 解析动态code（支持SpEL）
//            StandardEvaluationContext context = new StandardEvaluationContext();
//            context.setVariable("id", resourceId);
//            Expression expression = parser.parseExpression(annotation.code());
//            String resolvedCode = expression.getValue(context, String.class);

            log.info("Checking permission for resource {} with code {}", resourceId, annotation.code());

            // 执行权限检查
            bizResourceService.checkPermissionCode(resourceId, annotation.code());

        } catch (Exception e) {

            throw new NotPermissionException(annotation.code());
        }
    }

}