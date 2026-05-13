package vip.xiaonuo.biz.modular.bizresources.service.imp;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.modular.bizrelation.entity.BizRelation;
import vip.xiaonuo.biz.modular.bizrelation.param.BizRelaQueryParam;
import vip.xiaonuo.biz.modular.bizrelation.service.BizRelationService;
import vip.xiaonuo.biz.modular.bizresources.service.BizResourceService;
import vip.xiaonuo.common.exception.CommonException;

import java.util.List;


@Service
public class BizResourceServiceImp  implements BizResourceService {
    @Resource
    private BizRelationService bizRelationService;

    @Override
    public void checkPermissionCode(String resourceId, String code) {


        if(ObjectUtil.isEmpty(resourceId)){
            throw  new CommonException("没有此资源权限");
        }
       List<BizRelation> bizRelations = bizRelationService.queryRelation(new BizRelaQueryParam().setObjectId(resourceId).setTargetId(StpLoginUserUtil.getLoginUser().getId()));
       if(ObjectUtil.isEmpty(bizRelations)){
           throw  new CommonException("没有此资源权限");
       }

       if(ObjectUtil.isEmpty(code)){
           return;
       }

        List<String> strings =      JSONUtil.toList(bizRelations.get(0).getExtJson(),String.class);


       if(!strings.contains(code)){
           throw  new CommonException("没有权限");
       }




    }
}
