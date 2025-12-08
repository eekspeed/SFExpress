package com.sfexpress.application.DomainEventHandlers.waybill;

import com.sfexpress.domain.transport.event.TransportTaskDepartedEvent;
import com.sfexpress.domain.waybill.WaybillId;
import com.sfexpress.domain.waybill.WaybillRepository;

/**
 * 运输任务发车事件处理器
 * 
 * 职责：
 * 当运输任务发车时，批量更新该车次上所有运单的状态为“运输中”。
 */
public class TransportTaskDepartedEventHandler {

    private final WaybillRepository waybillRepository;

    public TransportTaskDepartedEventHandler(WaybillRepository waybillRepository) {
        this.waybillRepository = waybillRepository;
    }

    public void handle(TransportTaskDepartedEvent event) {
        for (WaybillId waybillId : event.getWaybillIds()) {
            // 实际生产中应使用批量查询接口 (findByIds) 以提高性能
            waybillRepository.findById(waybillId).ifPresent(waybill -> {
                // 调用运单聚合的业务方法，更新状态并记录轨迹
                waybill.depart(event.getStartStation(), event.getEndStation());
                waybillRepository.save(waybill);
            });
        }
    }
}
