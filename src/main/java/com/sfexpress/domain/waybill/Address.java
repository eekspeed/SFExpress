package com.sfexpress.domain.waybill;

import java.util.Objects;

/**
 * 地址 - 值对象 (Value Object)
 * 
 * 设计理由：
 * 1. 不可变性：地址信息一旦确定，在运单生命周期内通常不应随意部分修改，保证数据一致性。
 * 2. 业务封装：将省、市、区、详细地址封装在一起，便于整体传递和处理。
 * 3. 逻辑内聚：未来可在此扩展地址解析、格式化输出等逻辑。
 */
public class Address {
    private final String province;
    private final String city;
    private final String district;
    private final String detail;

    public Address(String province, String city, String district, String detail) {
        // 简单的非空校验，实际业务可能更复杂
        if (province == null || city == null || detail == null) {
            throw new IllegalArgumentException("地址信息不完整");
        }
        this.province = province;
        this.city = city;
        this.district = district;
        this.detail = detail;
    }

    public String getProvince() { return province; }
    public String getCity() { return city; }
    public String getDistrict() { return district; }
    public String getDetail() { return detail; }

    public String getFullAddress() {
        return String.format("%s%s%s%s", province, city, district == null ? "" : district, detail);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Address address = (Address) o;
        return Objects.equals(province, address.province) &&
               Objects.equals(city, address.city) &&
               Objects.equals(district, address.district) &&
               Objects.equals(detail, address.detail);
    }

    @Override
    public int hashCode() {
        return Objects.hash(province, city, district, detail);
    }
}
