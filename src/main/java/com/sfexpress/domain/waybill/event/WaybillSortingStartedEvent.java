package com.sfexpress.domain.waybill.event;

import com.sfexpress.domain.waybill.WaybillId;
import com.sfexpress.shared.DomainEvent;
import java.time.LocalDateTime;

public class WaybillSortingStartedEvent implements DomainEvent {
    private final WaybillId waybillId;
    private final String sortingCenter;
    private final LocalDateTime occurredOn;

    public WaybillSortingStartedEvent(WaybillId waybillId, String sortingCenter) {
        this.waybillId = waybillId;
        this.sortingCenter = sortingCenter;
        this.occurredOn = LocalDateTime.now();
    }

    public WaybillId getWaybillId() { return waybillId; }
    public String getSortingCenter() { return sortingCenter; }

    @Override
    public LocalDateTime occurredOn() { return occurredOn; }
}
