package vip.xiaonuo.biz.modular.saleprojectinvoice.result;

import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.saleprojectinvoice.entity.BizSaleProjectInvoice;
import vip.xiaonuo.biz.modular.saleprojectinvoice.entity.BizSaleProjectInvoiceItem;

import java.util.List;


@Getter
@Setter
public class BizSaleProjectInvoiceResult {


    BizSaleProjectInvoice bizSaleProjectInvoice;


    List<BizSaleProjectInvoiceItem> invoiceItems;

}
