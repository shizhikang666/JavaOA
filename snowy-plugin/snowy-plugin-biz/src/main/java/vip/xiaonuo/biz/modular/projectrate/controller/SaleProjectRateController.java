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
package vip.xiaonuo.biz.modular.projectrate.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.projectrate.param.*;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.projectrate.entity.SaleProjectRate;
import vip.xiaonuo.biz.modular.projectrate.service.SaleProjectRateService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 销售项目客户点评控制器
 *
 * @author 李治磊
 * @date  2024/12/21 09:31
 */
@Tag(name = "销售项目客户点评控制器")
@RestController
@Validated
public class SaleProjectRateController {

    @Resource
    private SaleProjectRateService saleProjectRateService;

    /**
     * 获取销售项目客户点评分页
     *
     * @author 李治磊
     * @date  2024/12/21 09:31
     */
    @Operation(summary = "获取销售项目客户点评分页")
    @GetMapping("/biz/projectrate/page")
    public CommonResult<Page<SaleProjectRate>> page(SaleProjectRatePageParam saleProjectRatePageParam) {
        return CommonResult.data(saleProjectRateService.page(saleProjectRatePageParam));
    }

    /**
     * 添加销售项目客户点评
     *
     * @author 李治磊
     * @date  2024/12/21 09:31
     */
    @Operation(summary = "添加销售项目客户点评")
    @PostMapping("/biz/projectrate/add")
    public CommonResult<String> add(@RequestBody @Valid SaleProjectRateAddParam saleProjectRateAddParam) {
        saleProjectRateService.add(saleProjectRateAddParam);
        return CommonResult.ok();
    }


    @Operation(summary = "获取销售项目客户点评列表")
    @GetMapping("/biz/projectrate/list")
    public CommonResult<List<SaleProjectRate>> detail(@Valid SaleProjectRateQueryParam param) {
        return CommonResult.data(saleProjectRateService.list(param));
    }

    /**
     * 删除销售项目客户点评
     *
     * @author 李治磊
     * @date  2024/12/21 09:31
     */
    @Operation(summary = "删除销售项目客户点评")
    @CommonLog("删除销售项目客户点评")
    @SaCheckPermission("/biz/projectrate/delete")
    @PostMapping("/biz/projectrate/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<SaleProjectRateIdParam> saleProjectRateIdParamList) {
        saleProjectRateService.delete(saleProjectRateIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取销售项目客户点评详情
     *
     * @author 李治磊
     * @date  2024/12/21 09:31
     */

}
