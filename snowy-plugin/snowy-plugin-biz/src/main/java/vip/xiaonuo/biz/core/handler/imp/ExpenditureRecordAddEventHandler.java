package vip.xiaonuo.biz.core.handler.imp;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.core.handler.BizDataEventHandler;
import vip.xiaonuo.biz.modular.bizcollectionreceipt.service.BizCollectionReceiptService;
import vip.xiaonuo.biz.modular.bizdebitnote.param.BizDebitNoteAddParam;
import vip.xiaonuo.biz.modular.bizdebitnote.service.BizDebitNoteService;
import vip.xiaonuo.biz.modular.bizpurchaseorder.service.BizPurchaseOrderService;
import vip.xiaonuo.biz.modular.returnorder.service.ReturnOrderService;
import vip.xiaonuo.biz.modular.saleproject.service.BizSaleProjectService;
import vip.xiaonuo.biz.modular.settlementaccount.enums.SettlementCategoryEnum;

import java.util.List;

@Component("BIZ_EXPENDITURE_RECORD")
public class ExpenditureRecordAddEventHandler implements BizDataEventHandler {

    @Resource
    private BizPurchaseOrderService bizPurchaseOrderService;

    @Resource
    private BizCollectionReceiptService bizCollectionReceiptService;

    @Resource
    private BizDebitNoteService bizDebitNoteService;

    @Resource
    private ReturnOrderService returnOrderService;

    @Resource
    BizSaleProjectService bizSaleProjectService;

    @Override
    public void addHandle(JSONArray jsonArray) {

        jsonArray.forEach(v->{
            JSONObject object = JSONUtil.parseObj(v);
            if(SettlementCategoryEnum.GOODS_EXPENDITURE.getValue().equals(object.get("settlementCategory"))){
                if(ObjectUtil.isNotEmpty(object.get("objectId"))){
                    bizPurchaseOrderService.BizPurchaseOrderSettlementStatusCorrector((String)object.get("objectId"));
                }

            }
            //如果是代收款还款
            if(SettlementCategoryEnum.repayment.getValue().equals(object.get("settlementCategory"))){
                bizCollectionReceiptService.correctAmount((String)object.get("objectId"));
            }
            //如果是借款或者代付款
            if(SettlementCategoryEnum.loan.getValue().equals(object.get("settlementCategory"))
                    ||
                    SettlementCategoryEnum.proxyPayment.getValue().equals(object.get("settlementCategory")) ){
                BizDebitNoteAddParam addParam =  BeanUtil.copyProperties( object, BizDebitNoteAddParam.class);
                addParam.setExpenditureRecordId((String) object.get("id"));
                bizDebitNoteService.add(addParam);
            }
            //如果是项目保证金
            if(SettlementCategoryEnum.ProjectSecurityDeposit.getValue().equals(object.get("settlementCategory"))){
                BizDebitNoteAddParam addParam =  BeanUtil.copyProperties( object, BizDebitNoteAddParam.class);
                addParam.setExpenditureRecordId((String) object.get("id"));
                bizDebitNoteService.add(addParam);
            }
            //退货款单
            if(SettlementCategoryEnum.ReturnAndRefund.getValue().equals(object.get("settlementCategory"))){
                if(ObjectUtil.isNotEmpty(object.get("objectId"))){
                    returnOrderService.updateStatus((String)object.get("objectId"));
                    bizSaleProjectService.projectTotalPriceCollectedCorrector(returnOrderService.queryEntity((String)object.get("objectId")).getProjectId());
                }
            }

            //修正客户回扣
            if(SettlementCategoryEnum.CUSTOMER_REBATE.getValue().equals(object.get("settlementCategory"))){
                if(ObjectUtil.isNotEmpty(object.get("objectId"))){
                    bizSaleProjectService.projectTotalRebateAmount((String) object.get("objectId"));
                }
            }

            if(SettlementCategoryEnum.ProcurementFreight.getValue().equals(object.get("settlementCategory"))){
                if(ObjectUtil.isNotEmpty(object.get("objectId"))){
                    bizPurchaseOrderService.allocateFreightAndUpdateCost((String) object.get("objectId"));
                }
            }





        });


    }



    @Override
    public void removeHandle(List<String> ids) {

    }

    @Override
    public void editHandle(JSONArray jsonArray) {

    }
}
