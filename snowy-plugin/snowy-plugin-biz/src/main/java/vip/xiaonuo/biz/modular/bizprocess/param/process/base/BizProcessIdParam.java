package vip.xiaonuo.biz.modular.bizprocess.param.process.base;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BizProcessIdParam {

    @NotBlank(message = "流程id不能为空")
    private  String id;
}
