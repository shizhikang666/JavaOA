package vip.xiaonuo.biz.modular.bizproduct.result;


import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.bizproduct.entity.BizProduct;

import java.util.List;

@Getter
@Setter
public class BizProductDetailsResult {
    BizProduct bizProduct;
    List<KitProduct> productList;

     @Getter
     @Setter
     public static class  KitProduct {
            Integer number;
            BizProduct product;
    }

}
