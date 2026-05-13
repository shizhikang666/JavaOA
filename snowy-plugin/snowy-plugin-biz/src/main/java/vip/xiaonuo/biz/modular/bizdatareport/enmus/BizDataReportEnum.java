package vip.xiaonuo.biz.modular.bizdatareport.enmus;

import lombok.Getter;

import java.util.List;

@Getter
public enum BizDataReportEnum {

    /**
     * 未成交成交项目状态
     */
    SALE_PROJECT_NOT_DEAL_STATE(List.of("DISCARD","PENDING_APPROVAL","FOLLOW")),
    SALE_PROJECT_DEAL_STATE(List.of("WAIT_DELIVER","SHIPPED","PARTIALLY_SHIPPED","COMPLETED")),
    SALE_PROJECT_NOT_PLAY(List.of("PARTIALLY_PAID","UNPAID"));

    private final List<String> value;
    BizDataReportEnum(List<String> value) {
        this.value = value;
    }
}
