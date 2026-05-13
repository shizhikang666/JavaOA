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
package vip.xiaonuo.biz.modular.bizpaymentrecord.param;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 收入记录表添加参数
 *
 * @author 李治磊
 * @date  2024/09/12 13:41
 **/
@Getter
@Setter
public class BizPaymentRecordAddParam {

    /** 对象编号 */
    @Schema(description = "对象编号", requiredMode = Schema.RequiredMode.REQUIRED)
    private String objectId;

    /** 收款账号编号 */
    @Schema(description = "收款账号编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "targetId不能为空")
    private String targetId;

    /** 流水编号 */
    @Schema(description = "流水编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "serialId不能为空")
    private String serialId;

    /** 流程实例编号 */
    @Schema(description = "流程实例编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "processId不能为空")
    private String processId;

    /** 结算分类 */
    @Schema(description = "结算分类", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "settlementCategory不能为空")
    private String settlementCategory;

    /** 打款款人 */
    private String payer;

    /** 打款银行行 */
    @Schema(description = "打款银行行")
    private String bankName;

    /** 银行账户 */
    @Schema(description = "银行账户")
    private String bankAccount;

    /** 备注 */
    @Schema(description = "备注")
    private String remark;

    /** 打款时间 */
    @Schema(description = "打款时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "payerTime不能为空")
    private Date payerTime;

    /** 打款金额 */
    @Schema(description = "打款金额", requiredMode = Schema.RequiredMode.REQUIRED)
    @DecimalMin(value = "0",message = "amount不能为0")
    @NotNull
    private BigDecimal amount;

    @Schema(description = "所属用户", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "所属用户不能为空")
    private  String user;



    @Schema(description = "所属部门", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "所属部门不能为空")
    private  String org;


}
