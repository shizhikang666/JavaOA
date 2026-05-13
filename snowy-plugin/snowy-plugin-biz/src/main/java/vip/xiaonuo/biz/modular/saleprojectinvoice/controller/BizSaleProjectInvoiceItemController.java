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
package vip.xiaonuo.biz.modular.saleprojectinvoice.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.saleprojectinvoice.entity.BizSaleProjectInvoiceItem;
import vip.xiaonuo.biz.modular.saleprojectinvoice.param.BizSaleProjectInvoiceItemAddParam;
import vip.xiaonuo.biz.modular.saleprojectinvoice.param.BizSaleProjectInvoiceItemEditParam;
import vip.xiaonuo.biz.modular.saleprojectinvoice.param.BizSaleProjectInvoiceItemIdParam;
import vip.xiaonuo.biz.modular.saleprojectinvoice.param.BizSaleProjectInvoiceItemPageParam;
import vip.xiaonuo.biz.modular.saleprojectinvoice.service.BizSaleProjectInvoiceItemService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 项目产品发货子单控制器
 *
 * @author 李治磊
 * @date  2024/08/30 10:44
 */
@Tag(name = "项目产品发货子单控制器")
@RestController
@Validated
public class BizSaleProjectInvoiceItemController {

    @Resource
    private BizSaleProjectInvoiceItemService bizSaleProjectInvoiceItemService;

    /**
     * 获取项目产品发货子单分页
     *
     * @author 李治磊
     * @date  2024/08/30 10:44
     */
    @Operation(summary = "获取项目产品发货子单分页")
    @SaCheckPermission("/biz/saleprojectinvoiceItem/page")
    @GetMapping("/biz/saleprojectinvoiceItem/page")
    public CommonResult<Page<BizSaleProjectInvoiceItem>> page(BizSaleProjectInvoiceItemPageParam bizSaleProjectInvoiceItemPageParam) {
        return CommonResult.data(bizSaleProjectInvoiceItemService.page(bizSaleProjectInvoiceItemPageParam));
    }


}
