package com.VillaBooking.early.application.exception;

public class TicketException extends BusinessException {
    public TicketException(String message) {
        super("Ticket Exception : " + message);
    }
}
