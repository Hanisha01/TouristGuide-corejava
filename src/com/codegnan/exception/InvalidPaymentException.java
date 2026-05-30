package com.codegnan.exception;

public class InvalidPaymentException extends Exception {
    public InvalidPaymentException(String errorMsg) {
        super(errorMsg);
    }
}
