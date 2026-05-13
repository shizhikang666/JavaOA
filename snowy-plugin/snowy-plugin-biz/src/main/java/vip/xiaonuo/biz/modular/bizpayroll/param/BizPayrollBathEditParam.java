package vip.xiaonuo.biz.modular.bizpayroll.param;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BizPayrollBathEditParam {
    @NotEmpty(message = "无保存项")
    List<BizPayrollEditParam> list;
}
