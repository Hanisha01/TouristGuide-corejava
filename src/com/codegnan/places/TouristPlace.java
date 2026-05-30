package com.codegnan.places;

public class TouristPlace {
    private String placeName;
    private String location;
    private double packagePrice;
    private int availableSeats;

    public TouristPlace(String placeName, String location, double packagePrice, int availableSeats) {
        this.placeName = placeName;
        this.location = location;
        this.packagePrice = packagePrice;
        this.availableSeats = availableSeats;
    }

    public String getPlaceName() {
        return placeName;
    }

    public void setPlaceName(String placeName) {
        this.placeName = placeName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getPackagePrice() {
        return packagePrice;
    }

    public void setPackagePrice(double packagePrice) {
        this.packagePrice = packagePrice;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }
}
