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
package vip.xiaonuo.biz.modular.bizpayroll.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import vip.xiaonuo.biz.modular.org.entity.BizOrg;
import vip.xiaonuo.common.pojo.CommonTenantEntity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 工资单实体
 *
 * @author 李治磊
 * @date  2024/11/01 16:58
 **/
@Getter
@Setter
@Accessors(chain = true)
@TableName("biz_payroll")
public class BizPayroll  extends CommonTenantEntity {

    /** ID */
    @TableId
    @Schema(description = "ID")
    private String id;

    /** 工龄工资 */

    @Schema(description = "工龄工资")
    private BigDecimal senioritySalary;

    /** 绩效工资 */
    @Schema(description = "绩效工资")
    private BigDecimal performanceSalary;


    @Schema(description = "岗位工资")
    private  BigDecimal postWage;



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

    @Schema(description = "基本工资合计")
    private BigDecimal  baseAmount;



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


    @Schema(description = "提成率")
    private BigDecimal rateCommission;


    /** 业绩奖金 */
    @Schema(description = "业绩奖金")
    private BigDecimal meritBonuses;

    /** 事假 */
    @Schema(description = "事假")
    private BigDecimal vacation;
    @Schema(description = "事假扣款")
    private  BigDecimal vacationSubAmount;

    /** 应发金额 */
    @Schema(description = "应发金额")
    private BigDecimal payableAmount;

    /** 个税 */
    @Schema(description = "个税")
    private BigDecimal personalIncomeTax;

    /** 社保 */
    @Schema(description = "社保")
    private BigDecimal socialSecurity;


    @Schema(description = "年终奖")
    private  BigDecimal yearEndBonus;




    @Schema(description = "公账打款")
    private  BigDecimal publicAccount;

    /** 实发金额 */
    @Schema(description = "实发金额")
    private BigDecimal actualAmount;

    /** 工资条所属时间 */
    @Schema(description = "工资条所属时间")
    private Date salaryTime;

    /** 所属用户 */
    @Schema(description = "所属用户")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", fields = "name", alias = "user", ref = "headName")
    private String user;

    @TableField(exist = false)
    private  String headName;



    /** 所属部门 */
    @Schema(description = "所属部门")
    @Trans(type = TransType.SIMPLE, target = BizOrg.class, fields = "name", alias = "org", ref = "orgName")
    private String org;

    @TableField(exist = false)
    private String orgName;

    @Schema(description = "现金/私账")
    private  BigDecimal privateAccount;

    @Schema(description = "备注")
    private  String remark;


}
