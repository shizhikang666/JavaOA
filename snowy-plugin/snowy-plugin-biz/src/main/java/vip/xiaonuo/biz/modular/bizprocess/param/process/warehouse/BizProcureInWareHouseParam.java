package vip.xiaonuo.biz.modular.bizprocess.param.process.warehouse;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.bizprocess.param.process.base.BizBaseProcessParam;

@Getter
@Setter
public class BizProcureInWareHouseParam  extends BizBaseProcessParam {

    @NotBlank
    private  String orderId;

    @NotBlank
    private  String warehousesId;

    private  String logisticsId;

}
