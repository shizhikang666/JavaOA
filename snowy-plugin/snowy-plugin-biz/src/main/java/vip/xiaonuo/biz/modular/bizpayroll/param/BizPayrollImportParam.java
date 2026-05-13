package vip.xiaonuo.biz.modular.bizpayroll.param;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.org.entity.BizOrg;
import vip.xiaonuo.common.excel.CustomBigDecimalConverter;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
public class BizPayrollImportParam {


    private  String orgName;


    private  String order;

    private  String name;




    /** 底薪工资 */
    @Schema(description = "底薪工资")
   @ExcelProperty(converter = CustomBigDecimalConverter.class)
   private BigDecimal basicSalary;

    @Schema(description = "岗位工资")
    private  BigDecimal postWage;

    /** 加班工资 */
    @Schema(description = "加班工资")
     @ExcelProperty(converter = CustomBigDecimalConverter.class)
   private BigDecimal workSalary;


    /** 工龄工资 */
    @Schema(description = "工龄工资")
     @ExcelProperty(converter = CustomBigDecimalConverter.class)
   private BigDecimal senioritySalary;

    /** 绩效工资 */
    @Schema(description = "绩效工资")
     @ExcelProperty(converter = CustomBigDecimalConverter.class)
   private BigDecimal performanceSalary;




    /** 房租补贴 */
    @Schema(description = "房租补贴")
     @ExcelProperty(converter = CustomBigDecimalConverter.class)
   private BigDecimal rentSubsidies;

    /** 餐补补贴 */
    @Schema(description = "餐补补贴")
     @ExcelProperty(converter = CustomBigDecimalConverter.class)
   private BigDecimal mealAllowance;

    /** 宿舍租金 */
    @Schema(description = "宿舍租金")
     @ExcelProperty(converter = CustomBigDecimalConverter.class)
   private BigDecimal dormitoryRent;

    @Schema(description = "基本工资合计")
     @ExcelProperty(converter = CustomBigDecimalConverter.class)
   private BigDecimal  baseAmount;

    /** 当月成交额 */
    @Schema(description = "当月成交额")
     @ExcelProperty(converter = CustomBigDecimalConverter.class)
   private BigDecimal transactionVolume;

    /** 当月到账额 */
    @Schema(description = "当月到账额")
     @ExcelProperty(converter = CustomBigDecimalConverter.class)
   private BigDecimal receivedAmount;

    /** 税运费 */
    @Schema(description = "税运费")
     @ExcelProperty(converter = CustomBigDecimalConverter.class)
   private BigDecimal taxFreight;

    /** 当月提成 */
    @Schema(description = "当月提成")
     @ExcelProperty(converter = CustomBigDecimalConverter.class)
   private BigDecimal monthlyCommission;

    /** 以往到账额 */
    @Schema(description = "以往到账额")
     @ExcelProperty(converter = CustomBigDecimalConverter.class)
   private BigDecimal beforeReceivedAmount;

    /** 以往提成 */
    @Schema(description = "以往提成")
     @ExcelProperty(converter = CustomBigDecimalConverter.class)
   private BigDecimal beforeCommission;

    /** 提成总计 */
    @Schema(description = "提成总计")
     @ExcelProperty(converter = CustomBigDecimalConverter.class)
   private BigDecimal totalCommission;

    /** 业绩奖金 */
    @Schema(description = "业绩奖金")
     @ExcelProperty(converter = CustomBigDecimalConverter.class)
   private BigDecimal meritBonuses;


    @Schema(description = "事假扣款")
    @ExcelProperty(converter = CustomBigDecimalConverter.class)
    private  BigDecimal vacationSubAmount;


    @Schema(description = "年终奖")
    @ExcelProperty(converter = CustomBigDecimalConverter.class)
    private  BigDecimal yearEndBonus;

    /** 应发金额 */
    @Schema(description = "应发金额")
  @ExcelProperty(converter = CustomBigDecimalConverter.class)
   private BigDecimal payableAmount;

    /** 个税 */
    @Schema(description = "个税")
     @ExcelProperty(converter = CustomBigDecimalConverter.class)
   private BigDecimal personalIncomeTax;

    /** 社保 */
    @Schema(description = "社保")
     @ExcelProperty(converter = CustomBigDecimalConverter.class)
   private BigDecimal socialSecurity;


    /** 实发金额 */
    @Schema(description = "实发金额")
    @ExcelProperty(converter = CustomBigDecimalConverter.class)
     private BigDecimal actualAmount;


    @ExcelProperty(converter = CustomBigDecimalConverter.class)
    @Schema(description = "公账打款")
    private  BigDecimal publicAccount;


    @ExcelProperty(converter = CustomBigDecimalConverter.class)
    @Schema(description = "现金")
    private  BigDecimal privateAccount;

    @Schema(description = "备注")
    private  String remark;


}
