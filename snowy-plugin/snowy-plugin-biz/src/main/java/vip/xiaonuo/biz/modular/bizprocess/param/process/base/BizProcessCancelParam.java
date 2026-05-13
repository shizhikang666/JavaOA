package vip.xiaonuo.biz.modular.bizprocess.param.process.base;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BizProcessCancelParam {

    @Schema(description = "流程实例编号")
    @NotBlank(message = "流程编号不能为空！")
    private  String id;


}
