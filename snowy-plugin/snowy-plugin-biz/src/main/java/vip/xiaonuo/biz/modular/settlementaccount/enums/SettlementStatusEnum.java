package vip.xiaonuo.biz.modular.settlementaccount.enums;

import lombok.Getter;

@Getter
public enum SettlementStatusEnum {
    Unsettled("Unsettled"),
    AlreadySettled("AlreadySettled");

    private final String value;

    SettlementStatusEnum(String value) {
        this.value = value;
    }

}
