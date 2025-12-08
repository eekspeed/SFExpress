package com.sfexpress.domain.resource.station;

public enum StationType {
    OUTLET("网点"),
    TRANSFER_CENTER("中转场"),
    DISTRIBUTION_CENTER("集散中心");

    private final String description;

    StationType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
