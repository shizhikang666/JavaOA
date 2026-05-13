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
package vip.xiaonuo.biz.modular.saleprojectproductitem.param;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import vip.xiaonuo.biz.modular.saleproject.param.BizProjectItemRelationParam;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 销售项目产品子表添加参数
 *
 * @author 李治磊
 * @date  2024/07/30 11:04
 **/
@Getter
@Setter
public class BizSaleProjectProductItemAddParam {

    /** 项目编号 */
    @Schema(description = "项目编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "项目编号不能为空")
    private String projectId;

    /** 产品编号 */
    @Schema(description = "产品编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "产品编号不能为空")
    private String productId;

    /** 数量 */
    @Schema(description = "数量")
    @NotNull
    @DecimalMin(value = "0",inclusive=false,message = "数量不能小于等于0")
    private BigDecimal number;

    /** 单价 */
    @Schema(description = "单价")
    @NotNull(message = "金额不能为空")
    @DecimalMin(value = "0",message = "不能小于0")
    private BigDecimal unitPrice;

    /** 优惠率 */
    @Schema(description = "优惠率")
    @NotNull(message = "金额不能为空")
    @DecimalMin(value = "0",message = "不能小于0")
    private BigDecimal discountRate;

    /** 金额 */
    @Schema(description = "金额")
    @NotNull(message = "金额不能为空")
    @DecimalMin(value = "0",message = "金额不能小于0")
    private BigDecimal price;

    @Schema(description = "备注")
    private  String remark;


    @Schema(description = "套件产品组成关系")
    private List<BizProjectItemRelationParam> children;


}
