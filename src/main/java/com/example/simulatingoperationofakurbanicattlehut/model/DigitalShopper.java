package com.example.simulatingoperationofakurbanicattlehut.model;

public class DigitalShopper {
    private String  name, email;
    private int buyerId, phone, password;

    public DigitalShopper(String name, String email, int buyerId, int phone, int password) {
        this.name = name;
        this.email = email;
        this.buyerId = buyerId;
        this.phone = phone;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getBuyerId() {
        return buyerId;
    }

    public int getPhone() {
        return phone;
    }

    public int getPassword() {
        return password;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(int phone) {
        this.phone = phone;
    }

    public void setPassword(int password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "DigitalShopper{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", buyerId=" + buyerId +
                ", phone=" + phone +
                ", password=" + password +
                '}';
    }
}
