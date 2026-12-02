package com.example.simulatingoperationofakurbanicattlehut.model;

import java.time.LocalDate;

public class Booking {
    private String  visitTimeSlot, bookingStatus,bookingId, buyerId, cattleId;

    private LocalDate visitDate;

    public Booking(String visitTimeSlot, String bookingStatus, String bookingId, String buyerId, String cattleId, String visitDate) {
        this.visitTimeSlot = visitTimeSlot;
        this.bookingStatus = bookingStatus;
        this.bookingId = bookingId;
        this.buyerId = buyerId;
        this.cattleId = cattleId;
        this.visitDate = visitDate;
    }

    public Booking(String bId, String text, String cattleId, String string, String value, String reserved) {
    }

    public Booking(String bId, String text, String s, String string, String value, String reserved) {

    }

    public String getVisitTimeSlot() {
        return visitTimeSlot;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getBuyerId() {
        return buyerId;
    }

    public String getCattleId() {
        return cattleId;
    }

    public LocalDate getVisitDate() {
        return visitDate;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "visitTimeSlot='" + visitTimeSlot + '\'' +
                ", bookingStatus='" + bookingStatus + '\'' +
                ", bookingId=" + bookingId +
                ", buyerId=" + buyerId +
                ", cattleId=" + cattleId +
                ", visitDate=" + visitDate +
                '}';
    }
}
