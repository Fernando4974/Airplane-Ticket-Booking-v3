package com.VillaBooking.early.infrastructure.exception;

public class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super("INFRASTRUCTURE / "+message);
    }
}
