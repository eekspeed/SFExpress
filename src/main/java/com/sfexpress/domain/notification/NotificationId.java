package com.sfexpress.domain.notification;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

/**
 * 通知ID - 值对象
 */
public class NotificationId implements Serializable {
    private final String value;

    public NotificationId() {
        this.value = UUID.randomUUID().toString();
    }

    public NotificationId(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NotificationId that = (NotificationId) o;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
