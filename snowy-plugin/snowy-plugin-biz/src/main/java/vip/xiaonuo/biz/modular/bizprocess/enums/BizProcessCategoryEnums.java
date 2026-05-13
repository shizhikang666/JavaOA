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
public enum BizProcessCategoryEnums {

    /** 任务状态 */
    Process_sale_project_init("Process_sale_project_init","项目审批流程"),
    Process_sale_project_play("Process_sale_project_play","项目添加付款进度流程"),
    Process_sale_project_delivery("Process_sale_project_delivery","项目添加发货单流程"),
    Process_procure("Process_procure","采购申请流程"),
    Process_procure_in_warehouse("Process_procure_in_warehouse","采购入库流程"),
    Process_reimbursement("Process_reimbursement","报销申请流程"),
    Process_make_payment("Process_make_payment","付款申请流程"),
    Process_payment("Process_payment","收款申请流程"),
    Process_project_reissue_product("Process_project_reissue_product","项目补货流程"),
    Process_sale_project_product_return("Process_sale_project_product_return","项目退货流程"),
    Process_sys("Process_sys","系统流程"),
    Process_ask_leave("Process_ask_leave","请假/出差申请流程");

    private final String value;
    private final String name;


    BizProcessCategoryEnums(String value,String name) {
        this.value = value;
        this.name = name;
    }

    public static void validate(String value) {
        for (BizProcessCategoryEnums enumValue : BizProcessCategoryEnums.values()) {
            if (enumValue.getValue().equals(value)) {
                return; // 找到匹配的值，直接返回
            }
        }
        throw new CommonException("不支持的流程：{}", value);
    }
}
