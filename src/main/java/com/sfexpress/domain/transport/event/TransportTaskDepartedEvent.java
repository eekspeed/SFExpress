package com.sfexpress.domain.transport.event;

import com.sfexpress.domain.transport.TransportTaskId;
import com.sfexpress.domain.waybill.WaybillId;
import com.sfexpress.shared.DomainEvent;

import java.time.LocalDateTime;
import java.util.List;

public class TransportTaskDepartedEvent implements DomainEvent {
    private final TransportTaskId transportTaskId;
    private final String startStation;
    private final String endStation;
    private final List<WaybillId> waybillIds;
    private final LocalDateTime occurredOn;

    public TransportTaskDepartedEvent(TransportTaskId transportTaskId, String startStation, String endStation, List<WaybillId> waybillIds) {
        this.transportTaskId = transportTaskId;
        this.startStation = startStation;
        this.endStation = endStation;
        this.waybillIds = waybillIds;
        this.occurredOn = LocalDateTime.now();
    }

    public TransportTaskId getTransportTaskId() { return transportTaskId; }
    public String getStartStation() { return startStation; }
    public String getEndStation() { return endStation; }
    public List<WaybillId> getWaybillIds() { return waybillIds; }

    @Override
    public LocalDateTime occurredOn() { return occurredOn; }
}
