package vip.xiaonuo.biz.modular.bizprocess.aspect;


import cn.hutool.core.util.ObjectUtil;
import jakarta.annotation.Resource;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.modular.bizprocess.annotation.RequireApproveCheck;
import vip.xiaonuo.biz.modular.bizprocess.param.process.base.BizBaseProcessParam;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.sys.api.SysConfigApi;
import vip.xiaonuo.sys.pojo.ProcessConfigPojo;

import java.lang.reflect.Method;

@Component
@Aspect
public class RequireApproveCheckAspect {



    @Resource
    SysConfigApi sysConfigApi;
    /**
     *对于开启流程后强制需要选择审批人
     *
     * @author lizhilei
     * @date
     */
    @Pointcut("@annotation(vip.xiaonuo.biz.modular.bizprocess.annotation.RequireApproveCheck)")
    private void getApprovePointCut() {
    }



    @Before("getApprovePointCut()")
    public void doAfterReturning(JoinPoint joinPoint) {
        MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
        Method method = methodSignature.getMethod();
        RequireApproveCheck RequireApproveCheck = method.getAnnotation(RequireApproveCheck.class);
        String key  = RequireApproveCheck.value();
        BizBaseProcessParam param = (BizBaseProcessParam) joinPoint.getArgs()[0];
        ProcessConfigPojo config = sysConfigApi.getConfig().getProcessConfigMap().get(key);
        if(ObjectUtil.isNotEmpty(config)){
              if(!config.getOpen()){
                      return;
              }
        }
        if(ObjectUtil.isEmpty(param.getApproveUserIdList())){

            throw  new CommonException("审批人不能为空！");
        }





    }



}
