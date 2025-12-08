package com.sfexpress.domain.waybill.event;

import com.sfexpress.domain.waybill.PackageInfo;
import com.sfexpress.domain.waybill.PersonInfo;
import com.sfexpress.domain.waybill.WaybillId;
import com.sfexpress.shared.DomainEvent;
import java.time.LocalDateTime;

public class WaybillCreatedEvent implements DomainEvent {
    private final WaybillId waybillId;
    private final PersonInfo sender;
    private final PersonInfo receiver;
    private final PackageInfo packageInfo;
    private final LocalDateTime occurredOn;

    public WaybillCreatedEvent(WaybillId waybillId, PersonInfo sender, PersonInfo receiver, PackageInfo packageInfo) {
        this.waybillId = waybillId;
        this.sender = sender;
        this.receiver = receiver;
        this.packageInfo = packageInfo;
        this.occurredOn = LocalDateTime.now();
    }

    public WaybillId getWaybillId() { return waybillId; }
    public PersonInfo getSender() { return sender; }
    public PersonInfo getReceiver() { return receiver; }
    public PackageInfo getPackageInfo() { return packageInfo; }

    @Override
    public LocalDateTime occurredOn() {
        return occurredOn;
    }
}
