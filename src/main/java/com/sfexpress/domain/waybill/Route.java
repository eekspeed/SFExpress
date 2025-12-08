package com.sfexpress.domain.waybill;

import java.io.Serializable;
import java.time.Duration;
import java.util.Collections;
import java.util.List;

/**
 * 路线 - 值对象 (Value Object)
 * 
 * 设计理由：
 * 1. 外部服务结果的投影：在快递业务域中，我们不关心路线是如何计算出来的（图算法、节点权重等），
 *    我们只关心“结果”是什么。即：这条路要经过哪些站点？预计多久？
 * 2. 极简主义：移除了 Node、Segment 等复杂的图模型，仅保留业务关心的有序站点列表。
 * 3. 归属权：路线是运单的一个属性，属于运单聚合的一部分。
 */
public class Route implements Serializable {
    
    // 外部路由系统返回的唯一标识，用于后续查询或关联
    private final String routeId;
    
    // 有序的站点列表 (例如：["上海分拣中心", "苏州中转站", "北京分拣中心"])
    // 业务方只需要知道“下一站去哪”，不需要知道经纬度坐标等物理细节
    private final List<String> stationSequence;
    
    // 预计总耗时
    private final Duration estimatedDuration;
    
    // 预估距离 (km)
    private final Double distanceKm;

    public Route(String routeId, List<String> stationSequence, Duration estimatedDuration, Double distanceKm) {
        this.routeId = routeId;
        this.stationSequence = stationSequence != null ? stationSequence : Collections.emptyList();
        this.estimatedDuration = estimatedDuration;
        this.distanceKm = distanceKm;
    }

    public String getRouteId() { return routeId; }
    
    public List<String> getStationSequence() {
        return Collections.unmodifiableList(stationSequence);
    }

    public Duration getEstimatedDuration() { return estimatedDuration; }
    public Double getDistanceKm() { return distanceKm; }

    /**
     * 获取下一站
     * @param currentStation 当前站点名称
     * @return 下一站名称，如果已是终点或当前站点不在路线中，返回 null
     */
    public String getNextStation(String currentStation) {
        int index = stationSequence.indexOf(currentStation);
        if (index >= 0 && index < stationSequence.size() - 1) {
            return stationSequence.get(index + 1);
        }
        return null;
    }
}
