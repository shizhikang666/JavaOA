package vip.xiaonuo.biz.modular.bizprocess.service;

import vip.xiaonuo.biz.modular.bizprocess.param.process.project.*;
import vip.xiaonuo.biz.modular.bizprocess.result.base.UserProcess;

import java.util.List;

public interface BizProcessProjectService {

    public List<UserProcess> processList(BizProjectRuntimeQueryParam queryParam);

    public void  startProcess(BizProcessProjectReissueProductParam param);


    public void  startProcess(BizProcessStartProjectPlayParam param);

    public void  startProcess(BizProcessStartProjectInitParam param);

    public void  startProcess(BizProcessProjectDeliveryParam param);


    public void  startProcess(BizProcessProjectReturnParam param);



}
