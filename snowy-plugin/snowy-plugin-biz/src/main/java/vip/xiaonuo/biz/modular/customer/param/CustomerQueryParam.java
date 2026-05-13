package vip.xiaonuo.biz.modular.customer.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.List;

@Getter
@Setter
@Accessors(chain = true)
public class CustomerQueryParam {
        private  String name;
    @Schema(description = "客户来源")
    private List<String>  customerSourceType;

}
