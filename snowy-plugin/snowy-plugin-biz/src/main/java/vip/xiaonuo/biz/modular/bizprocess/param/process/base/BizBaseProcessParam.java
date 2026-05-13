package vip.xiaonuo.biz.modular.bizprocess.param.process.base;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BizBaseProcessParam {

    private List<String> approveUserIdList;

    @NotNull
    private  List<String> copyUserIdList;

    private  List<String> fileIdList;

    private  String remark;
}
