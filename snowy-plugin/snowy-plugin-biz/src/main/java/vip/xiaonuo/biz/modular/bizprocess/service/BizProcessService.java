package vip.xiaonuo.biz.modular.bizprocess.service;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import vip.xiaonuo.biz.modular.bizfilerelation.entity.BizFile;
import vip.xiaonuo.biz.modular.bizprocess.param.process.base.*;
import vip.xiaonuo.biz.modular.bizprocess.param.process.payment.BizPaymentParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.personnel.BizLeaveApplicationEditParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.personnel.BizLeaveApplicationParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.procure.BizProcessProcureParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.project.BizProcessProjectDeliveryParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.project.BizProcessProjectReissueProductParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.project.BizProcessStartProjectInitParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.project.BizProcessStartProjectPlayParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.reimbursement.BizProcessMakePaymentParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.reimbursement.BizProcessReimbursementParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.warehouse.BizProcureInWareHouseParam;
import vip.xiaonuo.biz.modular.bizprocess.result.base.BizProcessQueryResult;
import vip.xiaonuo.biz.modular.bizprocess.result.base.UserProcess;
import vip.xiaonuo.biz.modular.bizprocess.result.base.UserProcessDetail;
import vip.xiaonuo.biz.modular.bizprocess.result.base.Variable;

import java.util.List;

public interface BizProcessService  {



    public Page<UserProcess> startPage(BizProcessPageParam bizProcessPageParam)  ;

    public Page<UserProcess> page(BizProcessPageParam bizProcessPageParam)  ;

    public UserProcessDetail processDetail(BizProcessIdParam param);

    public  List<BizFile> getProcessFileList(BizProcessIdParam param);

    public void  cancelProcess(BizProcessCancelParam param);


    public void  startProcess(BizProcessProcureParam param);

    public void  startProcess(BizProcureInWareHouseParam param);

    public void  startProcess(BizProcessReimbursementParam param);
    public void  startProcess(BizProcessMakePaymentParam param);

    public void  startProcess(BizPaymentParam param);
    public void  startProcess(BizLeaveApplicationParam param);

    public  void  editProcess(BizLeaveApplicationEditParam param);




    public List<Variable> processVariable(BizProcessVariableParam param);


    public List<BizProcessQueryResult> processQuery(BizProcessQueryParam param);;

    public  List<UserProcess> queryProcessList(BizBaseProcessQueryParam param);






}
