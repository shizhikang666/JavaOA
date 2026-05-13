package vip.xiaonuo.biz.modular.bizdatareport.param;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class BizDataReportQueryParam {

    /** 创建时间开始 */
    @Schema(description = "创建时间开始")
    @NotNull
    private Date startCreateTime;

    /** 创建时间结束 */
    @Schema(description = "创建时间结束")
    @NotNull
    private Date endCreateTime;


    private  String orgId;

    @Schema(description = "负责人")
    private  String headName;




}
