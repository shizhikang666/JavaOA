package vip.xiaonuo.biz.modular.saleproject.param;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BizSaleProjectEditStateParam {

    @Schema(description = "项目编号")
    private String id;


    @Schema(description =  "项目状态")
    private  String State;

}
