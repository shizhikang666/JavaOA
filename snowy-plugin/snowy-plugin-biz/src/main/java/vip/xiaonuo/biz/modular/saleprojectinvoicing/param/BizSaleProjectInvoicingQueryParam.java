package vip.xiaonuo.biz.modular.saleprojectinvoicing.param;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.List;

@Getter
@Setter
@Accessors(chain = true)
public class BizSaleProjectInvoicingQueryParam {

    String projectId;

    List<String> projectIds;


}
