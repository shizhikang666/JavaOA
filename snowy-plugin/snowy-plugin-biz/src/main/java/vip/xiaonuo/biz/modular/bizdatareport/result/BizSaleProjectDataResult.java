package vip.xiaonuo.biz.modular.bizdatareport.result;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.saleproject.entity.BizSaleProject;

import java.util.Date;
import java.util.List;

@Setter
@Getter
public class BizSaleProjectDataResult {

    List<BizDataReportSaleProjectItem> list;


    @Getter
    @Setter
    public static class BizDataReportSaleProjectItem{
        /** 付款状态 */
        @Schema(description = "付款状态")
        private String playState;
        @Schema(description = "项目状态")
        private String projectState;

        private Date createTime;


        private  Date completionDate;

    }

}
