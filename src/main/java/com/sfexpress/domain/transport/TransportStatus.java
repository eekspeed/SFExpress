package com.sfexpress.domain.transport;

/**
 * 运输任务状态
 */
public enum TransportStatus {
    PENDING("待发车"),
    IN_TRANSIT("运输中"),
    COMPLETED("已到达"),
    CANCELLED("已取消");

    private final String description;

    TransportStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
