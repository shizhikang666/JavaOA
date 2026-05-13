package vip.xiaonuo.biz.modular.bizprocess.param.process.base;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;


@Getter
@Setter
public class BizBaseProcessTreasurerParam extends  BizBaseProcessParam{

    @Schema(description = "财务用户")
    @NotBlank(message =  "财务不能为空")
    private  String  treasurer;

    private  String settlementCategory;

    private  String accountId;

    private Date payerTime;

}
