package vip.xiaonuo.dev.modular.job.task;

import com.baomidou.mybatisplus.core.plugins.IgnoreStrategy;
import com.baomidou.mybatisplus.core.plugins.InterceptorIgnoreHelper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import vip.xiaonuo.common.timer.CommonTimerTaskRunner;
import vip.xiaonuo.sys.api.SysUserApi;

@Component
@Slf4j
public class DevJobUserCompanyId  implements CommonTimerTaskRunner {

    @Resource
    SysUserApi sysUserApi;

    @Override
    public void action() {

        try {
            //忽略多租户
            InterceptorIgnoreHelper.handle(IgnoreStrategy.builder().tenantLine(true).build());
            sysUserApi.fixUserCompanyEmployeeId();
            log.info("修复用户系统标识成功");

        } finally {
            // 关闭忽略策略
            InterceptorIgnoreHelper.clearIgnoreStrategy();
        }

    }
}
