package com.sfexpress.application.DomainEventHandlers.notification;

import com.sfexpress.domain.notification.Notification;
import com.sfexpress.domain.notification.NotificationId;
import com.sfexpress.domain.notification.NotificationRepository;
import com.sfexpress.domain.notification.NotificationType;
import com.sfexpress.domain.waybill.PersonInfo;
import com.sfexpress.domain.waybill.event.WaybillCreatedEvent;

/**
 * 运单创建事件处理器
 * 负责监听运单创建事件，并向相关网点工作人员发送通知
 */
public class WaybillCreateEventHandler {

    private final NotificationRepository notificationRepository;

    public WaybillCreateEventHandler(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    /**
     * 处理运单创建事件
     * @param event 领域事件
     */
    public void handle(WaybillCreatedEvent event) {
        // 1. 确定通知接收者
        // 在实际业务中，这里可能需要调用“网点服务”或“权限服务”来查询该运单所属区域的网点负责人
        // 这里简化为直接指定一个模拟的接收者ID
        String staffId = determineOutletStaff(event.getSender());

        // 2. 构建通知内容
        String title = "新运单提醒";
        String content = String.format("收到新运单 %s，寄件人：%s，请及时处理。", 
                event.getWaybillId().getValue(), 
                event.getSender().getName());

        // 3. 创建通知聚合
        Notification notification = new Notification(
                new NotificationId(),
                staffId,
                title,
                content,
                NotificationType.NEW_WAYBILL
        );

        // 4. 保存通知 (后续由基础设施层负责实际发送，如调用短信网关)
        notificationRepository.save(notification);
    }

    private String determineOutletStaff(PersonInfo sender) {
        // 模拟逻辑：根据寄件人地址查找负责该区域的网点工作人员
        // return outletService.findStaffByAddress(sender.getAddress());
        return "STAFF_001"; 
    }
}

