package vip.xiaonuo.biz.modular.settlementaccount.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.Date;

@Getter
@Setter
@Accessors(chain = true)
public class SettlementAccountStatementEditParam {
    private String id;

    /** 支付转账日期 */
    @Schema(description = "支付转账日期")
    private Date payerTime;

    private  String accountId;

    private String settlementCategory;
}
