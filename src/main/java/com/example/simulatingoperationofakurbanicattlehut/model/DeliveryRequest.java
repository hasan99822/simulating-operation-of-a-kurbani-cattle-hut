package com.example.simulatingoperationofakurbanicattlehut.model;

public class DeliveryRequest {
    private String  deliveryAddress,  deliveryStatus, estimatedArrival;
    private int deliveryId, orderId,preferredTime;

    public DeliveryRequest(String deliveryAddress, String deliveryStatus, String estimatedArrival, int deliveryId, int orderId, int preferredTime) {
        this.deliveryAddress = deliveryAddress;
        this.deliveryStatus = deliveryStatus;
        this.estimatedArrival = estimatedArrival;
        this.deliveryId = deliveryId;
        this.orderId = orderId;
        this.preferredTime = preferredTime;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public String getDeliveryStatus() {
        return deliveryStatus;
    }

    public String getEstimatedArrival() {
        return estimatedArrival;
    }

    public int getDeliveryId() {
        return deliveryId;
    }

    public int getOrderId() {
        return orderId;
    }

    public int getPreferredTime() {
        return preferredTime;
    }

    @Override
    public String toString() {
        return "DeliveryRequest{" +
                "deliveryAddress='" + deliveryAddress + '\'' +
                ", deliveryStatus='" + deliveryStatus + '\'' +
                ", estimatedArrival='" + estimatedArrival + '\'' +
                ", deliveryId=" + deliveryId +
                ", orderId=" + orderId +
                ", preferredTime=" + preferredTime +
                '}';
    }
}
