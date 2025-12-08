package com.sfexpress.domain.transport.event;

import com.sfexpress.domain.resource.driver.DriverId;
import com.sfexpress.domain.transport.TransportTaskId;
import com.sfexpress.shared.DomainEvent;

import java.time.LocalDateTime;

public class TransportTaskDestinationChangedEvent implements DomainEvent {
    private final TransportTaskId transportTaskId;
    private final String oldEndStation;
    private final String newEndStation;
    private final DriverId driverId; // 需要通知司机
    private final LocalDateTime occurredOn;

    public TransportTaskDestinationChangedEvent(TransportTaskId transportTaskId, String oldEndStation, String newEndStation, DriverId driverId) {
        this.transportTaskId = transportTaskId;
        this.oldEndStation = oldEndStation;
        this.newEndStation = newEndStation;
        this.driverId = driverId;
        this.occurredOn = LocalDateTime.now();
    }

    public TransportTaskId getTransportTaskId() { return transportTaskId; }
    public String getOldEndStation() { return oldEndStation; }
    public String getNewEndStation() { return newEndStation; }
    public DriverId getDriverId() { return driverId; }

    @Override
    public LocalDateTime occurredOn() { return occurredOn; }
}
