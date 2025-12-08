package com.sfexpress.domain.waybill.event;

import com.sfexpress.domain.waybill.WaybillId;
import com.sfexpress.shared.DomainEvent;
import java.time.LocalDateTime;

public class WaybillDeliveryStartedEvent implements DomainEvent {
    private final WaybillId waybillId;
    private final String station;
    private final String courierId;
    private final String courierName;
    private final LocalDateTime occurredOn;

    public WaybillDeliveryStartedEvent(WaybillId waybillId, String station, String courierId, String courierName) {
        this.waybillId = waybillId;
        this.station = station;
        this.courierId = courierId;
        this.courierName = courierName;
        this.occurredOn = LocalDateTime.now();
    }

    public WaybillId getWaybillId() { return waybillId; }
    public String getStation() { return station; }
    public String getCourierId() { return courierId; }
    public String getCourierName() { return courierName; }

    @Override
    public LocalDateTime occurredOn() { return occurredOn; }
}
