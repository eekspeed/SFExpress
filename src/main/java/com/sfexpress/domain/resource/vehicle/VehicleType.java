package com.sfexpress.domain.resource.vehicle;

public enum VehicleType {
    TRUCK("货车"),
    VAN("面包车"),
    PLANE("飞机");

    private final String description;

    VehicleType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
