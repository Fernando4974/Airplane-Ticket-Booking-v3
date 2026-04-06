package com.VillaBooking.early.application.mapper.ticketMapper;

import com.VillaBooking.early.application.dto.ticketDto.TicketResDto;
import com.VillaBooking.early.application.exception.TicketException;
import com.VillaBooking.early.domain.model.ticket.Ticket;

public class TicketResMapper {
    public static TicketResDto toresponse(Ticket ticket){
        if (ticket == null) throw  new TicketException("Model Null");
        return  new TicketResDto(
                ticket.getId(),
                ticket.getTicketCode(),
                ticket.getFlightNumber(),
                ticket.getCreatedDate()
        );
    }
}
