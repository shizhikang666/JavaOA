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
package vip.xiaonuo.biz.modular.saleprojectproductitemrelation.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.saleprojectproductitem.entity.BizSaleProjectProductItem;
import vip.xiaonuo.biz.modular.saleprojectproductitem.param.BizSaleProjectProductItemIdParam;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.entity.SaleProjectProductItemRelation;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.param.SaleProjectProductItemRelationAddParam;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.param.SaleProjectProductItemRelationEditParam;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.param.SaleProjectProductItemRelationIdParam;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.param.SaleProjectProductItemRelationPageParam;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.service.SaleProjectProductItemRelationService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 发货产品关系用于保存套件产品关系控制器
 *
 * @author 李治磊
 * @date  2024/10/14 13:51
 */
@Tag(name = "发货产品关系用于保存套件产品关系控制器")
@RestController
@Validated
public class SaleProjectProductItemRelationController {

    @Resource
    SaleProjectProductItemRelationService   saleProjectProductItemRelationService;


    @Operation(summary = "获取销售项目产品套件数据信息")
    @PostMapping("/biz/saleprojectproductitemrelation/list")
    public CommonResult<List<SaleProjectProductItemRelation>> list(@RequestBody @Valid @NotEmpty(message = "集合不能为空") List<SaleProjectProductItemRelationIdParam> params) {
        return  CommonResult.data( saleProjectProductItemRelationService.queryListWhitObjectId(params.stream().map(SaleProjectProductItemRelationIdParam::getId).toList()));
    }



    @Operation(summary = "")
    @PostMapping("/biz/saleprojectproductitemrelation/mark/edit")
    public  CommonResult<String> editMark(@RequestBody @Valid  SaleProjectProductItemRelationEditParam param){
        saleProjectProductItemRelationService.editMark(param);
        return  CommonResult.ok();
    }



}
