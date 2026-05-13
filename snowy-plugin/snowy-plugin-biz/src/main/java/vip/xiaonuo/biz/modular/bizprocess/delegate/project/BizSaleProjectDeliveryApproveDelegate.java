package vip.xiaonuo.biz.modular.bizprocess.delegate.project;

import cn.hutool.core.bean.BeanUtil;
import jakarta.annotation.Resource;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;
import vip.xiaonuo.biz.modular.bizprocess.enums.BizProcessCategoryEnums;
import vip.xiaonuo.biz.modular.bizprocess.param.process.project.BizProcessProjectDeliveryParam;
import vip.xiaonuo.biz.modular.saleprojectinvoice.param.BizSaleProjectInvoiceAddParam;
import vip.xiaonuo.biz.modular.saleprojectinvoice.service.BizSaleProjectInvoiceService;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.entity.SaleProjectProductItemRelation;
import vip.xiaonuo.biz.modular.saleprojectproductitemrelation.service.SaleProjectProductItemRelationService;
import vip.xiaonuo.biz.modular.warehouses.param.DeliveryOutRecordAddParam;
import vip.xiaonuo.biz.modular.warehouses.service.DeliveryRecordService;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class BizSaleProjectDeliveryApproveDelegate implements JavaDelegate {

    @Resource
    private BizSaleProjectInvoiceService bizSaleProjectInvoiceService;

    @Resource
    private SaleProjectProductItemRelationService saleProjectProductItemRelationService;



    @Resource
    private DeliveryRecordService recordService;

    /**
     *  扣减套装产品库存策略，不扣减套装子产品库存
     * @param Operator 经办人
     * @param processId 流程编号
     * @param time 操作时间
     * @param list 发货产品列表
     * @return
     */

    private  List<DeliveryOutRecordAddParam> createKITDeliveryOutRecordStrategy(String Operator, String processId, Date time , List<BizProcessProjectDeliveryParam.projectProductItemParam>  list,
                                                                                String objectId
    ) {
        List<DeliveryOutRecordAddParam>  bathOutRecordParams  = list.stream().map(v->{
            DeliveryOutRecordAddParam param =     BeanUtil.copyProperties(v,DeliveryOutRecordAddParam.class);
            param.setOperator(Operator);
            param.setProcessCategory(BizProcessCategoryEnums.Process_sale_project_delivery.getValue());
            param.setProcessId( processId);
            param.setDeliveryTime(time);

            param.setObjectId(objectId);
            return  param;
        }).collect(Collectors.toList());

        return bathOutRecordParams;

    }

    /**
     * 扣减套装产品库存策略，扣减子产品库存，不扣套装库存
     * @param Operator
     * @param processId
     * @param time
     * @param list
     * @return
     */
    private  List<DeliveryOutRecordAddParam> createDeliveryOutRecordStrategy(String Operator,
                                                                             String processId, Date time,
                                                                             List<BizProcessProjectDeliveryParam.projectProductItemParam>
                                                                                     list,
                                                                             String objectId
                                                                             ) {
      Map<String, ArrayList<DeliveryOutRecordAddParam>> map =   list.stream().collect(Collectors.toMap(BizProcessProjectDeliveryParam.projectProductItemParam::getProjectProductItemId, v-> new ArrayList<>()));
      saleProjectProductItemRelationService.queryListWhitObjectId(list.stream().map(BizProcessProjectDeliveryParam.projectProductItemParam::getProjectProductItemId).toList()).stream().forEach(v->{
            DeliveryOutRecordAddParam param =   new DeliveryOutRecordAddParam();
            param.setOperator(Operator);
            param.setProcessCategory(BizProcessCategoryEnums.Process_sale_project_delivery.getValue());
            param.setProcessId(processId);
            param.setDeliveryTime(time);
            param.setProductId(v.getTargetId());
            param.setAmount(v.getNumber());
            map.get(v.getObjectId()).add(param);
        });
      List<DeliveryOutRecordAddParam> result  = new ArrayList<>();
      list.forEach(v->{
            //如果这个产品不是套件产品，则加入出库单
            if (map.get(v.getProjectProductItemId()).isEmpty()){
                DeliveryOutRecordAddParam param =     BeanUtil.copyProperties(v,DeliveryOutRecordAddParam.class);
                param.setOperator(Operator);
                param.setProcessCategory(BizProcessCategoryEnums.Process_sale_project_delivery.getValue());
                param.setProcessId( processId);
                param.setDeliveryTime(time);
                param.setObjectId(objectId);

                result.add(param);
            }else {
                map.get(v.getProjectProductItemId()).forEach(item->{
                    item.setWarehousesId(v.getWarehousesId());
                    item.setAmount(item.getAmount().multiply(v.getAmount()));
                    item.setObjectId(objectId);
                    result.add(item);
                });


            }

        });
        return  new ArrayList<>(result.stream().collect(Collectors.toMap(
                        DeliveryOutRecordAddParam::getProductId,  // 键为 id
                        item -> item, // 值为 Item 对象
                        (item1, item2) -> {
                            item1.setAmount(item1.getAmount().add(item2.getAmount())); // 合并时将 amount 相加
                            return item1;
                        }
                ))
                .values());





    }







    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {
        BizSaleProjectInvoiceAddParam addParam =  BeanUtil.copyProperties(delegateExecution.getVariables(),  BizSaleProjectInvoiceAddParam.class);
        addParam.setProcessId(delegateExecution.getProcessInstanceId());
        String Operator =  (String) delegateExecution.getVariable("initiator");
        Date time =  (Date) delegateExecution.getVariable("freightTime");
        String processId = delegateExecution.getProcessInstanceId();
        addParam.setOperator((String) delegateExecution.getVariable("initiator"));
      //添加发货单
        bizSaleProjectInvoiceService.add(addParam);
        List<BizProcessProjectDeliveryParam.projectProductItemParam>  list =  ( List<BizProcessProjectDeliveryParam.projectProductItemParam> ) delegateExecution.getVariable("projectProductItemList");
        //策略减一
        List<DeliveryOutRecordAddParam>  bathOutRecordParams = createDeliveryOutRecordStrategy(Operator,processId,time,list,addParam.getProjectId());
        recordService.addBathOutRecord(bathOutRecordParams);





    }
}
