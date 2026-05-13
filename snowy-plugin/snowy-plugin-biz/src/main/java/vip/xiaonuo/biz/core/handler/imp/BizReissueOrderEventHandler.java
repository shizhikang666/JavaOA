package vip.xiaonuo.biz.core.handler.imp;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.core.handler.BizDataEventHandler;
import vip.xiaonuo.biz.modular.saleproject.service.BizSaleProjectService;
import vip.xiaonuo.biz.modular.saleprojectreissueorder.entity.BizSaleProjectReissueOrder;

import java.util.List;
import java.util.stream.Collectors;

@Component("BIZ_SALE_PROJECT_REISSUE_ORDER")
public class BizReissueOrderEventHandler implements BizDataEventHandler {

    @Resource
    BizSaleProjectService bizSaleProjectService;


    @Override
    public void addHandle(JSONArray jsonArray) {
        List<BizSaleProjectReissueOrder> list =   JSONUtil.toList(jsonArray, BizSaleProjectReissueOrder.class);
        list.stream().map(BizSaleProjectReissueOrder::getProjectId).collect(Collectors.toSet()).forEach(v->{
            //更新订单累积应收款金额
            bizSaleProjectService.projectTotalPriceCollectedCorrector(v);
            //更新订单状态
            bizSaleProjectService.projectStatusCorrector(v);
            //更新订单支付状态
            bizSaleProjectService.projectPaymentStatusCorrector(v);

        });
    }

    @Override
    public void removeHandle(List<String> ids) {

    }

    @Override
    public void editHandle(JSONArray jsonArray) {

    }
}
