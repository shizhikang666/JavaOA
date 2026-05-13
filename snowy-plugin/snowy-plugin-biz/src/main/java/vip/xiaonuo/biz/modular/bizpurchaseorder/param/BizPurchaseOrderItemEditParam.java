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
package vip.xiaonuo.biz.modular.bizpurchaseorder.param;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 采购子单编辑参数
 *
 * @author 李治磊
 * @date  2024/09/11 15:19
 **/
@Getter
@Setter
public class BizPurchaseOrderItemEditParam {

    /** ID */
    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;



    @Schema(description = "金额")
    @DecimalMin(value = "0", message = "产品金额不能小于0")
    private BigDecimal amount;

    /** 单价 */
    @Schema(description = "单价")
    @DecimalMin(value = "0", message = "产品金额不能小于0")
    private BigDecimal unitAmount;

    /** 优惠率 */
    @Schema(description = "优惠率")
    private BigDecimal discountRate;



    @Schema(description = "运费分摊金额")
    private BigDecimal freightShareAmount;

    @Schema(description = "含运费单位成本")
    private BigDecimal unitCostWithFreight;





}
