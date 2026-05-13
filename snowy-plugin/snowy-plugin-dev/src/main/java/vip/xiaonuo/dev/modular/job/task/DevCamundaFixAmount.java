package vip.xiaonuo.dev.modular.job.task;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.plugins.IgnoreStrategy;
import com.baomidou.mybatisplus.core.plugins.InterceptorIgnoreHelper;
import jakarta.annotation.Resource;
import org.camunda.bpm.engine.HistoryService;
import org.camunda.bpm.engine.RuntimeService;
import org.camunda.bpm.engine.variable.value.TypedValue;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.timer.CommonTimerTaskRunner;
import vip.xiaonuo.dev.modular.hivarinst.entity.ActHiVarinst;
import vip.xiaonuo.dev.modular.hivarinst.service.ActHiVarinstService;

import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicInteger;

import static cn.dev33.satoken.SaManager.log;

@Component
public class DevCamundaFixAmount implements CommonTimerTaskRunner {
    @Resource
    RuntimeService runtimeService;


    @Resource
    HistoryService historyService;

    @Resource
    ActHiVarinstService hiVarinstService;







//    HistoricVariableInstanceQuery historicVariableInstanceQuery;
//    HistoricVariableUpdate HistoricVariableUpdate;

    @Override
    @Transactional
    public void action() {


        try {
            //忽略多租户
            InterceptorIgnoreHelper.handle(IgnoreStrategy.builder().tenantLine(true).build());
            AtomicInteger count = new AtomicInteger();
            historyService.createHistoricVariableInstanceQuery().variableName("amount").list().forEach(variable -> {
                TypedValue typedValue = variable.getTypedValue();
                String name = typedValue.getType().getName();

                if (variable.getValue() instanceof  BigDecimal) {
                    BigDecimal decimal = (BigDecimal) variable.getValue();
                    QueryWrapper<ActHiVarinst> queryWrapper = new QueryWrapper<>();
                    hiVarinstService.getOne(queryWrapper.lambda().eq(ActHiVarinst::getId, variable.getId()));
                    ActHiVarinst varinst = hiVarinstService.queryEntity(variable.getId());
                    varinst.setVarType("string");
                    varinst.setText(decimal.toString());
                    varinst.setText2(null);
                    count.getAndIncrement();
                     hiVarinstService.updateById(varinst);


                } else {

                    String amount = (String) variable.getValue();

                    if (new BigDecimal(amount).compareTo(new BigDecimal("312")) == 0) {

                        variable.getId();
                    }

                }



            });

            log.info("修复count"+count);
        }
    finally {
            // 关闭忽略策略
            InterceptorIgnoreHelper.clearIgnoreStrategy();


        }









     //    runtimeService.setVariables(variable.getProcessInstanceId() );





    }
}
