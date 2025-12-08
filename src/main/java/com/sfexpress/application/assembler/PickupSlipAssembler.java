package com.sfexpress.application.assembler;

import com.sfexpress.domain.waybill.Waybill;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 揽收单装配器 (Assembler)
 * 
 * 职责：
 * 1. 将领域对象 (Waybill) 转换为 视图/打印对象 (PickupSlipDTO)。
 * 2. 处理展示相关的逻辑，如数据格式化、敏感信息脱敏、拼接字符串等。
 * 
 * 理由：
 * 打印逻辑属于“展示层”或“应用层”的关注点，不应污染领域模型。
 * 领域模型只负责存储准确的业务数据，而如何展示（例如是否隐藏手机号中间四位）是应用层的策略。
 */
public class PickupSlipAssembler {

    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public PickupSlipDTO toDTO(Waybill waybill) {
        if (waybill == null) {
            return null;
        }

        PickupSlipDTO dto = new PickupSlipDTO();
        
        // 基础信息映射
        dto.setWaybillId(waybill.getId().getValue());
        
        // 寄件人信息处理
        dto.setSenderName(waybill.getSender().getName());
        dto.setSenderPhone(maskPhoneNumber(waybill.getSender().getPhone())); // 脱敏处理
        dto.setSenderAddress(waybill.getSender().getAddress().getFullAddress());
        
        // 收件人信息处理
        dto.setReceiverName(waybill.getReceiver().getName());
        dto.setReceiverPhone(maskPhoneNumber(waybill.getReceiver().getPhone())); // 脱敏处理
        dto.setReceiverAddress(waybill.getReceiver().getAddress().getFullAddress());
        
        // 包裹信息格式化
        dto.setPackageDescription(waybill.getPackageInfo().getDescription());
        dto.setWeightInfo(waybill.getPackageInfo().getWeight() + " kg"); // 添加单位
        
        // 打印元数据
        dto.setPrintTime(LocalDateTime.now().format(TIME_FORMATTER));
        dto.setBarcode(generateBarcode(waybill.getId().getValue()));

        return dto;
    }

    /**
     * 手机号脱敏逻辑
     * 示例：13812345678 -> 138****5678
     */
    private String maskPhoneNumber(String phone) {
        if (phone == null || phone.length() < 11) {
            return phone;
        }
        return phone.replaceAll("(\\d{3})\\d{4}(\\d{4})", "$1****$2");
    }

    /**
     * 条形码生成逻辑 (模拟)
     * 实际可能需要调用特定的编码库
     */
    private String generateBarcode(String id) {
        return "||| " + id + " |||";
    }
}
