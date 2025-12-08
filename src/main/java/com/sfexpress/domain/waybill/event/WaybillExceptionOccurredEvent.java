package com.sfexpress.domain.waybill.event;

import com.sfexpress.domain.waybill.WaybillId;
import com.sfexpress.shared.DomainEvent;
import java.time.LocalDateTime;

public class WaybillExceptionOccurredEvent implements DomainEvent {
    private final WaybillId waybillId;
    private final String location;
    private final String reason;
    private final LocalDateTime occurredOn;

    public WaybillExceptionOccurredEvent(WaybillId waybillId, String location, String reason) {
        this.waybillId = waybillId;
        this.location = location;
        this.reason = reason;
        this.occurredOn = LocalDateTime.now();
    }

    public WaybillId getWaybillId() { return waybillId; }
    public String getLocation() { return location; }
    public String getReason() { return reason; }

    @Override
    public LocalDateTime occurredOn() { return occurredOn; }
}
