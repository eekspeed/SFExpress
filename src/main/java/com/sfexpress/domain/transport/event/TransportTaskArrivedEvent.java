package com.sfexpress.domain.transport.event;

import com.sfexpress.domain.transport.TransportTaskId;
import com.sfexpress.domain.waybill.WaybillId;
import com.sfexpress.shared.DomainEvent;

import java.time.LocalDateTime;
import java.util.List;

public class TransportTaskArrivedEvent implements DomainEvent {
    private final TransportTaskId transportTaskId;
    private final String location;
    private final List<WaybillId> waybillIds;
    private final LocalDateTime occurredOn;

    public TransportTaskArrivedEvent(TransportTaskId transportTaskId, String location, List<WaybillId> waybillIds) {
        this.transportTaskId = transportTaskId;
        this.location = location;
        this.waybillIds = waybillIds;
        this.occurredOn = LocalDateTime.now();
    }

    public TransportTaskId getTransportTaskId() { return transportTaskId; }
    public String getLocation() { return location; }
    public List<WaybillId> getWaybillIds() { return waybillIds; }

    @Override
    public LocalDateTime occurredOn() { return occurredOn; }
}
