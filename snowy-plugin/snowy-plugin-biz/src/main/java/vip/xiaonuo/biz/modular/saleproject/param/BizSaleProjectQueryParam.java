package vip.xiaonuo.biz.modular.saleproject.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.List;

@Getter
@Setter
@Accessors(chain = true)
public class BizSaleProjectQueryParam {

    @Schema(description = "客户id")
    private  String customerId;

    @Schema(description = "客户id列表")
    private List<String> customerList;
}
