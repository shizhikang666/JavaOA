package vip.xiaonuo.dev.modular.sse.enums;

import lombok.Getter;

@Getter
public enum NoticeEnum {
    FlushProcessNotice("FlushProcessNotice"),
    FlushMessageNotice("FlushMessageNotice");
    private final String value;
    NoticeEnum(String value) {
        this.value = value;

    }
}
