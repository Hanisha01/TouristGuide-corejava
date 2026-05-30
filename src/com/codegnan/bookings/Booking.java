package com.codegnan.bookings;

public class Booking {
    private int bookingId;
    private String touristName;
    private String placeName;
    private int members;
    private double totalAmount;

    public Booking(int bookingId, String touristName, String placeName, int members, double totalAmount) {
        this.bookingId = bookingId;
        this.touristName = touristName;
        this.placeName = placeName;
        this.members = members;
        this.totalAmount = totalAmount;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public String getTouristName() {
        return touristName;
    }

    public void setTouristName(String touristName) {
        this.touristName = touristName;
    }

    public String getPlaceName() {
        return placeName;
    }

    public void setPlaceName(String placeName) {
        this.placeName = placeName;
    }

    public int getMembers() {
        return members;
    }

    public void setMembers(int members) {
        this.members = members;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
