package com.sfexpress.domain.resource.station;

/**
 * 网点/中转站 - 聚合根
 * 属于资源/基础数据领域
 */
public class Station {
    private final StationId id;
    private String name;
    private StationType type;
    private String address;
    private String contactPhone;
    private boolean isActive;

    public Station(StationId id, String name, StationType type, String address, String contactPhone) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.address = address;
        this.contactPhone = contactPhone;
        this.isActive = true;
    }

    public void updateInfo(String name, String address, String contactPhone) {
        this.name = name;
        this.address = address;
        this.contactPhone = contactPhone;
    }

    public void disable() {
        this.isActive = false;
    }

    public void enable() {
        this.isActive = true;
    }

    // Getters
    public StationId getId() { return id; }
    public String getName() { return name; }
    public StationType getType() { return type; }
    public String getAddress() { return address; }
    public String getContactPhone() { return contactPhone; }
    public boolean isActive() { return isActive; }
}
