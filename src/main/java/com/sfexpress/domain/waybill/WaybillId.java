package com.sfexpress.domain.waybill;

import java.io.Serializable;
import java.util.Objects;

/**
 * 运单号 - 值对象 (Value Object)
 * 
 * 设计理由：
 * 1. 强类型标识：避免使用 String 类型导致含义模糊，明确业务语义。
 * 2. 唯一性：作为运单聚合根的唯一标识 (Identity)。
 */
public class WaybillId implements Serializable {
    private final String value;

    public WaybillId(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("运单号不能为空");
        }
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        WaybillId waybillId = (WaybillId) o;
        return Objects.equals(value, waybillId.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value;
    }
}
