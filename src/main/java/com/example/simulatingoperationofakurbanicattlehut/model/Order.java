package com.example.simulatingoperationofakurbanicattlehut.model;

public class Order {
    private String  cattleId, fulfillmentMethod, paymentStatus, orderStatus;
    private int orderId, buyerId;

    private double totalAmount;

    public Order(String cattleId, String fulfillmentMethod, String paymentStatus, String orderStatus, int orderId, int buyerId, double totalAmount) {
        this.cattleId = cattleId;
        this.fulfillmentMethod = fulfillmentMethod;
        this.paymentStatus = paymentStatus;
        this.orderStatus = orderStatus;
        this.orderId = orderId;
        this.buyerId = buyerId;
        this.totalAmount = totalAmount;
    }

    public String getCattleId() {
        return cattleId;
    }

    public String getFulfillmentMethod() {
        return fulfillmentMethod;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public int getOrderId() {
        return orderId;
    }

    public int getBuyerId() {
        return buyerId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setFulfillmentMethod(String fulfillmentMethod) {
        this.fulfillmentMethod = fulfillmentMethod;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    @Override
    public String toString() {
        return "Order{" +
                "cattleId='" + cattleId + '\'' +
                ", fulfillmentMethod='" + fulfillmentMethod + '\'' +
                ", paymentStatus='" + paymentStatus + '\'' +
                ", orderStatus='" + orderStatus + '\'' +
                ", orderId=" + orderId +
                ", buyerId=" + buyerId +
                ", totalAmount=" + totalAmount +
                '}';
    }
}
