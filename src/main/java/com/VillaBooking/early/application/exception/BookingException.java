package com.VillaBooking.early.application.exception;

public class BookingException extends BusinessException {
    public BookingException(String message) {
        super("Booking Exception: "+message);
    }
}
