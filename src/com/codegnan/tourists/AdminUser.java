package com.codegnan.tourists;

import com.codegnan.interfaces.ITourismService;
import com.codegnan.exception.InvalidBookingException;
import com.codegnan.places.TouristPlace;
import com.codegnan.guides.Guide;
import com.codegnan.bookings.Booking;
import com.codegnan.operations.TourismOperations;

public class AdminUser implements ITourismService {
    private String username;
    private int pinNumber;
    private final String type = "admin";

    public AdminUser(String username, int pinNumber) {
        this.username = username;
        this.pinNumber = pinNumber;
    }

    @Override
    public void bookPackage(String packageName, int members, double paymentAmount) throws InvalidBookingException {
        throw new InvalidBookingException("Admin users are not allowed to book packages.");
    }

    @Override
    public void cancelBooking(int bookingId) throws InvalidBookingException {
        throw new InvalidBookingException("Admin users are not allowed to cancel bookings.");
    }

    @Override
    public void viewBookings() {
        if (TourismOperations.bookings.isEmpty()) {
            System.out.println("There are no bookings in the system.");
            return;
        }
        System.out.println("================ System Wide Bookings ================");
        for (Booking b : TourismOperations.bookings.values()) {
            System.out.println("Booking ID: " + b.getBookingId() + " | Tourist: " + b.getTouristName() + " | Place: " + b.getPlaceName() + " | Members: " + b.getMembers() + " | Amount: " + b.getTotalAmount());
        }
        System.out.println("======================================================");
    }

    public void addPlaces(TouristPlace place) {
        TourismOperations.places.put(place.getPlaceName(), place);
        TourismOperations.activities.add("Admin '" + username + "' added place: " + place.getPlaceName());
        System.out.println("Place '" + place.getPlaceName() + "' added successfully.");
    }

    public void removePlaces(String placeName) throws InvalidBookingException {
        if (!TourismOperations.places.containsKey(placeName)) {
            throw new InvalidBookingException("Place '" + placeName + "' does not exist in the system.");
        }
        TourismOperations.places.remove(placeName);
        TourismOperations.activities.add("Admin '" + username + "' removed place: " + placeName);
        System.out.println("Place '" + placeName + "' removed successfully.");
    }

    public void addGuides(Guide guide) {
        TourismOperations.guides.put(guide.getGuideId(), guide);
        TourismOperations.activities.add("Admin '" + username + "' added guide: " + guide.getGuideName() + " (ID: " + guide.getGuideId() + ")");
        System.out.println("Guide '" + guide.getGuideName() + "' added successfully.");
    }

    public void viewActivities() {
        if (TourismOperations.activities.isEmpty()) {
            System.out.println("No activities logged yet.");
            return;
        }
        System.out.println("================ System Activities ==================");
        for (String act : TourismOperations.activities) {
            System.out.println(act);
        }
        System.out.println("=====================================================");
    }

    @Override
    public String getUsername() {
        return username;
    }

    public int getPinNumber() {
        return pinNumber;
    }

    @Override
    public String getUserType() {
        return type;
    }
}
