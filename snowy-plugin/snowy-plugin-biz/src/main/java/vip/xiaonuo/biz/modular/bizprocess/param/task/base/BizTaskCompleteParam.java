package vip.xiaonuo.biz.modular.bizprocess.param.task.base;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
public class BizTaskCompleteParam {

    @Schema(description = "任务id")
    @NotBlank(message = "任务不能为空")
    private  String id;


    @NotNull(message = "表单内容不能为空")
    @Schema(description = "任务表单")
    private Map<String,Object> form;
}
