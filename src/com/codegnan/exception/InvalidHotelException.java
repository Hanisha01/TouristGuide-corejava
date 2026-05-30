package com.codegnan.exception;

public class InvalidHotelException extends Exception {
    public InvalidHotelException(String errorMsg) {
        super(errorMsg);
    }
}
