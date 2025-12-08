package com.sfexpress.domain.resource.driver;

/**
 * 司机 - 聚合根
 * 属于资源管理领域
 */
public class Driver {
    private final DriverId id;
    private String name;
    private String licenseNumber;
    private String phoneNumber;
    private boolean isAvailable;

    public Driver(DriverId id, String name, String licenseNumber, String phoneNumber) {
        this.id = id;
        this.name = name;
        this.licenseNumber = licenseNumber;
        this.phoneNumber = phoneNumber;
        this.isAvailable = true;
    }

    public void assignTask() {
        this.isAvailable = false;
    }

    public void completeTask() {
        this.isAvailable = true;
    }

    public DriverId getId() { return id; }
    public String getName() { return name; }
    public String getLicenseNumber() { return licenseNumber; }
    public String getPhoneNumber() { return phoneNumber; }
    public boolean isAvailable() { return isAvailable; }
}
