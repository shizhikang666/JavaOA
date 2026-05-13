package vip.xiaonuo.biz.core.handler.imp;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.core.handler.BizDataEventHandler;
import vip.xiaonuo.biz.modular.bizcollectionreceipt.param.BizCollectionReceiptAddParam;
import vip.xiaonuo.biz.modular.bizcollectionreceipt.service.BizCollectionReceiptService;
import vip.xiaonuo.biz.modular.bizdebitnote.service.BizDebitNoteService;
import vip.xiaonuo.biz.modular.saleproject.service.BizSaleProjectService;
import vip.xiaonuo.biz.modular.settlementaccount.enums.SettlementCategoryEnum;

import java.util.List;

@Component("BIZ_PAYMENT_RECORD")
public class BizPaymentRecordAddEventHandler implements BizDataEventHandler {

    @Resource
    BizSaleProjectService bizSaleProjectService;


    @Resource
    BizCollectionReceiptService bizCollectionReceiptService;
    @Resource
    BizDebitNoteService bizDebitNoteService;


    @Override
    public void addHandle(JSONArray jsonArray) {
        jsonArray.forEach(v->{
            JSONObject object = JSONUtil.parseObj(v);
            //如果是项目收款结算则更新项目收款信息
            if(SettlementCategoryEnum.PROJECT_PLAY.getValue().equals(object.get("settlementCategory"))){
                bizSaleProjectService.projectPaymentStatusCorrector((String)object.get("objectId"));
            }

            //如果是代收款转账
            if(SettlementCategoryEnum.Collection.getValue().equals(object.get("settlementCategory"))){
                BizCollectionReceiptAddParam addParam =  BeanUtil.copyProperties( object,BizCollectionReceiptAddParam.class);
                addParam.setPaymentRecordId((String) object.get("id"));
                bizCollectionReceiptService.add(addParam);
            }

            //如果是借款还款

            if(SettlementCategoryEnum.LoanRepayment.getValue().equals(object.get("settlementCategory"))){
                bizDebitNoteService.correctAmount((String)object.get("objectId"));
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
