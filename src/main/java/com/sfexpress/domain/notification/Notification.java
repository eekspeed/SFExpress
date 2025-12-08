package com.sfexpress.domain.notification;

import java.time.LocalDateTime;

/**
 * 通知 - 聚合根 (Aggregate Root)
 * 
 * 设计理由：
 * 1. 独立领域 (Generic Subdomain)：通知机制通常是通用的，不应与具体的业务领域（如运单）强耦合。
 *    运单域只负责发布事件，通知域负责订阅事件并生成通知。
 * 2. 生命周期管理：通知也有自己的生命周期（生成 -> 发送 -> 已读/失败），需要作为一个聚合来管理。
 * 3. 审计与追踪：作为聚合根，可以方便地记录通知的历史，用于后续的审计（例如：工作人员是否真的收到了通知？）。
 */
public class Notification {
    
    private final NotificationId id;
    
    // 接收者标识 (可以是员工ID，也可以是客户ID，这里使用泛化的String)
    private final String recipientId;
    
    // 通知内容
    private final String title;
    private final String content;
    
    // 元数据
    private final NotificationType type;
    private NotificationStatus status;
    private final LocalDateTime createTime;
    private LocalDateTime sentTime;

    public Notification(NotificationId id, String recipientId, String title, String content, NotificationType type) {
        this.id = id;
        this.recipientId = recipientId;
        this.title = title;
        this.content = content;
        this.type = type;
        this.status = NotificationStatus.PENDING;
        this.createTime = LocalDateTime.now();
    }

    // --- 业务行为 ---

    /**
     * 标记为已发送
     */
    public void markAsSent() {
        if (this.status != NotificationStatus.PENDING && this.status != NotificationStatus.FAILED) {
            // 幂等处理或抛出异常
            return;
        }
        this.status = NotificationStatus.SENT;
        this.sentTime = LocalDateTime.now();
    }

    /**
     * 标记为发送失败
     */
    public void markAsFailed() {
        this.status = NotificationStatus.FAILED;
    }

    /**
     * 标记为已读
     */
    public void markAsRead() {
        this.status = NotificationStatus.READ;
    }

    // --- Getters ---

    public NotificationId getId() { return id; }
    public String getRecipientId() { return recipientId; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public NotificationType getType() { return type; }
    public NotificationStatus getStatus() { return status; }
    public LocalDateTime getCreateTime() { return createTime; }
    public LocalDateTime getSentTime() { return sentTime; }
}
