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
package vip.xiaonuo.biz.modular.bizproduct.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 产品管理添加参数
 *
 * @author 李治磊
 * @date  2024/07/20 20:18
 **/
@Getter
@Setter
public class BizProductAddParam {

    /** 产品名称 */
    @Schema(description = "产品名称")
    @NotBlank(message = "产品名称不能为空")
    private String productName;

    @NotBlank(message = "产品类型不能为空")
    @Schema(description = "产品类型 单品or套件")
    private  String  category;

    /** 产品分类 */
    @NotBlank(message = "产品分类不能为空")
    @Schema(description = "产品分类")
    private String productCategory;

    /** 安全库存 */
    @NotNull (message = "安全库存不能为空")
    @Schema(description = "安全库存")
    private BigDecimal safetyStock;

    /** 采购价格 */
    @NotNull (message = "采购价格不能为空")
    @Schema(description = "采购价格")
    private BigDecimal purchasePrice;

    /** 销售价格 */

    @NotNull (message = "销售价格不能为空")
    @Schema(description = "销售价格")
    private BigDecimal salePrice;

    /** 最低售价 */
    @NotNull (message = "最低售价不能为空")
    @Schema(description = "最低售价")
    private BigDecimal minPrice;


    @Schema(description = "套件产品列表")
    private List<KitProductParam> productList;

    @Schema(description = "规格")
    private String specs;

    @Schema(description = "封面图片")
    private  String coverImage;


}

