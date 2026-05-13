package vip.xiaonuo.biz.modular.bizpurchaseorder.param;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
public class BizProductQueryParam {
    private  String productName;
    @Schema(description = "类别 单品 套件")
    private String category;
}
