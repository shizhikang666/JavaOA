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
package vip.xiaonuo.biz.modular.saleprojectproductitem.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.saleproject.param.BizSaleProjectIdParam;
import vip.xiaonuo.biz.modular.saleprojectproductitem.param.*;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.saleprojectproductitem.entity.BizSaleProjectProductItem;
import vip.xiaonuo.biz.modular.saleprojectproductitem.service.BizSaleProjectProductItemService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 销售项目产品子表控制器
 *
 * @author 李治磊
 * @date  2024/07/30 11:04
 */
@Tag(name = "销售项目产品子表控制器")
@RestController
@Validated
public class BizSaleProjectProductItemController {

    @Resource
    private BizSaleProjectProductItemService bizSaleProjectProductItemService;



    @Operation(summary = "设置销售项目产品子表标记")
    @PostMapping("/biz/saleprojectproductitem/mark/edit")
    public  CommonResult<String> editMark(@RequestBody @Valid BizSaleProjectProductEditMarkParam param) {

        bizSaleProjectProductItemService.editMark(param);

        return  CommonResult.ok();
    }



//    @Operation(summary = "获取销售项目产品子表列表")
//    @SaCheckPermission("/biz/saleprojectproductitem/list")
//    @GetMapping("/biz/saleprojectproductitem/list")
//    public CommonResult<List<BizSaleProjectProductItem>> list(BizSaleProjectIdParam bizSaleProjectIdParam) {
//      return  CommonResult.data(  bizSaleProjectProductItemService.listByProjectId(bizSaleProjectIdParam.getId()));
//
//    }
//



    /**
     * 获取销售项目产品子表分页
     *
     * @author 李治磊
     * @date  2024/07/30 11:04
     */
//    @Operation(summary = "获取销售项目产品子表分页")
//    @SaCheckPermission("/biz/saleprojectproductitem/page")
//    @GetMapping("/biz/saleprojectproductitem/page")
//    public CommonResult<Page<BizSaleProjectProductItem>> page(BizSaleProjectProductItemPageParam bizSaleProjectProductItemPageParam) {
//        return CommonResult.data(bizSaleProjectProductItemService.page(bizSaleProjectProductItemPageParam));
//    }

    /**
     * 添加销售项目产品子表
     *
     * @author 李治磊
     * @date  2024/07/30 11:04
     */
//    @Operation(summary = "添加销售项目产品子表")
//    @CommonLog("添加销售项目产品子表")
//    @SaCheckPermission("/biz/saleprojectproductitem/add")
//    @PostMapping("/biz/saleprojectproductitem/add")
//    public CommonResult<String> add(@RequestBody @Valid BizSaleProjectProductItemAddParam bizSaleProjectProductItemAddParam) {
//        bizSaleProjectProductItemService.add(bizSaleProjectProductItemAddParam);
//        return CommonResult.ok();
//    }

    /**
     * 编辑销售项目产品子表
     *
     * @author 李治磊
     * @date  2024/07/30 11:04
     */
//    @Operation(summary = "编辑销售项目产品子表")
//    @CommonLog("编辑销售项目产品子表")
//    @SaCheckPermission("/biz/saleprojectproductitem/edit")
//    @PostMapping("/biz/saleprojectproductitem/edit")
//    public CommonResult<String> edit(@RequestBody @Valid BizSaleProjectProductItemEditParam bizSaleProjectProductItemEditParam) {
//        bizSaleProjectProductItemService.edit(bizSaleProjectProductItemEditParam);
//        return CommonResult.ok();
//    }

    /**
     * 删除销售项目产品子表
     *
     * @author 李治磊
     * @date  2024/07/30 11:04
     */
//    @Operation(summary = "删除销售项目产品子表")
//    @CommonLog("删除销售项目产品子表")
//    @SaCheckPermission("/biz/saleprojectproductitem/delete")
//    @PostMapping("/biz/saleprojectproductitem/delete")
//    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
//                                                   List<BizSaleProjectProductItemIdParam> bizSaleProjectProductItemIdParamList) {
//        bizSaleProjectProductItemService.delete(bizSaleProjectProductItemIdParamList);
//        return CommonResult.ok();
//    }

    /**
     * 获取销售项目产品子表详情
     *
     * @author 李治磊
     * @date  2024/07/30 11:04
     */
//    @Operation(summary = "获取销售项目产品子表详情")
//    @SaCheckPermission("/biz/saleprojectproductitem/detail")
//    @GetMapping("/biz/saleprojectproductitem/detail")
//    public CommonResult<BizSaleProjectProductItem> detail(@Valid BizSaleProjectProductItemIdParam bizSaleProjectProductItemIdParam) {
//        return CommonResult.data(bizSaleProjectProductItemService.detail(bizSaleProjectProductItemIdParam));
//    }
}
