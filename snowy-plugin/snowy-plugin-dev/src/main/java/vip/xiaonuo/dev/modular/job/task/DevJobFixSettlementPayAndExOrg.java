package vip.xiaonuo.dev.modular.job.task;

import com.baomidou.mybatisplus.core.plugins.IgnoreStrategy;
import com.baomidou.mybatisplus.core.plugins.InterceptorIgnoreHelper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.api.SettlementAccountApi;
import vip.xiaonuo.common.timer.CommonTimerTaskRunner;


@Component
@Slf4j
public class DevJobFixSettlementPayAndExOrg   implements CommonTimerTaskRunner {
    @Resource
    SettlementAccountApi settlementAccountApi;

    @Override
    public void action() {
        try {
            //忽略多租户
            InterceptorIgnoreHelper.handle(IgnoreStrategy.builder().tenantLine(true).build());
            settlementAccountApi.fixSettlementPaymentExpendituresOrgAndUser();
            log.info("修复完成");
        } finally {
            // 关闭忽略策略
            InterceptorIgnoreHelper.clearIgnoreStrategy();
        }



    }
}
