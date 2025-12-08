package com.sfexpress.domain.waybill.event;

import com.sfexpress.domain.waybill.WaybillId;
import com.sfexpress.shared.DomainEvent;
import java.time.LocalDateTime;

public class WaybillPickedUpEvent implements DomainEvent {
    private final WaybillId waybillId;
    private final String location;
    private final LocalDateTime occurredOn;

    public WaybillPickedUpEvent(WaybillId waybillId, String location) {
        this.waybillId = waybillId;
        this.location = location;
        this.occurredOn = LocalDateTime.now();
    }

    public WaybillId getWaybillId() { return waybillId; }
    public String getLocation() { return location; }

    @Override
    public LocalDateTime occurredOn() { return occurredOn; }
}
