package vip.xiaonuo.biz.core.handler.imp;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.core.handler.BizDataEventHandler;
import vip.xiaonuo.biz.modular.bizleaveapplication.entity.BizLeaveApplication;
import vip.xiaonuo.biz.modular.bizuservacation.enums.BizUserVacationEnum;
import vip.xiaonuo.biz.modular.bizuservacation.param.BizUserVacationReduceParam;
import vip.xiaonuo.biz.modular.bizuservacation.service.BizUserVacationService;

import java.util.List;

//新增请假单
@Component("BizLeaveApplication")
public class BizLeaveApplicationEventHandler implements BizDataEventHandler {
    @Resource
    BizUserVacationService bizUserVacationService;


    @Override
    public void addHandle(JSONArray jsonArray) {
        List<BizLeaveApplication> list =   JSONUtil.toList(jsonArray, BizLeaveApplication.class);
        list.forEach(v->{
            //如果是年假
            if(v.getCategory().equals(BizUserVacationEnum.annualLeave.getValue())){
                bizUserVacationService.reduce(BeanUtil.copyProperties(v, BizUserVacationReduceParam.class));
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
