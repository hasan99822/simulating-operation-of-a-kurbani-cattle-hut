package com.example.simulatingoperationofakurbanicattlehut.model;

import java.time.LocalDateTime;

public class Payment {
    private String  paymentMethod, accountReference, status;
    private int paymentId, orderId;

    private double amount;


    private LocalDateTime timestamp;

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getAccountReference() {
        return accountReference;
    }

    public String getStatus() {
        return status;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public int getOrderId() {
        return orderId;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public Payment(String paymentMethod, String accountReference, String status, int paymentId, int orderId, double amount, LocalDateTime timestamp) {
        this.paymentMethod = paymentMethod;
        this.accountReference = accountReference;
        this.status = status;
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.amount = amount;
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return "Payment{" +
                "paymentMethod='" + paymentMethod + '\'' +
                ", accountReference='" + accountReference + '\'' +
                ", status='" + status + '\'' +
                ", paymentId=" + paymentId +
                ", orderId=" + orderId +
                ", amount=" + amount +
                ", timestamp=" + timestamp +
                '}';
    }
}
