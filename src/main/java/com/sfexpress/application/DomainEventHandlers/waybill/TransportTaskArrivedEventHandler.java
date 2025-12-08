package com.sfexpress.application.DomainEventHandlers.waybill;

import com.sfexpress.domain.transport.event.TransportTaskArrivedEvent;
import com.sfexpress.domain.waybill.WaybillId;
import com.sfexpress.domain.waybill.WaybillRepository;

/**
 * 运输任务到达事件处理器
 * 
 * 职责：
 * 当运输任务到达目的地时，批量更新该车次上所有运单的轨迹信息。
 */
public class TransportTaskArrivedEventHandler {

    private final WaybillRepository waybillRepository;

    public TransportTaskArrivedEventHandler(WaybillRepository waybillRepository) {
        this.waybillRepository = waybillRepository;
    }

    public void handle(TransportTaskArrivedEvent event) {
        for (WaybillId waybillId : event.getWaybillIds()) {
            waybillRepository.findById(waybillId).ifPresent(waybill -> {
                // 记录到达轨迹
                waybill.arriveAt(event.getLocation());
                waybillRepository.save(waybill);
            });
        }
    }
}
