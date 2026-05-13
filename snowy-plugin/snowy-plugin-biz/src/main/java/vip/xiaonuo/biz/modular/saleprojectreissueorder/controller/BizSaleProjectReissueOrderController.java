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
package vip.xiaonuo.biz.modular.saleprojectreissueorder.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.Getter;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.saleprojectreissueorder.param.BizSaleProjectReissueOrderQueryParam;
import vip.xiaonuo.biz.modular.saleprojectreissueorder.result.BizSaleProjectReissueOrderDetails;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.saleprojectreissueorder.entity.BizSaleProjectReissueOrder;
import vip.xiaonuo.biz.modular.saleprojectreissueorder.param.BizSaleProjectReissueOrderAddParam;
import vip.xiaonuo.biz.modular.saleprojectreissueorder.service.BizSaleProjectReissueOrderService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 项目补发单控制器
 *
 * @author 李治磊
 * @date  2024/09/19 16:20
 */
@Tag(name = "项目补发单控制器")
@RestController
@Validated
public class BizSaleProjectReissueOrderController {

    @Resource
    private BizSaleProjectReissueOrderService bizSaleProjectReissueOrderService;



    /**
     * 添加项目补发单
     *
     * @author 李治磊
     * @date  2024/09/19 16:20
     */


    @Operation(summary = "获取项目补发单列表")

    @GetMapping("/biz/saleprojectreissueorder/list/query")
    public CommonResult<List<BizSaleProjectReissueOrderDetails>> query(BizSaleProjectReissueOrderQueryParam param) {
        return  CommonResult.data(bizSaleProjectReissueOrderService.queryDetailList(param));

    }









    /**
     * 编辑项目补发单
     *
     * @author 李治磊
     * @date  2024/09/19 16:20
     */

}
