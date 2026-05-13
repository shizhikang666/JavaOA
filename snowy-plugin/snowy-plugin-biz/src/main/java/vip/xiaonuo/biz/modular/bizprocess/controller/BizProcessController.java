package vip.xiaonuo.biz.modular.bizprocess.controller;



import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.bizfilerelation.entity.BizFile;
import vip.xiaonuo.biz.modular.bizprocess.annotation.RequireApproveCheck;
import vip.xiaonuo.biz.modular.bizprocess.annotation.StartProcessNotice;
import vip.xiaonuo.biz.modular.bizprocess.param.process.base.*;
import vip.xiaonuo.biz.modular.bizprocess.param.process.payment.BizPaymentParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.personnel.BizLeaveApplicationEditParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.personnel.BizLeaveApplicationParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.procure.BizProcessProcureParam;

import vip.xiaonuo.biz.modular.bizprocess.param.process.reimbursement.BizProcessMakePaymentParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.reimbursement.BizProcessReimbursementParam;
import vip.xiaonuo.biz.modular.bizprocess.param.process.warehouse.BizProcureInWareHouseParam;
import vip.xiaonuo.biz.modular.bizprocess.result.base.BizProcessQueryResult;
import vip.xiaonuo.biz.modular.bizprocess.result.base.UserProcess;
import vip.xiaonuo.biz.modular.bizprocess.result.base.UserProcessDetail;
import vip.xiaonuo.biz.modular.bizprocess.result.base.Variable;
import vip.xiaonuo.biz.modular.bizprocess.service.BizProcessService;


import vip.xiaonuo.common.pojo.CommonResult;

import java.util.List;

@Tag(name = "流程控制器")
@RestController
@Validated
public class BizProcessController {
        @Resource
        BizProcessService bizProcessService;

        @Operation(summary = "获取用户发起的流程分页")
        @GetMapping("/biz/process/page")
        public CommonResult<Page<UserProcess>> startPage(BizProcessPageParam bizProcessPageParam)   {
                return CommonResult.data(bizProcessService.startPage(bizProcessPageParam));
        }


        @Operation(summary = "获取旗下管理用户的所有流程分页")
        @GetMapping("/biz/process/all/page")
        @SaCheckPermission("/biz/process/all/page")
        public CommonResult<Page<UserProcess>> page(BizProcessPageParam bizProcessPageParam)   {
                return CommonResult.data(bizProcessService.page(bizProcessPageParam));
        }






        @Operation(summary = "关键字查询流程")
        @PostMapping("/biz/process/query/list")
        public CommonResult<List<UserProcess>> queryList(@RequestBody @Validated BizBaseProcessQueryParam bizProcessPageParam)   {
                return CommonResult.data(bizProcessService.queryProcessList(bizProcessPageParam));
        }






        @Operation(summary = "获取用户发起的流程变量")
        @PostMapping("/biz/process/variable")
        public CommonResult<List<Variable>> getProcessVariable(@RequestBody @Validated BizProcessVariableParam param){
                return  CommonResult.data(bizProcessService.processVariable(param));
        }

        @Operation(summary = "获取用户发起的流程文件")
        @PostMapping("/biz/process/fileList")
        public CommonResult<List<BizFile>> getProcessFileList(@RequestBody @Validated BizProcessIdParam param){
                return  CommonResult.data(bizProcessService.getProcessFileList(param));
        }



        @Operation(summary = "根据流程编号获取流程信息")
        @GetMapping("/biz/process/detail")
        public  CommonResult<UserProcessDetail> getProcessDetail(BizProcessIdParam param){

                return CommonResult.data(bizProcessService.processDetail(param));
        }

        @Operation(summary = "更具指定的流程变量获取正在运行的流程")
        @GetMapping("/biz/process/query")
        public  CommonResult<List<BizProcessQueryResult>> queryProcess(BizProcessQueryParam param){
                return CommonResult.data(bizProcessService.processQuery(param));
        }




        @Operation(summary = "取消流程")
        @SaCheckPermission("/biz/process/cancel")
        @PostMapping("/biz/process/cancel")
        public  CommonResult<String> processCancel(@RequestBody @Validated BizProcessCancelParam param){
                bizProcessService.cancelProcess(param);
                return  CommonResult.ok();
        }



        @Operation(summary = "采购申请")
        @SaCheckPermission("/biz/process/procure/start")
        @StartProcessNotice
        @PostMapping("/biz/process/procure/start")
        public  CommonResult<String> processStart(@RequestBody @Validated BizProcessProcureParam param){
                bizProcessService.startProcess(param);
                return  CommonResult.ok();
        }


        @Operation(summary = "采购入库申请")
        @SaCheckPermission("/biz/process/procure/warehouse/start")
        @RequireApproveCheck("Process_procure_in_warehouse")
        @StartProcessNotice
        @PostMapping("/biz/process/procure/warehouse/start")
        public  CommonResult<String> processStart(@RequestBody @Validated BizProcureInWareHouseParam param){
                bizProcessService.startProcess(param);
                return  CommonResult.ok();
        }





        @Operation(summary = "报销申请")
        @SaCheckPermission("/biz/process/reimbursement/start")
        @PostMapping("/biz/process/reimbursement/start")
        @StartProcessNotice
        public  CommonResult<String> processStart(@RequestBody @Validated BizProcessReimbursementParam param){
                bizProcessService.startProcess(param);
                return  CommonResult.ok();
        }




        @Operation(summary = "付款申请")
        @SaCheckPermission("/biz/process/makePayment/start")
        @PostMapping("/biz/process/makePayment/start")
        @StartProcessNotice
        public  CommonResult<String> processStart(@RequestBody @Validated BizProcessMakePaymentParam param){
                bizProcessService.startProcess(param);
                return  CommonResult.ok();
        }





        @Operation(summary = "收款申请")
        @SaCheckPermission("/biz/process/payment/start")
        @RequireApproveCheck("Process_payment")
        @PostMapping("/biz/process/payment/start")
        @StartProcessNotice
        public  CommonResult<String> processStart(@RequestBody @Validated BizPaymentParam param){
                bizProcessService.startProcess(param);
                return  CommonResult.ok();
        }



        @Operation(summary = "请假出差申请")
        @RequireApproveCheck("Process_ask_leave")
        @PostMapping("/biz/process/leave/start")
        @StartProcessNotice
        public  CommonResult<String> processStart(@RequestBody @Validated BizLeaveApplicationParam param){
                bizProcessService.startProcess(param);
                return  CommonResult.ok();
        }



        @Operation(summary = "请假出差申请修改")

        @PostMapping("/biz/process/leave/edit")
        @StartProcessNotice
        public  CommonResult<String> processEdit(@RequestBody @Validated BizLeaveApplicationEditParam param){
                bizProcessService.editProcess(param);
                return  CommonResult.ok();
        }





}
