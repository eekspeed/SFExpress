package com.sfexpress.domain.waybill.event;

import com.sfexpress.domain.waybill.WaybillId;
import com.sfexpress.shared.DomainEvent;
import java.time.LocalDateTime;

public class WaybillDepartedEvent implements DomainEvent {
    private final WaybillId waybillId;
    private final String currentLocation;
    private final String nextStation;
    private final LocalDateTime occurredOn;

    public WaybillDepartedEvent(WaybillId waybillId, String currentLocation, String nextStation) {
        this.waybillId = waybillId;
        this.currentLocation = currentLocation;
        this.nextStation = nextStation;
        this.occurredOn = LocalDateTime.now();
    }

    public WaybillId getWaybillId() { return waybillId; }
    public String getCurrentLocation() { return currentLocation; }
    public String getNextStation() { return nextStation; }

    @Override
    public LocalDateTime occurredOn() { return occurredOn; }
}
