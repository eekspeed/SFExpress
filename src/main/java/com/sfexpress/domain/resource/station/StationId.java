package com.sfexpress.domain.resource.station;

import java.io.Serializable;
import java.util.Objects;

public class StationId implements Serializable {
    private final String value;

    public StationId(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        StationId stationId = (StationId) o;
        return Objects.equals(value, stationId.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
