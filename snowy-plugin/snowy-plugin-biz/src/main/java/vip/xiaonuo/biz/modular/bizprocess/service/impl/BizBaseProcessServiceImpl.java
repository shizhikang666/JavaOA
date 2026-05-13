package vip.xiaonuo.biz.modular.bizprocess.service.impl;

import cn.hutool.core.lang.Dict;
import cn.hutool.core.util.ObjectUtil;
import jakarta.annotation.Resource;
import org.camunda.bpm.engine.IdentityService;
import org.camunda.bpm.engine.RuntimeService;
import org.camunda.bpm.engine.runtime.ProcessInstance;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.modular.bizprocess.enums.BizProcessCategoryEnums;
import vip.xiaonuo.biz.modular.bizprocess.service.BizBaseProcessService;


@Service
public class BizBaseProcessServiceImpl implements BizBaseProcessService {
    @Resource
    IdentityService identityService;
    @Resource
    private RuntimeService runtimeService;
    @Override
    public void start(String key, Dict param,Boolean approval) {
        param.set("approval",approval);
        this.start(key,param);

    }

    @Override
    public void start(String key, Dict param) {
        param.set("tenantId",StpLoginUserUtil.getLoginUser().getTenantId())
              .set("approval",true)
              .set("org",StpLoginUserUtil.getLoginUser().getOrgId());
        if(!ObjectUtil.isNotEmpty(param.get("approval"))){
                    param.set("approval",true);
        }
        try {
            identityService.setAuthenticatedUserId(StpLoginUserUtil.getLoginUser().getId());

            runtimeService.startProcessInstanceByKey(key, param);
        }finally {
            identityService.setAuthenticatedUserId(null);
        }

    }
}
