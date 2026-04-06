package com.VillaBooking.early.domain.exceptions;

import com.VillaBooking.early.application.exception.BusinessException;

public class FlightExceptions extends BusinessException {
    public FlightExceptions(String message) {
        super("Flight Exception: "+message);
    }
}
