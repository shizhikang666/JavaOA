package vip.xiaonuo.biz.modular.bizprocess.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.modular.bizprocess.strategy.cancellation.CancellationStrategy;

import java.util.Map;

@Component
public class CancellationStrategyFactory {
    private final Map<String, CancellationStrategy> strategies;

    @Autowired
    public CancellationStrategyFactory(Map<String, CancellationStrategy> strategies) {
        this.strategies = strategies;
    }

    public CancellationStrategy getStrategy(String type) {
        CancellationStrategy strategy = strategies.get(type);
        if (strategy == null) {
            String defaultType = "default";
            return  strategies.get(defaultType);
//            throw new IllegalArgumentException("该流程不能取消未找到取消流程！");
        }
        return strategy;
    }
}
