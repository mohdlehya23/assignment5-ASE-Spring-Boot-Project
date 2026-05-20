package com.example.deliveryservice.dto;

public class DeliveryDto {
    private String orderId;
    private String status;
    private String address;

    public DeliveryDto() {}

    public DeliveryDto(String orderId, String status, String address) {
        this.orderId = orderId;
        this.status = status;
        this.address = address;
    }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
