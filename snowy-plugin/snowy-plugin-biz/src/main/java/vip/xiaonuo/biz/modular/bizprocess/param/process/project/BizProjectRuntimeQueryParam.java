package vip.xiaonuo.biz.modular.bizprocess.param.process.project;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BizProjectRuntimeQueryParam {

    @NotBlank(message = "项目编号不能为空！")
    private String projectId;


}
