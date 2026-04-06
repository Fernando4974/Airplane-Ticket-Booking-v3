package com.VillaBooking.early.application.exception;

public class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super("APPLICATION - "+message);
    }
}
