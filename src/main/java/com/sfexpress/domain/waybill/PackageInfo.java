package com.sfexpress.domain.waybill;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * 包裹信息 - 值对象 (Value Object)
 * 
 * 设计理由：
 * 1. 业务属性聚合：将重量和体积等物理属性聚合，便于计算运费和安排运输工具。
 * 2. 计量单位统一：在构造时可以强制统一计量单位（如重量kg，体积m³），避免计算错误。
 */
public class PackageInfo {
    private final BigDecimal weight; // kg
    private final BigDecimal volume; // m³
    private final String description; // 物品描述

    public PackageInfo(BigDecimal weight, BigDecimal volume, String description) {
        if (weight == null || weight.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("包裹重量必须大于0");
        }
        this.weight = weight;
        this.volume = volume;
        this.description = description;
    }

    public BigDecimal getWeight() { return weight; }
    public BigDecimal getVolume() { return volume; }
    public String getDescription() { return description; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PackageInfo that = (PackageInfo) o;
        return Objects.equals(weight, that.weight) &&
               Objects.equals(volume, that.volume) &&
               Objects.equals(description, that.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(weight, volume, description);
    }
}
