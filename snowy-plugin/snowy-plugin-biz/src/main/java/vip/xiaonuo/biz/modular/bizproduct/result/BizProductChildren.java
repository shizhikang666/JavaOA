package vip.xiaonuo.biz.modular.bizproduct.result;

import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.bizproduct.entity.BizProduct;



@Getter
@Setter
public class BizProductChildren {
    Integer number;
    BizProduct product;
    String objectId;
}
