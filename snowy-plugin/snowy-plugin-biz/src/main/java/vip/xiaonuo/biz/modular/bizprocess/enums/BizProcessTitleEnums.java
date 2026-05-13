package vip.xiaonuo.biz.modular.bizprocess.enums;


import lombok.Getter;
import vip.xiaonuo.common.exception.CommonException;

/**
 * 产品管理枚举
 *
 * @author 李治磊
 * @date  2024/07/20 20:18
 **/
@Getter
public enum BizProcessTitleEnums {

    /** 任务状态 */
    Process_sale_project_init("{}发起的{}项目申请","项目审批流程标题"),
    Process_sale_project_play("{}发起的{}项目收款确认","项目添加付款进度标题模板"),
    Process_sale_project_delivery("{}发起的{}项目发货单申请确认","项目添加发货单标题模板"),
    Process_procure("{}发起的采购申请","采购申请模板"),
    Process_reimbursement("{}发起的{}报销申请","报销申请模板"),
    Process_sale_project_product_return("{}发起的{}项目退货申请","退货申请模板"),
    Process_project_reissue_product("{}发起的项目补货申请","补货申请模板"),
    Process_payment("{}发起的{}收款单申请","收款单申请模板"),
    Process_procure_in_warehouse("{}发起的入库申请","入库申请模板"),
    Process_make_payment("{}发起的{}付款申请","报销申请模板"),
    Process_ask_leave("{}发起的{}申请","请假申请标题模板");


    private final String value;
    private final String name;


    BizProcessTitleEnums(String value,String name) {
        this.value = value;
        this.name = name;
    }

    public static void validate(String value) {

        boolean flag = Process_sale_project_init.getValue().equals(value) || Process_sale_project_play.getValue().equals(value)||Process_sale_project_delivery.getValue().equals(value)||Process_procure.getValue().equals(value);
        if(!flag) {
            throw new CommonException("不支持的流程：{}", value);
        }
    }
}
