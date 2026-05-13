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
package vip.xiaonuo.biz.modular.bizdebitnote.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.entity.BizExpenditureRecord;
import vip.xiaonuo.biz.modular.settlementaccount.entity.SettlementAccount;
import vip.xiaonuo.common.pojo.CommonTenantEntity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 借款/代付单实体
 *
 * @author 李治磊
 * @date  2024/10/29 16:29
 **/
@Getter
@Setter
@TableName("biz_debit_note")
public class BizDebitNote extends CommonTenantEntity {

    /** ID */
    @TableId
    @Schema(description = "ID")
    private String id;

    /** 支出单编号 */
    @Schema(description = "支出单编号")
    @Trans(target = BizExpenditureRecord.class,type = TransType.SIMPLE,
            fields = {"payerTime","targetId"}
            ,alias = "payerTime",
            refs = {"payerTime","accountId"},sort = 0)
    private String expenditureRecordId;


    @TableField(exist = false)
    private  String orgName;


    @TableField(exist = false)
    @Trans(target = SettlementAccount.class,type = TransType.SIMPLE, fields = {"accountName"}, refs = {"accountName"},sort = 1)
    private  String accountId;

    @TableField(exist = false)
    private  String accountName;



    @TableField(exist = false)
    private   Date payerTime;


    /** 备注 */
    @Schema(description = "备注")
    private String remark;

    /** 结算状态 */
    @Schema(description = "结算状态")
    private String playStatus;

    /** 借款金额金额 */
    @Schema(description = "借款金额")
    private BigDecimal amount;


    /** 已还款金额 */
    @Schema(description = "已还款金额")
    private BigDecimal settlementAmount;

    /** 版本号乐观锁标记 */
    @Version
    @Schema(description = "版本号乐观锁标记")
    private Integer version;

    @Schema(description = "借款所属部门")
    @TableField(fill = FieldFill.INSERT)
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.org.entity.SysOrg", fields = "name", alias = "org", ref = "orgName")
    private  String org;



    @Schema(description = "历史金额")
    private  BigDecimal  historyAmount;

}
