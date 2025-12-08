package com.sfexpress.domain.resource.courier;

import java.io.Serializable;
import java.util.Objects;

public class CourierId implements Serializable {
    private final String value;

    public CourierId(String value) {
        this.value = value;
    }

    public String getValue() { return value; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CourierId courierId = (CourierId) o;
        return Objects.equals(value, courierId.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
