package com.sfexpress.application.gateway;

import com.sfexpress.domain.waybill.Address;
import com.sfexpress.domain.waybill.Route;

/**
 * 路径规划服务接口 (Gateway Interface)
 * 
 * 这是一个应用层接口，用于定义应用层如何与外部路径规划系统交互。
 * 具体的实现（如调用高德地图API）将在基础设施层提供。
 */
public interface GetRoutePlan {
    
    /**
     * 获取规划路线
     * 
     * @param origin 起点地址
     * @param destination 终点地址
     * @return 路线值对象
     */
    Route fetchRoute(Address origin, Address destination);
}
