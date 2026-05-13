package vip.xiaonuo.biz.modular.bizprocess.param.task.base;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BizTaskRejectParam {
    @Schema(description = "任务id")
    @NotBlank(message = "任务不能为空")
    private  String id;

    @Schema(description = "审批意见")
    private  String comment;
}
