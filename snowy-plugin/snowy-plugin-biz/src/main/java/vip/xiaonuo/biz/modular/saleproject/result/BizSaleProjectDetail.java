package vip.xiaonuo.biz.modular.saleproject.result;


import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import vip.xiaonuo.biz.modular.bizpaymentrecord.entity.BizPaymentRecord;
import vip.xiaonuo.biz.modular.followup.entity.SaleProjectFollowUp;
import vip.xiaonuo.biz.modular.saleproject.entity.BizSaleProject;
import vip.xiaonuo.biz.modular.saleprojectinvoice.entity.BizSaleProjectInvoice;
import vip.xiaonuo.biz.modular.saleprojectinvoicing.entity.BizSaleProjectInvoicing;
import vip.xiaonuo.biz.modular.saleprojectproductitem.entity.BizSaleProjectProductItem;
import vip.xiaonuo.biz.modular.salesprojectfieldchangelog.entity.SalesProjectFieldChangeLog;

import java.util.List;

@Getter
@Setter
@Accessors(chain = true)
public class BizSaleProjectDetail {
    private BizSaleProject bizSaleProject;
    private List<BizSaleProjectProductItem> productItems;
    private  List<BizSaleProjectInvoicing> invoicingList;
    private  List<BizSaleProjectInvoice> invoiceList;
    private  List<BizPaymentRecord> paymentRecords;
    private  List<SaleProjectFollowUp> saleProjectFollowUps;
    private  List<SalesProjectFieldChangeLog> changeLogs;

}
