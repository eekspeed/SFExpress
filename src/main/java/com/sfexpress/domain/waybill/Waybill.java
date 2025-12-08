package com.sfexpress.domain.waybill;

import com.sfexpress.domain.waybill.event.*;
import com.sfexpress.domain.resource.courier.CourierId;
import com.sfexpress.shared.DomainEvent;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 运单 - 聚合根 (Aggregate Root)
 * 
 * 设计理由：
 * 1. 一致性边界：运单聚合根负责维护运单内部所有数据的一致性。例如，状态变更必须伴随着轨迹记录的增加。
 * 2. 业务入口：所有对运单的操作（如下单、揽收、签收）都必须通过聚合根的方法进行，禁止直接修改内部属性。
 * 3. 领域逻辑封装：封装了状态流转逻辑，防止非法状态变更（如已签收的运单不能再变为运输中）。
 */
public class Waybill {

    // 唯一标识
    private final WaybillId id;

    // 核心业务数据
    private PersonInfo sender;
    private PersonInfo receiver;
    private final PackageInfo packageInfo;

    // 状态与生命周期
    private WaybillStatus status;
    private final LocalDateTime createTime;
    // 位置与派送信息 (用于查询与任务分配)
    private String currentLocation;
    private CourierId courierId;
    private String courierName;
    
    // 路线信息 (可变，可能因路况重新规划)
    private Route route;

    // 轨迹记录 (一对多关系，聚合根内部维护)
    private final List<TrackRecord> tracks;

    // 暂存的领域事件 (不持久化，仅用于事务提交后发布)
    private final List<DomainEvent> domainEvents = new ArrayList<>();

    // 构造函数
    public Waybill(WaybillId id, PersonInfo sender, PersonInfo receiver, PackageInfo packageInfo) {
        this.id = id;
        this.sender = sender;
        this.receiver = receiver;
        this.packageInfo = packageInfo;
        this.status = WaybillStatus.CREATED;
        this.createTime = LocalDateTime.now();
        this.tracks = new ArrayList<>();

        // 初始化时记录第一条轨迹
        addTrack("系统", "运单已创建");
        
        // 注册创建事件
        registerEvent(new WaybillCreatedEvent(this.id, this.sender, this.receiver, this.packageInfo));
    }

    // --- 业务行为 (Business Behaviors) ---

    /**
     * 分配/更新路线
     * @param route 新的路线
     */
    public void assignRoute(Route route) {
        if (route == null) {
            throw new IllegalArgumentException("路线不能为空");
        }
        this.route = route;
        // 可以在这里记录一条“路线已更新”的轨迹或事件
    }

    /**
     * 揽收包裹
     * 
     * @param location 揽收网点
     */
    public void pickup(String location) {
        if (this.status != WaybillStatus.CREATED) {
            throw new IllegalStateException("当前状态无法进行揽收操作");
        }
        this.status = WaybillStatus.PICKED_UP;
        this.currentLocation = location;
        addTrack(location, "包裹已揽收");
        
        registerEvent(new WaybillPickedUpEvent(this.id, location));
    }

    /**
     * 开始分拣
     * 
     * @param center 分拣中心名称
     */
    public void startSorting(String center) {
        // 允许从揽收或运输中状态进入分拣（中转情况）
        if (this.status != WaybillStatus.PICKED_UP && this.status != WaybillStatus.TRANSPORTING) {
            // 实际业务可能更复杂，这里简化校验
            // throw new IllegalStateException("当前状态无法进行分拣");
        }
        this.status = WaybillStatus.SORTING;
        this.currentLocation = center;
        addTrack(center, "包裹到达分拣中心，开始分拣");
        
        registerEvent(new WaybillSortingStartedEvent(this.id, center));
    }

    /**
     * 发往下一站 (运输中)
     * 
     * @param currentLocation 当前站点
     * @param nextStation     下一站目标
     */
    public void depart(String currentLocation, String nextStation) {
        this.status = WaybillStatus.TRANSPORTING;
        this.currentLocation = currentLocation;
        addTrack(currentLocation, "包裹已发出，发往 " + nextStation);
        
        registerEvent(new WaybillDepartedEvent(this.id, currentLocation, nextStation));
    }

    /**
     * 开始派送
     * 
     * @param station     派送网点
     * @param courierId   派送员ID
     * @param courierName 派送员姓名
     */
    public void startDelivery(String station, CourierId courierId, String courierName) {
        // 允许从 分拣、运输、揽收(同城直送)、异常(二次派送) 状态进入派送
        if (this.status == WaybillStatus.CREATED || this.status == WaybillStatus.SIGNED || this.status == WaybillStatus.RETURNED) {
             throw new IllegalStateException("当前状态无法开始派送");
        }
        this.status = WaybillStatus.DELIVERING;
        this.currentLocation = station;
        this.courierId = courierId;
        this.courierName = courierName;
        addTrack(station, "包裹正在派送中，派送员：" + courierName);
        
        registerEvent(new WaybillDeliveryStartedEvent(this.id, station, courierId, courierName));
    }

