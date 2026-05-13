package vip.xiaonuo.biz.modular.settlementaccount.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SettlementAccountStatementQueryParam {

    @Schema(description = "排序字段，字段驼峰名称，如：userName")
    private String sortField;

    /** 排序方式 */
    @Schema(description = "排序方式，升序：ASCEND；降序：DESCEND")
    private String sortOrder;

    @Schema(description = "账户编号")
    private String accountId;

    @Schema(description = "支付转账日期开始")
    private String startPlayTime;

    /** 支付转账日期结束 */
    @Schema(description = "支付转账日期结束")
    private String endPlayTime;

    @Schema(description = "创建时间开始")
    private String startCreateTime;

    /** 创建时间结束 */
    @Schema(description = "创建时间结束")
    private String endCreateTime;
}
