package com.VillaBooking.early.domain.portOut;

import com.VillaBooking.early.domain.model.ticket.Ticket;

import java.util.Optional;

public interface TicketRepositoryPortOut {
    Ticket save(Ticket ticket);
    Optional<Ticket>findByTicketCode(String ticketCode);
}
