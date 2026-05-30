package com.codegnan.exception;

public class InvalidBookingException extends Exception {
public InvalidBookingException(String errorMsg) {
	super(errorMsg);
}
}
