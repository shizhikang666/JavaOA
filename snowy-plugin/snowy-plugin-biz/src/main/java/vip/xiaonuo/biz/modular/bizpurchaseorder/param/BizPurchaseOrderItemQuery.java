package vip.xiaonuo.biz.modular.bizpurchaseorder.param;


import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.List;

@Getter
@Setter
@Accessors(chain = true)
public class BizPurchaseOrderItemQuery {

    List<String> productIds;


}
