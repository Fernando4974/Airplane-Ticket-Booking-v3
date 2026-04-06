package com.VillaBooking.early.infrastructure.exception;

public class TicketException extends RuntimeException {
    public TicketException(String message) {
        super("Ticket Exception : " + message);
    }
}
