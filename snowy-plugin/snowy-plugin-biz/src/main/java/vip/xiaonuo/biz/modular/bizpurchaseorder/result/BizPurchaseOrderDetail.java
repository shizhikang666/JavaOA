package vip.xiaonuo.biz.modular.bizpurchaseorder.result;


import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.bizexpenditurerecord.entity.BizExpenditureRecord;
import vip.xiaonuo.biz.modular.bizpurchaseorder.entity.BizPurchaseOrder;
import vip.xiaonuo.biz.modular.bizpurchaseorder.entity.BizPurchaseOrderItem;

import java.util.List;

@Getter
@Setter
public class BizPurchaseOrderDetail {

        BizPurchaseOrder bizPurchaseOrder;
        List<BizPurchaseOrderItem> bizPurchaseOrderItemList;
        List<BizExpenditureRecord> bizExpenditureRecordList;

}
