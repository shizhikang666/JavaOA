package vip.xiaonuo.biz.modular.bizprocess.param.process.base;

import cn.hutool.core.lang.Dict;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Map;


@Getter
@Setter
public class BizBaseProcessQueryParam {

    @NotEmpty
    List<String> processKeyList;
    @NotEmpty
    Map<String,Object> attribute;

}
