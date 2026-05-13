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
package vip.xiaonuo.biz.modular.salesprojectfieldchangelog.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 销售项目字段变更日志表编辑参数
 *
 * @author 李治磊
 * @date  2026/01/26 16:57
 **/
@Getter
@Setter
public class SalesProjectFieldChangeLogEditParam {

    /** 主键ID */
    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;

    /** 销售项目ID */
    @Schema(description = "销售项目ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "objectId不能为空")
    private String objectId;

    /** 字段名称 */
    @Schema(description = "字段名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "fieldName不能为空")
    private String fieldName;

    /** 字段显示名称 */
    @Schema(description = "字段显示名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "fieldLabel不能为空")
    private String fieldLabel;

    /** 修改前值 */
    @Schema(description = "修改前值", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "beforeValue不能为空")
    private String beforeValue;

    /** 修改后值 */
    @Schema(description = "修改后值", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "afterValue不能为空")
    private String afterValue;

    /** 变更原因 */
    @Schema(description = "变更原因", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "changeReason不能为空")
    private String changeReason;

}
