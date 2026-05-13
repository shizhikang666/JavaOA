package vip.xiaonuo.biz.modular.bizprocess.param.process.personnel;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.bizprocess.param.process.base.BizBaseProcessParam;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
public class BizLeaveApplicationParam extends BizBaseProcessParam {


    @NotBlank
    private  String category;
    private String amount;
    private  Date  startTime;
    private  Date  endTime;
    private  String objectId;
    private  Boolean isEdit;





}
