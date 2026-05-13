/*
 * Copyright [2022] [https://www.xiaonuo.vip]
 *
 * Snowy采用APACHE LICENSE 2.0开源协议，您在使用过程中，需要注意以下几点：
 *
 * 1.请不要删除和修改根目录下的LICENSE文件。
 * 2.请不要删除和修改Snowy源码头部的版权声明。
 * 3.本项目代码可免费商业使用，商业使用请保留源码和相关描述文件的项目出处，作者声明等。
 * 4.分发源码时候，请注明软件出处 https://www.xiaonuo.vip
 * 5.不可二次分发开源参与同类竞品，如有想法可联系团队xiaonuobase@qq.com商议合作。
 * 6.若您的项目无法满足以上几点，需要更多功能代码，获取Snowy商业授权许可，请在官网购买授权，地址为 https://www.xiaonuo.vip
 */
package vip.xiaonuo.biz.modular.customer.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.customer.param.*;
import vip.xiaonuo.biz.modular.customer.result.CustomerDetail;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.customer.entity.Customer;
import vip.xiaonuo.biz.modular.customer.service.CustomerService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 客户控制器
 *
 * @author 李治磊
 * @date  2024/07/16 15:50
 */
@Tag(name = "客户控制器")
@RestController
@Validated
public class CustomerController {

    @Resource
    private CustomerService customerService;

    /**
     * 获取客户分页
     *
     * @author 李治磊
     * @date  2024/07/16 15:50
     */
    @Operation(summary = "获取客户分页")
    @SaCheckPermission("/biz/customer/page")
    @GetMapping("/biz/customer/page")
    public CommonResult<Page<Customer>> page(CustomerPageParam customerPageParam) {
        return CommonResult.data(customerService.page(customerPageParam));
    }





    /**
     * 添加客户
     *
     * @author 李治磊
     * @date  2024/07/16 15:50
     */
    @Operation(summary = "添加客户")
    @CommonLog("添加客户")
    @SaCheckPermission("/biz/customer/add")
    @PostMapping("/biz/customer/add")
    public CommonResult<String> add(@RequestBody @Valid CustomerAddParam customerAddParam) {
        customerService.add(customerAddParam);
        return CommonResult.ok();
    }


    @Operation(summary = "获取客户详情列表")
    @CommonLog("获取客户详情列表")
    @SaCheckPermission("/biz/customer/detail/list")
    @PostMapping("/biz/customer/detail/list")
    public CommonResult<List<CustomerDetail>> detailList(@RequestBody @Valid CustomerListParam param) {

        return CommonResult.data( customerService.detailList(param));
    }
    /**
     * 编辑客户
     *
     * @author 李治磊
     * @date  2024/07/16 15:50
     */
    @Operation(summary = "编辑客户")
    @CommonLog("编辑客户")
    @SaCheckPermission("/biz/customer/edit")
    @PostMapping("/biz/customer/edit")
    public CommonResult<String> edit(@RequestBody @Valid CustomerEditParam customerEditParam) {
        customerService.edit(customerEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除客户
     *
     * @author 李治磊
     * @date  2024/07/16 15:50
     */
    @Operation(summary = "删除客户")
    @CommonLog("删除客户")
    @SaCheckPermission("/biz/customer/delete")
    @PostMapping("/biz/customer/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<CustomerIdParam> customerIdParamList) {
        customerService.delete(customerIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取客户详情
     *
     * @author 李治磊
     * @date  2024/07/16 15:50
     */
    @Operation(summary = "获取客户详情")
    @SaCheckPermission("/biz/customer/detail")
    @GetMapping("/biz/customer/detail")
    public CommonResult<Customer> detail(@Valid CustomerIdParam customerIdParam) {
        return CommonResult.data(customerService.detail(customerIdParam));
    }


    @Operation(summary = "重新分配客户负责人")
    @SaCheckPermission("/biz/customer/head/edit")
    @PostMapping("/biz/customer/head/edit")
    @CommonLog("修改负责人")
    public  CommonResult<String> editCustomerHead(@RequestBody @Valid CustomerHeadEditParam param){
        customerService.editCustomerHead(param);
        return  CommonResult.ok();


    }




}
