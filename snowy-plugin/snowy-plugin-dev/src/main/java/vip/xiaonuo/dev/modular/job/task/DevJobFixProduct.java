package vip.xiaonuo.dev.modular.job.task;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.api.ProjectApi;
import vip.xiaonuo.common.timer.CommonTimerTaskRunner;

@Component
@Slf4j
public class DevJobFixProduct implements CommonTimerTaskRunner {
    @Resource
    ProjectApi projectApi;
    @Override
    public void action() {
        projectApi.fixProductItem();
    }
}
