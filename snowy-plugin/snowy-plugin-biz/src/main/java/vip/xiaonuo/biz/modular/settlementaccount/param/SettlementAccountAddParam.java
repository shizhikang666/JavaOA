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
package vip.xiaonuo.biz.modular.settlementaccount.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 结算账户表添加参数
 *
 * @author 系统
 * @date  2024/07/10 09:12
 **/
@Getter
@Setter
public class SettlementAccountAddParam {

    /** 账户名称 */
    @Schema(description = "账户名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "accountName不能为空")
    private String accountName;

    /** 账户编号 */
    @Schema(description = "账户编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "accountNumber不能为空")
    private String accountNumber;

    /** 初始资金 */
    @Schema(description = "初始资金")
    private BigDecimal initialAmount;





    /** 是否启用 */
    @Schema(description = "账户状态")
    private String accountStatus;

    /** 排序码 */
    @Schema(description = "排序码")
    private Integer sortCode;



}
