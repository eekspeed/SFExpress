package com.sfexpress.domain.resource.driver;

import java.io.Serializable;
import java.util.Objects;

public class DriverId implements Serializable {
    private final String value;

    public DriverId(String value) {
        this.value = value;
    }

    public String getValue() { return value; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DriverId driverId = (DriverId) o;
        return Objects.equals(value, driverId.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
