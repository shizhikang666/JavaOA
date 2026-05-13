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
package vip.xiaonuo.biz.modular.saleprojectproductinfo.controller;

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
import vip.xiaonuo.biz.modular.saleprojectproductinfo.entity.BizSaleProjectProductInfo;
import vip.xiaonuo.biz.modular.saleprojectproductinfo.param.BizSaleProjectProductInfoAddParam;
import vip.xiaonuo.biz.modular.saleprojectproductinfo.param.BizSaleProjectProductInfoEditParam;
import vip.xiaonuo.biz.modular.saleprojectproductinfo.param.BizSaleProjectProductInfoIdParam;
import vip.xiaonuo.biz.modular.saleprojectproductinfo.param.BizSaleProjectProductInfoPageParam;
import vip.xiaonuo.biz.modular.saleprojectproductinfo.service.BizSaleProjectProductInfoService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 软件打包表控制器
 *
 * @author 李治磊
 * @date  2025/01/22 11:02
 */
@Tag(name = "软件打包表控制器")
@RestController
@Validated
public class BizSaleProjectProductInfoController {

    @Resource
    private BizSaleProjectProductInfoService bizSaleProjectProductInfoService;

    /**
     * 获取软件打包表分页
     *
     * @author 李治磊
     * @date  2025/01/22 11:02
     */
    @Operation(summary = "获取软件打包表分页")
    @SaCheckPermission("/biz/saleprojectproductinfo/page")
    @GetMapping("/biz/saleprojectproductinfo/page")
    public CommonResult<Page<BizSaleProjectProductInfo>> page(BizSaleProjectProductInfoPageParam bizSaleProjectProductInfoPageParam) {
        return CommonResult.data(bizSaleProjectProductInfoService.page(bizSaleProjectProductInfoPageParam));
    }

    @Operation(summary = "获取软件打包表分页")
    @SaCheckPermission("/biz/saleprojectproductinfo/list")
    @GetMapping("/biz/saleprojectproductinfo/list")
    public CommonResult<List<BizSaleProjectProductInfo>> list(BizSaleProjectProductInfoPageParam bizSaleProjectProductInfoPageParam) {
        return CommonResult.data(bizSaleProjectProductInfoService.list(bizSaleProjectProductInfoPageParam));
    }



    /**
     * 添加软件打包表
     *
     * @author 李治磊
     * @date  2025/01/22 11:02
     */
    @Operation(summary = "添加软件打包表")
    @CommonLog("添加软件打包表")
    @SaCheckPermission("/biz/saleprojectproductinfo/add")
    @PostMapping("/biz/saleprojectproductinfo/add")
    public CommonResult<String> add(@RequestBody @Valid BizSaleProjectProductInfoAddParam bizSaleProjectProductInfoAddParam) {
        bizSaleProjectProductInfoService.add(bizSaleProjectProductInfoAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑软件打包表
     *
     * @author 李治磊
     * @date  2025/01/22 11:02
     */
    @Operation(summary = "编辑软件打包表")
    @CommonLog("编辑软件打包表")
    @SaCheckPermission("/biz/saleprojectproductinfo/edit")
    @PostMapping("/biz/saleprojectproductinfo/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizSaleProjectProductInfoEditParam bizSaleProjectProductInfoEditParam) {
        bizSaleProjectProductInfoService.edit(bizSaleProjectProductInfoEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除软件打包表
     *
     * @author 李治磊
     * @date  2025/01/22 11:02
     */
    @Operation(summary = "删除软件打包表")
    @CommonLog("删除软件打包表")
    @SaCheckPermission("/biz/saleprojectproductinfo/delete")
    @PostMapping("/biz/saleprojectproductinfo/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizSaleProjectProductInfoIdParam> bizSaleProjectProductInfoIdParamList) {
        bizSaleProjectProductInfoService.delete(bizSaleProjectProductInfoIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取软件打包表详情
     *
     * @author 李治磊
     * @date  2025/01/22 11:02
     */
    @Operation(summary = "获取软件打包表详情")
    @SaCheckPermission("/biz/saleprojectproductinfo/detail")
    @GetMapping("/biz/saleprojectproductinfo/detail")
    public CommonResult<BizSaleProjectProductInfo> detail(@Valid BizSaleProjectProductInfoIdParam bizSaleProjectProductInfoIdParam) {
        return CommonResult.data(bizSaleProjectProductInfoService.detail(bizSaleProjectProductInfoIdParam));
    }
}
