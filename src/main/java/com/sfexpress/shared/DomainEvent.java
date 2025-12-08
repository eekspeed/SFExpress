package com.sfexpress.shared;

import java.time.LocalDateTime;

/**
 * 领域事件接口
 * 所有领域事件都应实现此接口，携带事件发生的时间。
 */
public interface DomainEvent {
    LocalDateTime occurredOn();
}
