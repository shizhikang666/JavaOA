package vip.xiaonuo.biz.modular.saleprojectproductitemrelation.param;


import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.List;

@Accessors(chain = true)
@Getter
@Setter
public class SaleProjectProductItemRelationQueryParam {
    private List<String> targetIds;
}
