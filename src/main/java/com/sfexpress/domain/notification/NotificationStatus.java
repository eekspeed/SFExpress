package com.sfexpress.domain.notification;

/**
 * 通知状态 - 枚举
 */
public enum NotificationStatus {
    PENDING("待发送"),
    SENT("已发送"),
    FAILED("发送失败"),
    READ("已读");

    private final String description;

    NotificationStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
