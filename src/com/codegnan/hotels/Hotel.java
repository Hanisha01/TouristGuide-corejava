package com.codegnan.hotels;

public class Hotel {
    private String hotelName;
    private String location;
    private int rooms;
    private double roomPrice;

    public Hotel(String hotelName, String location, int rooms, double roomPrice) {
        this.hotelName = hotelName;
        this.location = location;
        this.rooms = rooms;
        this.roomPrice = roomPrice;
    }

    public String getHotelName() {
        return hotelName;
    }

    public void setHotelName(String hotelName) {
        this.hotelName = hotelName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getRooms() {
        return rooms;
    }

    public void setRooms(int rooms) {
        this.rooms = rooms;
    }

    public double getRoomPrice() {
        return roomPrice;
    }

    public void setRoomPrice(double roomPrice) {
        this.roomPrice = roomPrice;
    }
}
