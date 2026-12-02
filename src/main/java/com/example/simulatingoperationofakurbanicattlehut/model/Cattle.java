package com.example.simulatingoperationofakurbanicattlehut.model;

public class Cattle {
    private String  breed, healthStatus, availabilityStatus;


    private int cattleId,ageMonths;


    private double weightKg, price;

    public Cattle(String breed, String healthStatus, String availabilityStatus, int cattleId, int ageMonths, double weightKg, double price) {
        this.breed = breed;
        this.healthStatus = healthStatus;
        this.availabilityStatus = availabilityStatus;
        this.cattleId = cattleId;
        this.ageMonths = ageMonths;
        this.weightKg = weightKg;
        this.price = price;
    }

    public String getBreed() {
        return breed;
    }

    public String getHealthStatus() {
        return healthStatus;
    }

    public String getAvailabilityStatus() {
        return availabilityStatus;
    }

    public int getCattleId() {
        return cattleId;
    }
    public void setAvailabilityStatus(String availabilityStatus) {

        this.availabilityStatus = availabilityStatus;

    }
    public int getAgeMonths() {
        return ageMonths;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public double getPrice() {
        return price;
    }

    public void setWeightKg(double weightKg) {
        this.weightKg = weightKg;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Cattle{" +
                "breed='" + breed + '\'' +
                ", healthStatus='" + healthStatus + '\'' +
                ", availabilityStatus='" + availabilityStatus + '\'' +
                ", cattleId=" + cattleId +
                ", ageMonths=" + ageMonths +
                ", weightKg=" + weightKg +
                ", price=" + price +
                '}';
    }
}
