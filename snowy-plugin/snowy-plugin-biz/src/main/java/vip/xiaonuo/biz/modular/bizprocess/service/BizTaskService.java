package vip.xiaonuo.biz.modular.bizprocess.service;

import cn.hutool.core.lang.Dict;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import vip.xiaonuo.biz.modular.bizprocess.param.task.base.BizTaskCompleteParam;
import vip.xiaonuo.biz.modular.bizprocess.param.task.base.BizTaskIdParam;
import vip.xiaonuo.biz.modular.bizprocess.param.task.base.BizTaskRejectParam;

import vip.xiaonuo.biz.modular.bizprocess.param.task.base.BizTaskPageParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.project.BizProjectRuntimeQueryParam;
import vip.xiaonuo.biz.modular.bizprocess.result.base.Activity;
import vip.xiaonuo.biz.modular.bizprocess.result.base.UserTask;

import java.util.List;

public interface BizTaskService {

    public Page<UserTask> page(BizTaskPageParam bizProcessPageParam) ;

    public Page<UserTask> list(BizTaskPageParam bizProcessPageParam) ;
    public Long count( ) ;



    public Page<UserTask> historyPage(BizTaskPageParam bizProcessPageParam)  ;

    public Activity runtimeActivityDetail(BizTaskIdParam bizTaskIdParam);

    public  void  rejectTask(BizTaskRejectParam param);


    public  void completeTask(BizTaskCompleteParam param);





}