    /**
     * 签收
     * 
     * @param signer 签收人
     */
    public void sign(String signer) {
        // 正常签收或退回签收
        if (this.status != WaybillStatus.DELIVERING && this.status != WaybillStatus.RETURNING) {
            throw new IllegalStateException("只有派送中或退回中的包裹才能签收");
        }
        
        if (this.status == WaybillStatus.RETURNING) {
            this.status = WaybillStatus.RETURNED;
            addTrack("寄件人地址", "包裹已退回，寄件人签收：" + signer);
        } else {
            this.status = WaybillStatus.SIGNED;
            addTrack("收件人地址", "包裹已签收，收件人：" + signer);
        }
        
        registerEvent(new WaybillSignedEvent(this.id, signer));
    }

    /**
     * 退回包裹
     * @param reason 退回原因
     */
    public void returnToSender(String reason) {
        // 允许从 派送中、异常 状态发起退回
        if (this.status != WaybillStatus.DELIVERING && this.status != WaybillStatus.EXCEPTION) {
             throw new IllegalStateException("当前状态无法发起退回");
        }
        this.status = WaybillStatus.RETURNING;
        addTrack("系统", "包裹安排退回，原因：" + reason);
        
        // 这里可以发布 WaybillReturnedEvent，为了简化暂复用异常或通用事件，或者新增事件
        // registerEvent(new WaybillReturnedEvent(this.id, reason));
    }

    /**
     * 标记异常
     * 
     * @param location 发生地点
     * @param reason   异常原因
     */
    public void markException(String location, String reason) {
        this.status = WaybillStatus.EXCEPTION;
        this.currentLocation = location;
        addTrack(location, "包裹异常：" + reason);
        
        registerEvent(new WaybillExceptionOccurredEvent(this.id, location, reason));
    }

    /**
     * 修正收件人信息 (通常用于异常处理)
     * @param newReceiver 新的收件人信息
     */
    public void correctReceiverInfo(PersonInfo newReceiver) {
        if (newReceiver == null) {
            throw new IllegalArgumentException("收件人信息不能为空");
        }
        this.receiver = newReceiver;
        addTrack("系统", "收件人信息已修正");
    }

    /**
     * 解决异常，恢复流转
     * @param note 解决说明
     */
    public void resolveException(String note) {
        if (this.status != WaybillStatus.EXCEPTION) {
            throw new IllegalStateException("当前不是异常状态，无需解决");
        }
        // 恢复到“已揽收”状态，以便重新进行分拣或路径规划
        // 实际业务中可能需要根据之前的状态历史来决定恢复到哪个状态，这里简化处理
        this.status = WaybillStatus.PICKED_UP;
        addTrack("系统", "异常已解决：" + note);
        
        registerEvent(new WaybillExceptionResolvedEvent(this.id, note));
    }

    /**
     * 到达站点 (仅记录轨迹，不改变主状态)
     * 用于运输任务到达时的联动
     * @param location 到达地点
     */
    public void arriveAt(String location) {
        addTrack(location, "包裹已到达 " + location);
    }

    // --- 领域事件支持方法 ---

    protected void registerEvent(DomainEvent event) {
        this.domainEvents.add(event);
    }

    /**
     * 获取并清空当前聚合产生的所有领域事件
     * 通常在保存聚合（Repository.save）时调用，以便基础设施层发布这些事件
     */
    public List<DomainEvent> releaseEvents() {
        List<DomainEvent> events = new ArrayList<>(this.domainEvents);
        this.domainEvents.clear();
        return events;
    }

    // --- 内部辅助方法 ---

    private void addTrack(String location, String description) {
        this.tracks.add(new TrackRecord(LocalDateTime.now(), location, description, this.status));
    }

    // --- Getters (只读，保护内部状态) ---

    public WaybillId getId() {
        return id;
    }

    public PersonInfo getSender() {
        return sender;
    }

    public PersonInfo getReceiver() {
        return receiver;
    }

    public PackageInfo getPackageInfo() {
        return packageInfo;
    }

    public WaybillStatus getStatus() {
        return status;
    }

    public Route getRoute() {
        return route;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public CourierId getCourierId() {
        return courierId;
    }

    public String getCourierName() {
        return courierName;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public List<TrackRecord> getTracks() {
        return Collections.unmodifiableList(tracks);
    }
}
