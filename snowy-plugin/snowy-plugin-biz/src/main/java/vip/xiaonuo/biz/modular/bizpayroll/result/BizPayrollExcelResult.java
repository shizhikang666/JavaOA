package vip.xiaonuo.biz.modular.bizpayroll.result;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.HeadStyle;
import com.alibaba.excel.enums.poi.FillPatternTypeEnum;
import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.camunda.feel.syntaxtree.In;
import vip.xiaonuo.common.excel.CustomBigDecimalConverter;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@Accessors(chain = true)
public class BizPayrollExcelResult {
    /** 机构分组 */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表", "机构分组"})
    private String groupName;

//    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
//    @ExcelProperty({"工资表", "员工信息", "组织名称"})
    @ExcelIgnore
    private String orgName;
    /** 账号 */
//    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
//    @ExcelProperty({"工资表", "员工信息", "账号"})
//    private String account;

    /** 姓名 */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表", "姓名"})
    private String headName;




    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表", "工资成本", "底薪工资"})
    private BigDecimal basicSalary;



    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表", "工资成本", "岗位工资"})
    private BigDecimal postWage;

    @Schema(description = "加班工资")
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表", "工资成本", "加班工资"})
    private BigDecimal workSalary;


    /** 工龄工资 */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表", "工资成本", "工龄工资"})
    private BigDecimal senioritySalary;

    /** 绩效工资 */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表", "工资成本", "绩效工资"})
    private BigDecimal performanceSalary;




    

    /** 房租补贴 */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表", "工资成本", "房租补贴"})
    @Schema(description = "房租补贴")
    private BigDecimal rentSubsidies;

    /** 餐补补贴 */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表", "工资成本", "餐补补贴"})
    @Schema(description = "餐补补贴")
    private BigDecimal mealAllowance;

    /** 宿舍租金 */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表", "工资成本", "宿舍租金"})
    @Schema(description = "宿舍租金")
    private BigDecimal dormitoryRent;


    @Schema(description = "基本工资合计")
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表", "工资成本", "基本工资(合计)"})
    private String  baseAmount;



    /** 当月成交额 */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表", "提成成本", "当月成交额"})
    @Schema(description = "当月成交额")
    private BigDecimal transactionVolume;

    /** 当月到账额 */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表", "提成成本", "当月到账额"})
    @Schema(description = "当月到账额")
    private BigDecimal receivedAmount;

    /** 税运费 */
    @Schema(description = "税运费")
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表", "提成成本", "税运费"})
    private BigDecimal taxFreight;

    /** 当月提成 */
    @Schema(description = "当月提成")
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表", "提成成本", "当月提成"})
    private BigDecimal monthlyCommission;

    /** 以往到账额 */
    @Schema(description = "以往到账额")
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表", "提成成本", "以往到账额"})
    private BigDecimal beforeReceivedAmount;

    /** 以往提成 */
    @Schema(description = "以往提成")
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表", "提成成本", "以往提成"})
    private BigDecimal beforeCommission;

    /** 提成总计 */
    @Schema(description = "提成总计")
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表", "提成成本", "提成总计"})
    private BigDecimal totalCommission;


//    @Schema(description = "提成率")
//    private BigDecimal rateCommission;


    /** 业绩奖金 */
    @Schema(description = "业绩奖金")
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表", "提成成本", "业绩奖金"})
    private BigDecimal meritBonuses;

    /** 事假 */
//    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
//    @ExcelProperty({"工资表","事病假", "天数"})
//    private BigDecimal vacation;

    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表","事病假", "事假扣款"})
    private  BigDecimal vacationSubAmount;


    @Schema(description = "年终奖")
    @ExcelProperty({"工资表","事病假", "年终奖"})
    private  BigDecimal yearEndBonus;

    /** 应发金额 */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表","应发金额"})
    @Schema(description = "应发金额")
    private BigDecimal payableAmount;

    /** 个税 */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表","代扣款项","个税"})
    @Schema(description = "个税")
    private BigDecimal personalIncomeTax;

    /** 社保 */
    @Schema(description = "社保")
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表","代扣款项","社保"})
    private BigDecimal socialSecurity;

    /** 实发金额 */
    @Schema(description = "实发金额")
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表","实发金额"})
    private BigDecimal actualAmount;


    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表","公账打款"})
    @Schema(description = "公账打款")
    private  BigDecimal publicAccount;


    /** 实发金额 */
    @Schema(description = "现金/私账")
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表","现金/私账"})
    private BigDecimal privateAccount;



    @Schema(description = "备注")
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND)
    @ExcelProperty({"工资表","备注"})
    private String remark;


//    /** 工资条所属时间 */
//    @Schema(description = "工资条所属时间")
//    private Date salaryTime;


}
