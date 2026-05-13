package vip.xiaonuo.biz.modular.saleprojectreissueorder.result;


import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.saleprojectproductitem.entity.BizSaleProjectProductItem;
import vip.xiaonuo.biz.modular.saleprojectreissueorder.entity.BizSaleProjectReissueOrder;

import java.util.List;

@Getter
@Setter
public class BizSaleProjectReissueOrderDetails {
   private BizSaleProjectReissueOrder order;
    private List<BizSaleProjectProductItem> productItemList;
}
