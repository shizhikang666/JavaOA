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
package vip.xiaonuo.biz.modular.saleprojectinvoicing.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.customer.entity.Customer;
import vip.xiaonuo.biz.modular.customer.param.CustomerIdParam;
import vip.xiaonuo.biz.modular.customer.param.CustomerPageParam;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.saleprojectinvoicing.entity.BizSaleProjectInvoicing;
import vip.xiaonuo.biz.modular.saleprojectinvoicing.param.BizSaleProjectInvoicingAddParam;
import vip.xiaonuo.biz.modular.saleprojectinvoicing.param.BizSaleProjectInvoicingEditParam;
import vip.xiaonuo.biz.modular.saleprojectinvoicing.param.BizSaleProjectInvoicingIdParam;
import vip.xiaonuo.biz.modular.saleprojectinvoicing.param.BizSaleProjectInvoicingPageParam;
import vip.xiaonuo.biz.modular.saleprojectinvoicing.service.BizSaleProjectInvoicingService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 开票信息表控制器
 *
 * @author 李治磊
 * @date  2024/09/25 09:55
 */
@Tag(name = "开票信息表控制器")
@RestController
@Validated
public class BizSaleProjectInvoicingController {

    @Resource
    private BizSaleProjectInvoicingService bizSaleProjectInvoicingService;



    /**
     * 获取开票信息表分页
     *
     * @author 李治磊
     * @date  2024/09/25 09:55
     */
    @Operation(summary = "获取开票信息表分页")
    @SaCheckPermission("/biz/saleprojectinvoicing/page")
    @GetMapping("/biz/saleprojectinvoicing/page")
    public CommonResult<Page<BizSaleProjectInvoicing>> page(BizSaleProjectInvoicingPageParam bizSaleProjectInvoicingPageParam) {
        return CommonResult.data(bizSaleProjectInvoicingService.page(bizSaleProjectInvoicingPageParam));
    }



    @Operation(summary = "获取指定客户的最近开票信息")
    @GetMapping("/biz/saleprojectinvoicing/customer")
    public CommonResult<BizSaleProjectInvoicing> page(@Valid  CustomerIdParam param) {
        return CommonResult.data(bizSaleProjectInvoicingService.findLastEntityByCustomerId(param.getId()));
    }




    @Operation(summary = "标记开票信息为已完成")
    @SaCheckPermission("/biz/saleprojectinvoicing/complete")
    @PostMapping("/biz/saleprojectinvoicing/complete")
    public CommonResult<String> page(@Valid @RequestBody BizSaleProjectInvoicingIdParam bizSaleProjectInvoicingIdParam) {
        bizSaleProjectInvoicingService.complete(bizSaleProjectInvoicingIdParam);
        return CommonResult.ok();
    }


    /**
     * 获取开票信息表详情
     *
     * @author 李治磊
     * @date  2024/09/25 09:55
     */
    @Operation(summary = "获取开票信息表详情")
    @SaCheckPermission("/biz/saleprojectinvoicing/detail")
    @GetMapping("/biz/saleprojectinvoicing/detail")
    public CommonResult<BizSaleProjectInvoicing> detail(@Valid BizSaleProjectInvoicingIdParam bizSaleProjectInvoicingIdParam) {
        return CommonResult.data(bizSaleProjectInvoicingService.detail(bizSaleProjectInvoicingIdParam));
    }
}
