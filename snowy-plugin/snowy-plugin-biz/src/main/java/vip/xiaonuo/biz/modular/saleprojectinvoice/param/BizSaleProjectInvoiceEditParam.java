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
 * 项目产品发货主单编辑参数
 *
 * @author 李治磊
 * @date  2024/08/30 10:30
 **/
@Getter
@Setter
public class BizSaleProjectInvoiceEditParam {

    /** ID */
    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;

    /** 项目编号 */
    @Schema(description = "项目编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "projectId不能为空")
    private String projectId;

    /** 操作编号，存储关联的流水编号 */
    @Schema(description = "操作编号，存储关联的流水编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "processId不能为空")
    private String processId;

    /** 收货人 */
    @Schema(description = "收货人", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "consignee不能为空")
    private String consignee;

    /** 物流类型 */
    @Schema(description = "物流类型", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "logisticsCategory不能为空")
    private String logisticsCategory;

    /** 联系电话 */
    @Schema(description = "联系电话", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "phone不能为空")
    private String phone;

    /** 物流单号 */
    @Schema(description = "物流单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "logisticsId不能为空")
    private String logisticsId;

    /** 运费 */
    @Schema(description = "运费", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "freight不能为空")
    private BigDecimal freight;

    /** 出库时间 */
    @Schema(description = "出库时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "freightTime不能为空")
    private Date freightTime;

    /** 运费支付方式 */
    @Schema(description = "运费支付方式", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "freightCategory不能为空")
    private String freightCategory;

    /** 收货单位 */
    @Schema(description = "收货单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "unit不能为空")
    private String unit;

    /** 收货地址 */
    @Schema(description = "收货地址", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "address不能为空")
    private String address;

    /** 备注 */
    @Schema(description = "备注", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "remark不能为空")
    private String remark;

}
