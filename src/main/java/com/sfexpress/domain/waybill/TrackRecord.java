package com.sfexpress.domain.waybill;

import java.time.LocalDateTime;

/**
 * 轨迹记录 - 值对象 (Value Object)
 * 
 * 设计理由：
 * 1. 历史追溯：记录运单流转过程中的每一个节点，满足“包裹全生命周期的跟踪管理”需求。
 * 2. 不可变性：历史轨迹一旦发生，就是事实，不应被修改。
 */
public class TrackRecord {
    private final LocalDateTime time;
    private final String location;
    private final String description;
    private final WaybillStatus statusSnapshot; // 发生该轨迹时的状态快照

    public TrackRecord(LocalDateTime time, String location, String description, WaybillStatus statusSnapshot) {
        this.time = time;
        this.location = location;
        this.description = description;
        this.statusSnapshot = statusSnapshot;
    }

    public LocalDateTime getTime() { return time; }
    public String getLocation() { return location; }
    public String getDescription() { return description; }
    public WaybillStatus getStatusSnapshot() { return statusSnapshot; }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s (%s)", time, location, description, statusSnapshot.getDescription());
    }
}
