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
package vip.xiaonuo.biz.modular.warehouses.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 仓库出入库记录编辑参数
 *
 * @author 李治磊
 * @date  2024/08/30 15:38
 **/
@Getter
@Setter
public class DeliveryRecordEditParam {

    /** ID */
    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;

    /** 仓库编号 */
    @Schema(description = "仓库编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "仓库编号不能为空")
    private String warehousesId;

    /** 流程编号 */
    @Schema(description = "流程编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "processId不能为空")
    private String processId;

    /** 产品编号 */
    @Schema(description = "产品编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "productId不能为空")
    private String productId;

    /** 出库数量 */
    @Schema(description = "出库数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "amount不能为空")
    private BigDecimal amount;

    /** 出库类型 */
    @Schema(description = "出库类型", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "category不能为空")
    private BigDecimal category;

    /** 流程分类 */
    @Schema(description = "流程分类", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "processCategory不能为空")
    private BigDecimal processCategory;

    /** 经办人 */
    @Schema(description = "经办人", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "operator不能为空")
    private String operator;

    /** 备注 */
    @Schema(description = "备注", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "remark不能为空")
    private String remark;

    /** 出库时间 */
    @Schema(description = "出库时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "deliveryTime不能为空")
    private Date deliveryTime;

}
