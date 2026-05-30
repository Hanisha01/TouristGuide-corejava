package com.codegnan.tourists;

import com.codegnan.interfaces.ITourismService;
import com.codegnan.exception.InvalidBookingException;
import com.codegnan.exception.PackageNotAvailableException;
import com.codegnan.exception.InvalidPaymentException;
import com.codegnan.bookings.Booking;
import com.codegnan.places.TouristPlace;
import com.codegnan.packages.PackageDetails;
import com.codegnan.payments.Payment;
import com.codegnan.operations.TourismOperations;
import java.util.ArrayList;

public class TouristUser implements ITourismService {
    private String username;
    private int pinNumber;
    private final String type = "tourist";
    private ArrayList<Booking> myBookings;

    public TouristUser(String username, int pinNumber) {
        this.username = username;
        this.pinNumber = pinNumber;
        this.myBookings = new ArrayList<>();
    }

    @Override
    public void bookPackage(String packageName, int members, double paymentAmount) throws InvalidBookingException, PackageNotAvailableException, InvalidPaymentException {
        if (!TourismOperations.packages.containsKey(packageName)) {
            throw new PackageNotAvailableException("Package " + packageName + " is not available.");
        }
        PackageDetails pkg = TourismOperations.packages.get(packageName);
        double totalCost = pkg.getPrice() * members;
        if (paymentAmount < totalCost) {
            throw new InvalidPaymentException("Payment failed. Insufficient amount. Required: " + totalCost);
        }
        TouristPlace place = null;
        for (TouristPlace p : TourismOperations.places.values()) {
            if (p.getPlaceName().equalsIgnoreCase(packageName) || packageName.toLowerCase().contains(p.getPlaceName().toLowerCase()) || p.getPlaceName().toLowerCase().contains(packageName.toLowerCase())) {
                place = p;
                break;
            }
        }
        if (place == null && !TourismOperations.places.isEmpty()) {
            place = TourismOperations.places.values().iterator().next();
        }
        if (place != null) {
            if (place.getAvailableSeats() < members) {
                throw new InvalidBookingException("Booking failed. Not enough available seats. Available: " + place.getAvailableSeats());
            }
            place.setAvailableSeats(place.getAvailableSeats() - members);
        }
        int bookingId = TourismOperations.bookingIdCounter++;
        Booking newBooking = new Booking(bookingId, username, place != null ? place.getPlaceName() : packageName, members, totalCost);
        TourismOperations.bookings.put(bookingId, newBooking);
        myBookings.add(newBooking);
        
        int paymentId = TourismOperations.paymentIdCounter++;
        Payment payment = new Payment(paymentId, username, paymentAmount, "SUCCESS");
        TourismOperations.payments.add(payment);
        
        TourismOperations.activities.add("Tourist '" + username + "' booked package '" + packageName + "' (Booking ID: " + bookingId + ") for " + members + " members.");
        
        System.out.println("Booking successful! Booking ID: " + bookingId + ", Total Cost: " + totalCost);
    }

    @Override
    public void cancelBooking(int bookingId) throws InvalidBookingException {
        Booking target = null;
        for (Booking b : myBookings) {
            if (b.getBookingId() == bookingId) {
                target = b;
                break;
            }
        }
        if (target == null) {
            throw new InvalidBookingException("Booking ID " + bookingId + " not found under your account.");
        }
        myBookings.remove(target);
        TourismOperations.bookings.remove(bookingId);
        TouristPlace place = null;
        for (TouristPlace p : TourismOperations.places.values()) {
            if (p.getPlaceName().equalsIgnoreCase(target.getPlaceName())) {
                place = p;
                break;
            }
        }
        if (place != null) {
            place.setAvailableSeats(place.getAvailableSeats() + target.getMembers());
        }
        TourismOperations.activities.add("Tourist '" + username + "' cancelled Booking ID: " + bookingId);
        System.out.println("Booking ID " + bookingId + " has been successfully cancelled.");
    }

    @Override
    public void viewBookings() {
        if (myBookings.isEmpty()) {
            System.out.println("You have no active bookings.");
            return;
        }
        System.out.println("================ Active Bookings for " + username + " ================");
        for (Booking b : myBookings) {
            System.out.println("Booking ID: " + b.getBookingId() + " | Place: " + b.getPlaceName() + " | Members: " + b.getMembers() + " | Total Amount: " + b.getTotalAmount());
        }
        System.out.println("========================================================");
    }

    public void viewPlaces() {
        if (TourismOperations.places.isEmpty()) {
            System.out.println("No places available to show.");
            return;
        }
        System.out.println("================ Available Places ================");
        for (TouristPlace p : TourismOperations.places.values()) {
            System.out.println("Place: " + p.getPlaceName() + " | Location: " + p.getLocation() + " | Price per member: " + p.getPackagePrice() + " | Available Seats: " + p.getAvailableSeats());
        }
        System.out.println("==================================================");
    }

    public void giveFeedback(String feedback) {
        TourismOperations.activities.add("Feedback from tourist '" + username + "': " + feedback);
        System.out.println("Thank you for your feedback!");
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
