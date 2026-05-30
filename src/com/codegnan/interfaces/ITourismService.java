package com.codegnan.interfaces;

import com.codegnan.exception.InvalidBookingException;
import com.codegnan.exception.PackageNotAvailableException;
import com.codegnan.exception.InvalidPaymentException;

public interface ITourismService {
    void bookPackage(String packageName, int members, double paymentAmount) throws InvalidBookingException, PackageNotAvailableException, InvalidPaymentException;
    void cancelBooking(int bookingId) throws InvalidBookingException;
    void viewBookings();
    String getUsername();
    String getUserType();
}
