package vip.xiaonuo.biz.modular.bizprocess.param.task.base;


import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BizTaskIdParam {

    @NotBlank(message = "任务编号不能为空")
    String id;

}
