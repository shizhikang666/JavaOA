package vip.xiaonuo.biz.modular.bizprocess.param.process.personnel;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.bizprocess.param.process.base.BizBaseProcessParam;

import java.util.Date;

@Getter
@Setter
public class BizLeaveApplicationEditParam {


    @NotBlank
    private  String id;

    @NotNull(message = "结束时间不能为空")
    private  Date endTime;

    @NotBlank(message = "天数不能为空")
    private String amount;

    private  String remark;








}
