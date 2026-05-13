package vip.xiaonuo.biz.modular.bizprocess.controller;


import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.util.ObjectUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.bizprocess.annotation.RequireApproveCheck;
import vip.xiaonuo.biz.modular.bizprocess.annotation.StartProcessNotice;
import vip.xiaonuo.biz.modular.bizprocess.param.process.project.*;
import vip.xiaonuo.biz.modular.bizprocess.result.base.UserProcess;
import vip.xiaonuo.biz.modular.bizprocess.service.BizProcessProjectService;
import vip.xiaonuo.biz.modular.bizprocess.service.BizProcessService;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.pojo.CommonResult;

import java.util.List;

@Tag(name = "流程控制器")
@RestController
@Validated
public class BizProcessProjectController {
    @Resource
    BizProcessProjectService bizProcessService;



    @GetMapping("biz/process/project/runtime/query/list")
    public  CommonResult<List<UserProcess>> processList(BizProjectRuntimeQueryParam queryParam){
      return  CommonResult.data( bizProcessService.processList(queryParam));

    }



    @Operation(summary = "启动添加项目收款进度流程")
    @SaCheckPermission("/biz/process/project/play/start")
    @PostMapping("/biz/process/project/play/start")
    @StartProcessNotice
    public CommonResult<String> processStart(@RequestBody @Validated BizProcessStartProjectPlayParam param){
        bizProcessService.startProcess(param);
        return  CommonResult.ok();
    }
    @Operation(summary = "启动项目初始流程")
    @SaCheckPermission("/biz/process/project/init/start")
    @RequireApproveCheck("Process_sale_project_init")
    @StartProcessNotice
    @PostMapping("/biz/process/project/init/start")
    public CommonResult<String> processStart(@RequestBody @Validated BizProcessStartProjectInitParam param){
        bizProcessService.startProcess(param);
        return  CommonResult.ok();
    }

    @Operation(summary = "启动项目发货")
    @SaCheckPermission("/biz/process/project/delivery/start")
    @RequireApproveCheck("Process_sale_project_delivery")
    @PostMapping("/biz/process/project/delivery/start")
    @StartProcessNotice
    public  CommonResult<String> processStart(@RequestBody @Validated BizProcessProjectDeliveryParam param){
        bizProcessService.startProcess(param);
        return  CommonResult.ok();
    }


    @Operation(summary = "填写项目补发单")
    @SaCheckPermission("/biz/process/project/reissue/start")
    @RequireApproveCheck("Process_project_reissue_product")
    @PostMapping("/biz/process/project/reissue/start")
    @StartProcessNotice
    public  CommonResult<String> processStart(@RequestBody @Validated BizProcessProjectReissueProductParam param){
        bizProcessService.startProcess(param);
        return  CommonResult.ok();
    }






    @Operation(summary = "填写项目退货申请单")
    @SaCheckPermission("/biz/process/project/return/start")
    @RequireApproveCheck("Process_sale_project_product_return")
    @PostMapping("/biz/process/project/return/start")
    @StartProcessNotice
    public  CommonResult<String> processStart(@RequestBody @Validated BizProcessProjectReturnParam param){
        bizProcessService.startProcess(param);
        return  CommonResult.ok();
    }

















}
