package com.VillaBooking.early.domain.exceptions;

public class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super("DOMAIN / "+message);
    }
}
