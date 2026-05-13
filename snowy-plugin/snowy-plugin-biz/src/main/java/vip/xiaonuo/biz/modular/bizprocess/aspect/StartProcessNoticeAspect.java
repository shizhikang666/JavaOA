package vip.xiaonuo.biz.modular.bizprocess.aspect;

import cn.hutool.core.util.ObjectUtil;
import jakarta.annotation.Resource;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.modular.bizprocess.annotation.StartProcessNotice;
import vip.xiaonuo.biz.modular.bizprocess.param.process.base.BizBaseProcessParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.base.BizBaseProcessTreasurerParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.procure.BizProcessProcureParam;
import vip.xiaonuo.dev.api.DevSseApi;

import java.util.List;

@Component
@Aspect
public class StartProcessNoticeAspect {

    @Pointcut("@annotation(vip.xiaonuo.biz.modular.bizprocess.annotation.StartProcessNotice)")
    private void getStartProcessNoticePointCut() {
    }

    @Resource
    private DevSseApi devSseApi;

    @After("getStartProcessNoticePointCut()")
    public void logAfterMethodExecution(JoinPoint joinPoint) {
        try {
            // 获取目标方法的第一个参数
            Object arg = joinPoint.getArgs()[0];
            if (ObjectUtil.isEmpty(arg)) {
                return; // 如果参数为空，直接返回
            }

            // 根据参数类型处理
            if (arg instanceof BizBaseProcessTreasurerParam) {
                BizBaseProcessTreasurerParam param = (BizBaseProcessTreasurerParam) arg;
                sendNotices(param.getApproveUserIdList(), param.getTreasurer());
            } else if (arg instanceof BizProcessProcureParam) {
                BizProcessProcureParam param = (BizProcessProcureParam) arg;
                sendNotices(param.getApproveUserIdList(), param.getProcure());
            } else if (arg instanceof BizBaseProcessParam) {
                BizBaseProcessParam param = (BizBaseProcessParam) arg;
                sendNotices(param.getApproveUserIdList(), null);
            }
        } catch (Exception e) {
            // 记录异常日志
            System.err.println("Failed to execute logAfterMethodExecution: " + e.getMessage());
        }
    }

    private void sendNotices(List<String> ids, String uid) {
        if (ObjectUtil.isNotEmpty(ids)) {
            ids.forEach(v -> devSseApi.sendFlushProcessNoticeToClientByLoginId(v));
        }
        if (ObjectUtil.isNotEmpty(uid)) {
            devSseApi.sendFlushProcessNoticeToClientByLoginId(uid);
        }
    }
}