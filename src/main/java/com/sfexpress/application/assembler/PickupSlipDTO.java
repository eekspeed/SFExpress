package com.sfexpress.application.assembler;

/**
 * 揽收单 DTO (Data Transfer Object)
 * 
 * 用于承载打印所需的格式化数据。
 * 它不包含业务逻辑，只包含展示逻辑所需的数据字段。
 */
public class PickupSlipDTO {
    private String waybillId;
    private String senderName;
    private String senderPhone; // 可能需要脱敏
    private String senderAddress;
    private String receiverName;
    private String receiverPhone; // 可能需要脱敏
    private String receiverAddress;
    private String packageDescription;
    private String weightInfo; // 格式化后的重量字符串，如 "1.5 kg"
    private String printTime;
    private String barcode; // 条形码编码

    // Getters and Setters
    public String getWaybillId() { return waybillId; }
    public void setWaybillId(String waybillId) { this.waybillId = waybillId; }
    
    public String getSenderName() { return senderName; }
    public void setSenderName(String senderName) { this.senderName = senderName; }
    
    public String getSenderPhone() { return senderPhone; }
    public void setSenderPhone(String senderPhone) { this.senderPhone = senderPhone; }
    
    public String getSenderAddress() { return senderAddress; }
    public void setSenderAddress(String senderAddress) { this.senderAddress = senderAddress; }
    
    public String getReceiverName() { return receiverName; }
    public void setReceiverName(String receiverName) { this.receiverName = receiverName; }
    
    public String getReceiverPhone() { return receiverPhone; }
    public void setReceiverPhone(String receiverPhone) { this.receiverPhone = receiverPhone; }
    
    public String getReceiverAddress() { return receiverAddress; }
    public void setReceiverAddress(String receiverAddress) { this.receiverAddress = receiverAddress; }
    
    public String getPackageDescription() { return packageDescription; }
    public void setPackageDescription(String packageDescription) { this.packageDescription = packageDescription; }
    
    public String getWeightInfo() { return weightInfo; }
    public void setWeightInfo(String weightInfo) { this.weightInfo = weightInfo; }
    
    public String getPrintTime() { return printTime; }
    public void setPrintTime(String printTime) { this.printTime = printTime; }
    
    public String getBarcode() { return barcode; }
    public void setBarcode(String barcode) { this.barcode = barcode; }
}
