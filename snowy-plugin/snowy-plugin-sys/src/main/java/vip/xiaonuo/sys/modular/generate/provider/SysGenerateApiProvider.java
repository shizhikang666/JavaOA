package vip.xiaonuo.sys.modular.generate.provider;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.sys.api.SysGenerateApi;
import vip.xiaonuo.sys.modular.generate.param.SysGenerateDataParams;
import vip.xiaonuo.sys.modular.generate.service.SysGenerateService;

@Service
public class SysGenerateApiProvider  implements SysGenerateApi {
    @Resource
    private SysGenerateService sysGenerateService;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void generateDefaultSysData(String tenantId, String tenantName) {
        SysGenerateDataParams sysGenerateDataParams =   new SysGenerateDataParams();
        sysGenerateDataParams.setTenantId(tenantId);
        sysGenerateDataParams.setTenantName(tenantName);
        sysGenerateService.generateTenantSysData(sysGenerateDataParams);
    }
}
