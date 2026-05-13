package vip.xiaonuo.dev.modular.job.task;

import com.baomidou.mybatisplus.core.plugins.IgnoreStrategy;
import com.baomidou.mybatisplus.core.plugins.InterceptorIgnoreHelper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.api.ProjectApi;
import vip.xiaonuo.biz.api.VacationApi;
import vip.xiaonuo.common.timer.CommonTimerTaskRunner;
import vip.xiaonuo.sys.api.SysUserApi;

@Component
@Slf4j
public class DevJobAnnualLeave implements CommonTimerTaskRunner {
    @Resource
    VacationApi vacationApi;


    @Resource
    SysUserApi sysUserApi;


    @Override
    public void action() {
        try {
            //忽略多租户
            InterceptorIgnoreHelper.handle(IgnoreStrategy.builder().tenantLine(true).build());
            sysUserApi.getUserIdList().forEach(v->{
                vacationApi.refreshAnnualLeave(v);
            });
            log.info("刷新年假完成");

        } finally {
            // 关闭忽略策略
            InterceptorIgnoreHelper.clearIgnoreStrategy();
        }


    }
}
