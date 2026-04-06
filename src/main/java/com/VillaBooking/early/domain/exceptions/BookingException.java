package com.VillaBooking.early.domain.exceptions;

import com.VillaBooking.early.application.exception.BusinessException;

public class BookingException extends BusinessException {
    public BookingException(String message) {
        super("Booking Exception :"+message);
    }
}
