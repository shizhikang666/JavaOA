package vip.xiaonuo.dev.modular.job.task;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.api.ProjectApi;
import vip.xiaonuo.common.timer.CommonTimerTaskRunner;

@Slf4j
@Component
public class DevJobSaleProjectFixTimerTaskRunner implements CommonTimerTaskRunner {
    @Resource
    ProjectApi projectApi;

    @Override
    public void action() {
        projectApi.fixProjectProductItemRela();
        log.info("我是一个定时任务，正在修复产品数据，已完成");
    }
}
