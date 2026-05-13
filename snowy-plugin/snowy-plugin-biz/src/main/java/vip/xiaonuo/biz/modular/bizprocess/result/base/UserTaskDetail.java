package vip.xiaonuo.biz.modular.bizprocess.result.base;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jdk.jfr.Description;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.user.entity.BizUser;

import java.util.Date;
import java.util.Map;

@Getter
@Setter
public class UserTaskDetail {

    @Schema(description = "任务参与人")
    BizUser bizUser;

    @Schema(description = "流程表单数据")
    Map<String,Object> form;


    @Schema(description = "结束时间")
    Date endTime;


    @Schema(description = "开始时间")
    Date startTime;
}
