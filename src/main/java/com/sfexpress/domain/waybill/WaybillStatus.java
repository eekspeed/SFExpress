package com.sfexpress.domain.waybill;

/**
 * 运单状态 - 枚举 (Enum)
 * 
 * 设计理由：
 * 1. 状态机核心：定义了运单生命周期中的关键节点。
 * 2. 业务流程控制：聚合根中的业务方法将根据当前状态判断是否允许执行某些操作（如只有在运输中才能签收）。
 */
public enum WaybillStatus {
    CREATED("已下单"),
    PICKED_UP("已揽收"),
    SORTING("分拣中"),
    TRANSPORTING("运输中"),
    DELIVERING("派送中"),
    SIGNED("已签收"),
    RETURNING("退回中"),
    RETURNED("已退回"),
    EXCEPTION("异常");

    private final String description;

    WaybillStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
