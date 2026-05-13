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
package vip.xiaonuo.biz.modular.saleprojectinvoicing.param;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 开票信息表添加参数
 *
 * @author 李治磊
 * @date  2024/09/25 09:55
 **/
@Getter
@Setter
public class BizSaleProjectInvoicingAddParam implements Serializable {


    @Serial
    private static final long serialVersionUID = -2125364158757246874L;
    /** 项目编号 */
    @Schema(description = "项目编号", requiredMode = Schema.RequiredMode.REQUIRED)
    private String projectId;

    /** 开票类型 */
    @Schema(description = "开票类型", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "invoicingCategory不能为空")
    private String invoicingCategory;

    /** 流程编号 */
    @Schema(description = "流程编号", requiredMode = Schema.RequiredMode.REQUIRED)
    private String processId;

    /** 备注 */
    @Schema(description = "备注")
    private String remark;

    /** 开票公司 */
    @Schema(description = "开票公司", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "companyName不能为空")
    private String companyName;

    /** 客户公司 */
    @Schema(description = "客户公司", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "customerCompany不能为空")
    private String customerCompany;

    /** 单位全称 */
    @Schema(description = "单位全称", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "unit不能为空")
    private String unit;

    /** 联系电话 */

    private String phone;

    /** 纳税人号 */
    @Schema(description = "纳税人号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "taxpayer不能为空")
    private String taxpayer;

    /** 对公账户 */
    @Schema(description = "对公账户", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "corporateAccount不能为空")
    private String corporateAccount;

    /** 开户银行 */
    @Schema(description = "开户银行", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "bankName不能为空")
    private String bankName;

    /** 单位地址 */
    @Schema(description = "单位地址", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "unitAddress不能为空")
    private String unitAddress;



    private  String unitPhone;

    /** 发票地址 */

    private String harvestAddress;


    @NotNull(message = "开票金额不能为空")
    @DecimalMin(value = "0",inclusive = false,message = "开票金额不能小于等于0")
    @Schema(description = "开票金额")
    private  BigDecimal amount;

}
