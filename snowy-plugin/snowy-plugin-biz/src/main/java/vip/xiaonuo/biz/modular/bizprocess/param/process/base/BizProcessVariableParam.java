package vip.xiaonuo.biz.modular.bizprocess.param.process.base;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BizProcessVariableParam {
@NotBlank(message = "流程实例编号不能为空！")
    private  String id;

    private List<String> fields;


}
