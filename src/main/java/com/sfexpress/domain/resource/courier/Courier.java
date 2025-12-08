package com.sfexpress.domain.resource.courier;

import com.sfexpress.domain.resource.station.StationId;

/**
 * 配送员 (快递员) - 聚合根
 * 属于资源管理领域
 */
public class Courier {
    private final CourierId id;
    private String name;
    private String phoneNumber;
    private StationId assignedStationId; // 所属网点
    private boolean isAvailable;

    public Courier(CourierId id, String name, String phoneNumber, StationId assignedStationId) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.assignedStationId = assignedStationId;
        this.isAvailable = true;
    }

    public void assignTask() {
        // 快递员可以同时派送多个包裹，所以这里可能不需要简单的 isAvailable = false
        // 但如果表示“休假”或“下班”，则可以使用
    }

    public void markAsUnavailable() {
        this.isAvailable = false;
    }

    public void markAsAvailable() {
        this.isAvailable = true;
    }

    public CourierId getId() { return id; }
    public String getName() { return name; }
    public String getPhoneNumber() { return phoneNumber; }
    public StationId getAssignedStationId() { return assignedStationId; }
    public boolean isAvailable() { return isAvailable; }
}
