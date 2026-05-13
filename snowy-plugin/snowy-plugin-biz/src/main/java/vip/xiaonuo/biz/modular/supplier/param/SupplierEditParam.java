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
package vip.xiaonuo.biz.modular.supplier.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 供应商编辑参数
 *
 * @author 李治磊
 * @date  2024/07/15 17:50
 **/
@Getter
@Setter
public class SupplierEditParam {

    /** ID */
    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;

    /** 供应商名称 */
    @Schema(description = "供应商名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "name不能为空")
    private String name;

    /** 联系人 */
    @Schema(description = "联系人", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "contacts不能为空")
    private String contacts;

    /** 联系电话 */
    @Schema(description = "联系电话", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "phone不能为空")
    private String phone;

    /** 开户行 */
    @Schema(description = "开户行")
    private String bankName;

    /** 银行账户 */
    @Schema(description = "银行账户")
    private String bankAccount;

    /** 供应商状态 */
    @Schema(description = "供应商状态", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "status不能为空")
    private String status;

    /** 企业性质 */
    @Schema(description = "企业性质")
    private String enterpriseNature;

    /** 税务登记号 */
    @Schema(description = "税务登记号")
    private String taxRegistrationNumber;

    /** 结算方式 */
    @Schema(description = "结算方式")
    private String paymentMethod;

    /** 排序编码 */
    @Schema(description = "排序编码")
    private Integer sortCode;


    private  String aliasName;


}
