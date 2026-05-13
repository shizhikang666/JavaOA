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
package vip.xiaonuo.biz.modular.settlementaccount.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonTenantEntity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 账户流水表实体
 *
 * @author 李治磊
 * @date  2024/08/22 16:57
 **/
@Getter
@Setter
@TableName("settlement_account_statement")
public class SettlementAccountStatement extends CommonTenantEntity {

    /** ID */
    @TableId
    @Schema(description = "ID")
    private String id;

    /** 账户编号 */
    @Schema(description = "账户编号")
    private String accountId;

    /** 操作编号，存储关联的流水编号 */
    @Schema(description = "操作编号，存储关联的流水编号")
    private String processId;

    @Schema(description = "流程分类")
    private String processCategory;


    @Schema(description = "收支类型")
    private String    settlementType;

    @Schema(description = "结算分类")
    private String    settlementCategory;


    /** 变更后金额 */
    @Schema(description = "变更后金额")
    private BigDecimal afterAmount;

    /** 当前金额 */
    @Schema(description = "当前金额")
    private BigDecimal beforeAmount;

    /** 变更金额 */
    @Schema(description = "变更金额")
    private BigDecimal amount;

    /** 支付转账日期 */
    @Schema(description = "支付转账日期")
    private Date payerTime;


    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;





}
