package vip.xiaonuo.biz.modular.bizuservacation.param;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BizUserVacationQueryParam {
    private  String userId;

    private  String category;
}
