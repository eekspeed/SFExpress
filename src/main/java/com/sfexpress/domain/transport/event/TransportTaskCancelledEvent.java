package com.sfexpress.domain.transport.event;

import com.sfexpress.domain.resource.driver.DriverId;
import com.sfexpress.domain.transport.TransportTaskId;
import com.sfexpress.shared.DomainEvent;

import java.time.LocalDateTime;

public class TransportTaskCancelledEvent implements DomainEvent {
    private final TransportTaskId transportTaskId;
    private final String reason;
    private final DriverId driverId;
    private final LocalDateTime occurredOn;

    public TransportTaskCancelledEvent(TransportTaskId transportTaskId, String reason, DriverId driverId) {
        this.transportTaskId = transportTaskId;
        this.reason = reason;
        this.driverId = driverId;
        this.occurredOn = LocalDateTime.now();
    }

    public TransportTaskId getTransportTaskId() { return transportTaskId; }
    public String getReason() { return reason; }
    public DriverId getDriverId() { return driverId; }

    @Override
    public LocalDateTime occurredOn() { return occurredOn; }
}
