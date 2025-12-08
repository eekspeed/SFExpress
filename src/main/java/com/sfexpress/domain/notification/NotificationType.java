package com.sfexpress.domain.notification;

/**
 * 通知类型 - 枚举
 * 
 * 设计理由：
 * 1. 区分业务场景：不同的业务场景可能对应不同的通知模板和优先级。
 * 2. 扩展性：未来可以方便地添加新的通知类型（如“异常警告”、“签收通知”）。
 */
public enum NotificationType {
    NEW_WAYBILL("新运单通知"),
    WAYBILL_EXCEPTION("运单异常通知"),
    DELIVERY_REMINDER("派送提醒");

    private final String description;

    NotificationType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
