package vip.xiaonuo.biz.modular.bizleaveapplication.enums;

import lombok.Getter;

import java.util.List;

@Getter
public enum BizLeaveDeductMoneyEnum {
    /** 扣钱的类型分类 */

    deductionCategory(List.of("leaveOfAbsence"));

    private final List<String> value;
    BizLeaveDeductMoneyEnum(List<String> value) {
        this.value =value;
    }
}
