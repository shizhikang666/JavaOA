package vip.xiaonuo.notice.core.enums;
import lombok.Getter;
/**
 * 具体需要通知
 */
@Getter
public enum NoticeDataTypeEnum {



    BIZ_TEAM_PROJECT("BIZ_TEAM_PROJECT"),
    BIZ_TEAM_PROJECT_USER("BIZ_TEAM_PROJECT_USER"),
    BIZ_TEAM_PROJECT_COMMENT("BIZ_TEAM_PROJECT_COMMENT"),
    BIZ_PAYROLL("BIZ_PAYROLL");
    private final String value;

    NoticeDataTypeEnum(String value) {
        this.value = value;
    }

}
