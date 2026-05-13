package vip.xiaonuo.biz.modular.returnorder.param;


import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.List;

@Getter
@Setter
@Accessors(chain = true)
public class ReturnOrderQueryParam {


    @NotBlank(message = "项目编号不能为空")
    private  String projectId;



}
