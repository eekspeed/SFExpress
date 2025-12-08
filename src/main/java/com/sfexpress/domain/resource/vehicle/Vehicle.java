package com.sfexpress.domain.resource.vehicle;

/**
 * 车辆 - 聚合根
 * 属于资源管理领域
 */
public class Vehicle {
    private final VehicleId id;
    private final String licensePlate;
    private VehicleType type;
    private double capacityWeight; // kg
    private double capacityVolume; // m3
    private boolean isAvailable;

    public Vehicle(VehicleId id, String licensePlate, VehicleType type, double capacityWeight, double capacityVolume) {
        this.id = id;
        this.licensePlate = licensePlate;
        this.type = type;
        this.capacityWeight = capacityWeight;
        this.capacityVolume = capacityVolume;
        this.isAvailable = true;
    }

    public void markAsInTransit() {
        this.isAvailable = false;
    }

    public void markAsAvailable() {
        this.isAvailable = true;
    }

    public VehicleId getId() { return id; }
    public String getLicensePlate() { return licensePlate; }
    public VehicleType getType() { return type; }
    public double getCapacityWeight() { return capacityWeight; }
    public double getCapacityVolume() { return capacityVolume; }
    public boolean isAvailable() { return isAvailable; }
}
