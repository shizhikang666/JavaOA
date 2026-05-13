package vip.xiaonuo.sys.modular.sysConfig.provider;

import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import vip.xiaonuo.sys.api.SysConfigApi;
import vip.xiaonuo.sys.modular.sysConfig.service.SysConfigService;
import vip.xiaonuo.sys.pojo.SysConfigPojo;

@Service
public class SysConfigProvider implements SysConfigApi {

    @Resource
    SysConfigService service;

    @Override
    public SysConfigPojo getConfig() {
        return JSONUtil.toBean(service.getConfigJson(),SysConfigPojo.class);
    }
}
