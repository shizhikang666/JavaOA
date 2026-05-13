package vip.xiaonuo.biz.core.handler.imp;


import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.core.handler.BizDataEventHandler;
import vip.xiaonuo.biz.modular.returnorder.entity.ReturnOrder;
import vip.xiaonuo.biz.modular.saleproject.service.BizSaleProjectService;

import java.util.List;

@Component("BIZ_RETURN_ORDER")
public class BizReturnOrderEventHandler implements BizDataEventHandler {
    @Resource
    private BizSaleProjectService bizSaleProjectService;

    @Override
    public void addHandle(JSONArray jsonArray) {
        JSONUtil.toList(jsonArray, ReturnOrder.class).forEach(v -> {
            bizSaleProjectService.projectTotalPriceCollectedCorrector(v.getProjectId());
        });
    }



    @Override
    public void removeHandle(List<String> ids) {

    }

    @Override
    public void editHandle(JSONArray jsonArray) {

    }
}
