package vip.xiaonuo.biz.modular.bizprocess.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.modular.bizprocess.strategy.activityparticipantquery.ActivityParticipantQueryStrategy;
import vip.xiaonuo.biz.modular.bizprocess.strategy.cancellation.CancellationStrategy;
import vip.xiaonuo.common.exception.CommonException;

import java.util.Map;


@Component
public class ActivityParticipantQueryStrategyFactory {

    private final Map<String, ActivityParticipantQueryStrategy> strategies;

    @Autowired
    public ActivityParticipantQueryStrategyFactory(Map<String, ActivityParticipantQueryStrategy> strategies) {
        this.strategies = strategies;
    }

    public ActivityParticipantQueryStrategy getStrategy(String type) {
        ActivityParticipantQueryStrategy strategy = strategies.get(type);
        if (strategy == null) {
           throw new CommonException("未找到活动类型策略{}",type);
        }
        return strategy;
    }
}
