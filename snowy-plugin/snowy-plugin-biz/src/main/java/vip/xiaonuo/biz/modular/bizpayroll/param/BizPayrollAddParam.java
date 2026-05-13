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
package vip.xiaonuo.biz.modular.bizpayroll.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 工资单添加参数
 *
 * @author 李治磊
 * @date  2024/11/01 16:58
 **/
@Getter
@Setter
public class BizPayrollAddParam {

    /** 工龄工资 */
    @Schema(description = "工龄工资")
    private BigDecimal senioritySalary;

    /** 绩效工资 */
    @Schema(description = "绩效工资")
    private BigDecimal performanceSalary;

    /** 加班工资 */
    @Schema(description = "加班工资")
    private BigDecimal workSalary;

    /** 底薪工资 */
    @Schema(description = "底薪工资")
    private BigDecimal basicSalary;

    /** 房租补贴 */
    @Schema(description = "房租补贴")
    private BigDecimal rentSubsidies;

    /** 餐补补贴 */
    @Schema(description = "餐补补贴")
    private BigDecimal mealAllowance;

    /** 宿舍租金 */
    @Schema(description = "宿舍租金")
    private BigDecimal dormitoryRent;

    /** 当月成交额 */
    @Schema(description = "当月成交额")
    private BigDecimal transactionVolume;

    /** 当月到账额 */
    @Schema(description = "当月到账额")
    private BigDecimal receivedAmount;

    /** 税运费 */
    @Schema(description = "税运费")
    private BigDecimal taxFreight;

    /** 当月提成 */
    @Schema(description = "当月提成")
    private BigDecimal monthlyCommission;

    /** 以往到账额 */
    @Schema(description = "以往到账额")
    private BigDecimal beforeReceivedAmount;

    /** 以往提成 */
    @Schema(description = "以往提成")
    private BigDecimal beforeCommission;

    /** 提成总计 */
    @Schema(description = "提成总计")
    private BigDecimal totalCommission;

    /** 业绩奖金 */
    @Schema(description = "业绩奖金")
    private BigDecimal meritBonuses;

    /** 事假 */
    @Schema(description = "事假")
    private BigDecimal vacation;

    /** 应发金额 */
    @Schema(description = "应发金额")
    private BigDecimal payableAmount;

    /** 个税 */
    @Schema(description = "个税")
    private BigDecimal personalIncomeTax;

    /** 社保 */
    @Schema(description = "社保")
    private BigDecimal socialSecurity;

    /** 实发金额 */
    @Schema(description = "实发金额")
    private BigDecimal actualAmount;

    /** 工资条所属时间 */
    @Schema(description = "工资条所属时间")
    private Date salaryTime;

    /** 所属用户 */
    @Schema(description = "所属用户", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "user不能为空")
    private String user;

    /** 所属部门 */
    @Schema(description = "所属部门", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "org不能为空")
    private String org;

}
