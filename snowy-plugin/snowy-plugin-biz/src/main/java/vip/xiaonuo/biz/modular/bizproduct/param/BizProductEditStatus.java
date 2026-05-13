package vip.xiaonuo.biz.modular.bizproduct.param;


import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BizProductEditStatus {
    @NotBlank
    private  String id;

    @NotBlank
    private  String status;
}
