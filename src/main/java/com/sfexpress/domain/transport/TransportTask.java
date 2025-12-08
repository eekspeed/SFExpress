package com.sfexpress.domain.transport;

import com.sfexpress.domain.transport.event.TransportTaskArrivedEvent;
import com.sfexpress.domain.transport.event.TransportTaskCancelledEvent;
import com.sfexpress.domain.transport.event.TransportTaskDepartedEvent;
import com.sfexpress.domain.transport.event.TransportTaskDestinationChangedEvent;
import com.sfexpress.domain.resource.vehicle.VehicleId;
import com.sfexpress.domain.resource.driver.DriverId;
import com.sfexpress.domain.waybill.WaybillId;
import com.sfexpress.shared.DomainEvent;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 运输任务 - 聚合根 (Aggregate Root)
 * 
 * 设计理由：
 * 1. 调度核心：运输任务是调度员工作的核心产物，它将“车”、“人”、“货”和“路线”绑定在一起。
 * 2. 资源一致性：确保一个任务必须有明确的起点和终点，且在发车前必须分配车辆和司机。
 * 3. 货物追踪：通过维护装载清单 (Loading Manifest)，可以知道这辆车上装了哪些运单，
 *    这对于后续更新运单状态（如批量更新为“运输中”）至关重要。
 */
public class TransportTask {
    
    private final TransportTaskId id;
    
    // 路线信息 (简化版，只关注起止点)
    private final String startStation;
    private String endStation;
    
    // 调度资源
    private VehicleId vehicleId;
    private DriverId driverId;
    
    // 装载清单 (只存ID引用，不持有庞大的运单对象)
    private final List<WaybillId> loadingManifest;
    
    // 状态与时间
    private TransportStatus status;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;

    // 暂存的领域事件
    private final List<DomainEvent> domainEvents = new ArrayList<>();

    public TransportTask(TransportTaskId id, String startStation, String endStation) {
        this.id = id;
        this.startStation = startStation;
        this.endStation = endStation;
        this.status = TransportStatus.PENDING;
        this.loadingManifest = new ArrayList<>();
    }

    // --- 业务行为 ---

    /**
     * 分配资源 (车辆和司机)
     */
    public void assignResources(VehicleId vehicleId, DriverId driverId) {
        if (this.status != TransportStatus.PENDING) {
            throw new IllegalStateException("只能在待发车状态下分配资源");
        }
        this.vehicleId = vehicleId;
        this.driverId = driverId;
    }

    /**
     * 装载包裹
     */
    public void loadPackage(WaybillId waybillId) {
        if (this.status != TransportStatus.PENDING) {
            throw new IllegalStateException("只能在发车前装载包裹");
        }
        if (!loadingManifest.contains(waybillId)) {
            loadingManifest.add(waybillId);
        }
    }

    /**
     * 变更目的地 (路线变更)
     * @param newEndStation 新的目的地
     */
    public void changeDestination(String newEndStation) {
        if (this.status == TransportStatus.COMPLETED || this.status == TransportStatus.CANCELLED) {
            throw new IllegalStateException("当前状态无法变更目的地");
        }
        if (newEndStation == null || newEndStation.equals(this.endStation)) {
            return;
        }
        
        String oldEndStation = this.endStation;
        this.endStation = newEndStation;
        
        // 发布事件，以便通知司机和相关网点
        registerEvent(new TransportTaskDestinationChangedEvent(this.id, oldEndStation, newEndStation, this.driverId));
    }

    /**
     * 取消任务
     * @param reason 取消原因
     */
    public void cancel(String reason) {
        if (this.status == TransportStatus.COMPLETED) {
            throw new IllegalStateException("已完成的任务无法取消");
        }
        this.status = TransportStatus.CANCELLED;
        
        registerEvent(new TransportTaskCancelledEvent(this.id, reason, this.driverId));
    }

    /**
     * 发车
     */
    public void depart() {
        if (vehicleId == null || driverId == null) {
            throw new IllegalStateException("必须先分配车辆和司机才能发车");
        }
        if (loadingManifest.isEmpty()) {
            throw new IllegalStateException("空车不能发车");
        }
        this.status = TransportStatus.IN_TRANSIT;
        this.departureTime = LocalDateTime.now();
        
        registerEvent(new TransportTaskDepartedEvent(this.id, this.startStation, this.endStation, new ArrayList<>(this.loadingManifest)));
    }

    /**
     * 到达目的地
     */
    public void arrive() {
        if (this.status != TransportStatus.IN_TRANSIT) {
            throw new IllegalStateException("任务未在运输中");
        }
        this.status = TransportStatus.COMPLETED;
        this.arrivalTime = LocalDateTime.now();
        
        registerEvent(new TransportTaskArrivedEvent(this.id, this.endStation, new ArrayList<>(this.loadingManifest)));
    }

    // --- 领域事件支持方法 ---

    protected void registerEvent(DomainEvent event) {
        this.domainEvents.add(event);
    }

    public List<DomainEvent> releaseEvents() {
        List<DomainEvent> events = new ArrayList<>(this.domainEvents);
        this.domainEvents.clear();
        return events;
    }

    // --- Getters ---

    public TransportTaskId getId() { return id; }
    public String getStartStation() { return startStation; }
    public String getEndStation() { return endStation; }
    public VehicleId getVehicleId() { return vehicleId; }
    public DriverId getDriverId() { return driverId; }
    public TransportStatus getStatus() { return status; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    
    public List<WaybillId> getLoadingManifest() {
        return Collections.unmodifiableList(loadingManifest);
    }
}
