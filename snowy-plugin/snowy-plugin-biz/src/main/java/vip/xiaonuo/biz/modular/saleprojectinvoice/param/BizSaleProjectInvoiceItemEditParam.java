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
package vip.xiaonuo.biz.modular.saleprojectinvoice.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 项目产品发货子单编辑参数
 *
 * @author 李治磊
 * @date  2024/08/30 10:44
 **/
@Getter
@Setter
public class BizSaleProjectInvoiceItemEditParam {

    /** 物流主单编号 */
    @Schema(description = "物流主单编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "invoiceId不能为空")
    private String invoiceId;

    /** 产品子单编号 */
    @Schema(description = "产品子单编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "projectProductItemId不能为空")
    private String projectProductItemId;

    /** 发货仓库库编号 */
    @Schema(description = "发货仓库库编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "warehousesId不能为空")
    private String warehousesId;

    /** 发货数量 */
    @Schema(description = "发货数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "amount不能为空")
    private BigDecimal amount;

}
