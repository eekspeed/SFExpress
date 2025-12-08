package com.sfexpress.domain.waybill.event;

import com.sfexpress.domain.waybill.WaybillId;
import com.sfexpress.shared.DomainEvent;
import java.time.LocalDateTime;

public class WaybillExceptionResolvedEvent implements DomainEvent {
    private final WaybillId waybillId;
    private final String note;
    private final LocalDateTime occurredOn;

    public WaybillExceptionResolvedEvent(WaybillId waybillId, String note) {
        this.waybillId = waybillId;
        this.note = note;
        this.occurredOn = LocalDateTime.now();
    }

    public WaybillId getWaybillId() { return waybillId; }
    public String getNote() { return note; }

    @Override
    public LocalDateTime occurredOn() { return occurredOn; }
}
