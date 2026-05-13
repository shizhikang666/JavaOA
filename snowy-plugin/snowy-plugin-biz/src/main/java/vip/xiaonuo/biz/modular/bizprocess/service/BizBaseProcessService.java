package vip.xiaonuo.biz.modular.bizprocess.service;

import cn.hutool.core.lang.Dict;

public interface BizBaseProcessService {
    void  start(String key, Dict param,Boolean approval);
    void  start(String key, Dict param);
}
