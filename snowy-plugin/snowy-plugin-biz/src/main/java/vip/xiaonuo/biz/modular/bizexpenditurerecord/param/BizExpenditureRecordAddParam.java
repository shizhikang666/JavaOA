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
package vip.xiaonuo.biz.modular.bizexpenditurerecord.param;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 支出记录表添加参数
 *
 * @author 李治磊
 * @date  2024/09/14 09:53
 **/
@Getter
@Setter
public class BizExpenditureRecordAddParam {

    /** 对象编号 */
    @Schema(description = "对象编号")
    private String objectId;


    /** 支出账号编号 */
    @Schema(description = "支出账号编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "targetId不能为空")
    private String targetId;

    /** 流水编号 */
    @Schema(description = "流水编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "serialId不能为空")
    private String serialId;

    /** 流程实例编号 */
    @Schema(description = "流程实例编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "processId不能为空")
    private String processId;

    /** 结算分类 */
    @Schema(description = "结算分类", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "settlementCategory不能为空")
    private String settlementCategory;

    /** 收款人 */
    @Schema(description = "收款人", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "payer不能为空")
    private String payer;

    /** 开户行 */
    @Schema(description = "开户行", requiredMode = Schema.RequiredMode.REQUIRED)
    private String bankName;

    /** 银行账户 */
    @Schema(description = "银行账户", requiredMode = Schema.RequiredMode.REQUIRED)
    private String bankAccount;

    /** 备注 */
    @Schema(description = "备注", requiredMode = Schema.RequiredMode.REQUIRED)
    private String remark;

    /** 付款时间 */
    @Schema(description = "付款时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private Date payerTime;

    /** 支出金额 */
    @Schema(description = "支出金额", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "amount不能为空")
    @DecimalMin(value = "0",message = "金额不能小于等于0")
    private BigDecimal amount;


    @Schema(description = "流程发起人")
    @NotBlank(message = "流程发起人不能为空！")
    private  String user;


    @Schema(description = "流程发起人")
    @NotBlank(message = "部门不能为空！")
    private  String org;



}
