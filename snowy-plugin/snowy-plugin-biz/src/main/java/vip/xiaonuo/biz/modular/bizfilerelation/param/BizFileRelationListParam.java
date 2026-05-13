package vip.xiaonuo.biz.modular.bizfilerelation.param;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BizFileRelationListParam {
    @NotBlank(message = "对象编号不能为空")
    private  String objectId;

    @NotBlank(message = "分类不能为空")
    private  String category;

}
