package vip.xiaonuo.biz.modular.saleproject.result;


import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import vip.xiaonuo.biz.modular.returnorder.entity.ReturnOrder;
import vip.xiaonuo.biz.modular.saleprojectproductitem.entity.BizSaleProjectProductItem;

import java.util.List;

@Getter
@Setter
@Accessors(chain = true)
public class BizSaleProjectCostResult {

    List<BizSaleProjectCostItem> items;
    private  List<BizSaleProjectProductItem> productItems;
    private  List<ReturnOrder> returnOrders;

}
