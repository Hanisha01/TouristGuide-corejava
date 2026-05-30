package com.codegnan.exception;

public class InvalidUserException extends Exception {
    public InvalidUserException(String errorMsg) {
        super(errorMsg);
    }
}
