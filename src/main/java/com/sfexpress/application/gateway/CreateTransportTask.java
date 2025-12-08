package com.sfexpress.application.gateway;

import com.sfexpress.domain.resource.driver.DriverId;
import com.sfexpress.domain.resource.vehicle.VehicleId;
import com.sfexpress.domain.transport.*;
import com.sfexpress.domain.waybill.WaybillId;

import java.util.List;

/**
 * 运输任务应用服务
 * 
 * 职责：
 * 接收来自外部（如调度系统、人工调度员）的指令，协调领域对象执行操作。
 * 
 * 注意：
 * 本系统作为“执行系统”，不包含复杂的调度算法（如车辆路径优化 VRP）。
 * 调度决策由外部系统计算完成后，通过 API 调用此服务下发任务。
 */
public class CreateTransportTask {

    private final TransportTaskRepository repository;

    public CreateTransportTask(TransportTaskRepository repository) {
        this.repository = repository;
    }

    /**
     * 创建运输任务 (接收调度指令)
     * 
     * @param command 包含调度结果的指令对象
     */
    public void createTransportTask(CreateTransportTaskCommand command) {
        // 1. 将 DTO/Command 转换为领域对象
        TransportTaskId taskId = new TransportTaskId();
        
        // 2. 创建聚合根 (体现了调度结果：某辆车、某司机、走某条线)
        TransportTask task = new TransportTask(
            taskId, 
            command.getStartStation(), 
            command.getEndStation()
        );
        
        // 3. 分配资源 (调度系统已经决定好了)
        task.assignResources(
            new VehicleId(command.getVehicleId()), 
            new DriverId(command.getDriverId())
        );
        
        // 4. 绑定运单 (调度系统已经决定了哪些货上这辆车)
        for (String waybillId : command.getWaybillIds()) {
            task.loadPackage(new WaybillId(waybillId));
        }
        
        // 5. 持久化
        repository.save(task);
    }

    // Command DTO (内部类或独立文件)
    public static class CreateTransportTaskCommand {
        private String startStation;
        private String endStation;
        private String vehicleId;
        private String driverId;
        private List<String> waybillIds;

        // Getters and Setters
        public String getStartStation() { return startStation; }
        public String getEndStation() { return endStation; }
        public String getVehicleId() { return vehicleId; }
        public String getDriverId() { return driverId; }
        public List<String> getWaybillIds() { return waybillIds; }
    }
}
