package com.sfexpress.domain.waybill.event;

import com.sfexpress.domain.waybill.WaybillId;
import com.sfexpress.shared.DomainEvent;
import java.time.LocalDateTime;

public class WaybillSignedEvent implements DomainEvent {
    private final WaybillId waybillId;
    private final String signer;
    private final LocalDateTime occurredOn;

    public WaybillSignedEvent(WaybillId waybillId, String signer) {
        this.waybillId = waybillId;
        this.signer = signer;
        this.occurredOn = LocalDateTime.now();
    }

    public WaybillId getWaybillId() { return waybillId; }
    public String getSigner() { return signer; }

    @Override
    public LocalDateTime occurredOn() { return occurredOn; }
}
