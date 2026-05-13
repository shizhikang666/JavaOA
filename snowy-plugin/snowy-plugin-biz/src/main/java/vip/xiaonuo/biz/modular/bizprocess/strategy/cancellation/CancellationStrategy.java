package vip.xiaonuo.biz.modular.bizprocess.strategy.cancellation;

import vip.xiaonuo.biz.modular.bizprocess.param.process.base.BizProcessCancelParam;

public interface CancellationStrategy {
    public  void  cancel(BizProcessCancelParam param);
}
