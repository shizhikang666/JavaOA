package vip.xiaonuo.biz.modular.bizprocess.param.process.base;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BizProcessQueryParam {

    @NotBlank
    private String  variableName;

    @NotEmpty
    private List<String> variable;

    private  String processCategory;


    private  List<String> findValue;
}
