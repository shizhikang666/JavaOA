package vip.xiaonuo.biz.modular.bizdatareport.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BizDataReportSettlementAccountIncomeQuery extends BizDataReportQueryParam {



    @Schema(description = "收入分类")
    private  String category;

    @Schema(description = "部门编号")
    private  String orgId;





}
