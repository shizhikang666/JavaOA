package vip.xiaonuo.biz.modular.bizdatareport.result;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
public class BizSaleProjectResult {

    private Date createTime;
    /** 累计金额 */
    @Schema(description = "累计金额")
    private BigDecimal totalPrice;

    /** 累计收款金额 */
    @Schema(description = "累计收款金额")
    private BigDecimal amountCollected;

    //累计退款金额
    @Schema(description = "累计退款金额")
    private BigDecimal totalReturnAmount;

    //累计退货金额
    @Schema(description = "退货累计变更金额")
    private BigDecimal   totalRefundAmount;


    @Schema(description = "累积回扣")
    private  BigDecimal rebateAmount;

    private  Date completionDate;




}
