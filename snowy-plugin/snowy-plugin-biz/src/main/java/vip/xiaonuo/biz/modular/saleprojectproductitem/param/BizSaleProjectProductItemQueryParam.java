package vip.xiaonuo.biz.modular.saleprojectproductitem.param;


import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.List;

@Getter
@Setter
@Accessors(chain = true)
public class BizSaleProjectProductItemQueryParam {

        private List<String> productIds;

}
