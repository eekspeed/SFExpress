package com.sfexpress.domain.waybill;

import java.util.Objects;

/**
 * 人员信息 - 值对象 (Value Object)
 * 
 * 设计理由：
 * 1. 复用性：寄件人和收件人具有相同的属性结构（姓名、电话、地址），使用统一的值对象表示。
 * 2. 完整性：确保联系人信息总是包含必要的姓名和联系方式。
 */
public class PersonInfo {
    private final String name;
    private final String phone;
    private final Address address;

    public PersonInfo(String name, String phone, Address address) {
        if (name == null || phone == null || address == null) {
            throw new IllegalArgumentException("人员信息不完整");
        }
        this.name = name;
        this.phone = phone;
        this.address = address;
    }

    public String getName() { return name; }
    public String getPhone() { return phone; }
    public Address getAddress() { return address; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PersonInfo that = (PersonInfo) o;
        return Objects.equals(name, that.name) &&
               Objects.equals(phone, that.phone) &&
               Objects.equals(address, that.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, phone, address);
    }
}
