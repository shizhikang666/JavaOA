package vip.xiaonuo.biz.modular.bizprocess.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import vip.xiaonuo.biz.modular.bizprocess.param.task.base.*;

import vip.xiaonuo.biz.modular.bizprocess.result.base.Activity;
import vip.xiaonuo.biz.modular.bizprocess.result.base.UserTask;
import vip.xiaonuo.biz.modular.bizprocess.service.BizTaskService;
import vip.xiaonuo.common.pojo.CommonResult;

import java.util.List;

@Tag(name = "任务控制器")
@RestController
@Validated
public class BizTaskController {


    @Resource
    BizTaskService bizTaskService;


    @Operation(summary = "获取用户任务分页")
    @GetMapping("/biz/task/page")
    public CommonResult<Page<UserTask>> page(BizTaskPageParam param)   {
        return CommonResult.data(bizTaskService.page(param));
    }


    @Operation(summary = "获取用户任务分页")
    @GetMapping("/biz/task/list")
    public CommonResult<Page<UserTask>> list(BizTaskPageParam param)   {
        return CommonResult.data(bizTaskService.list(param));
    }



    @Operation(summary = "获取用户任务数量")
    @GetMapping("/biz/task/count")
    public CommonResult<Long> count( )   {
        return CommonResult.data(bizTaskService.count());
    }




    @Operation(summary = "获取用户历史任务分页")
    @GetMapping("/biz/task/history/page")
    public CommonResult<Page<UserTask>> historyPage(BizTaskPageParam param)   {
        return CommonResult.data(bizTaskService.historyPage(param));
    }

    @Operation(summary = "驳回审批")
    @SaCheckLogin
    @PostMapping("/biz/task/reject")
    public  CommonResult<String> taskReject(@RequestBody @Validated BizTaskRejectParam param) {
        bizTaskService.rejectTask(param);
        return  CommonResult.ok();
    }



    @Operation(summary = "审批任务")
    @SaCheckPermission("/biz/task/approve")
    @PostMapping("/biz/task/approve")
    public  CommonResult<String> taskApprove(@RequestBody @Validated BizTaskCompleteParam param) {
        bizTaskService.completeTask(param);
        return  CommonResult.ok();
    }


    @Operation(description = "获取正在运行的任务详细信息")
    @GetMapping("/biz/task/runtime/activity/detail")
    public  CommonResult<Activity> runtimeActivityDetail(BizTaskIdParam idParam){
           return CommonResult.data( bizTaskService.runtimeActivityDetail(idParam));


    }






}
