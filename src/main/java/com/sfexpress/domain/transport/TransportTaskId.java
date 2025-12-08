package com.sfexpress.domain.transport;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

public class TransportTaskId implements Serializable {
    private final String value;

    public TransportTaskId() {
        this.value = UUID.randomUUID().toString();
    }

    public TransportTaskId(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TransportTaskId that = (TransportTaskId) o;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
