package vip.xiaonuo.biz.modular.bizdatareport.result;


import lombok.Getter;
import lombok.Setter;

import vip.xiaonuo.biz.modular.bizproduct.entity.BizProduct;
import vip.xiaonuo.biz.modular.bizpurchaseorder.entity.BizPurchaseOrder;
import vip.xiaonuo.biz.modular.saleproject.entity.BizSaleProject;

import java.util.List;

@Getter
@Setter
public class SaleProfitResult {
    private List<BizSaleProject> projectlist;

    private List<BizPurchaseOrder>  orderList;

    private List<BizProduct> bizProducts;

}
