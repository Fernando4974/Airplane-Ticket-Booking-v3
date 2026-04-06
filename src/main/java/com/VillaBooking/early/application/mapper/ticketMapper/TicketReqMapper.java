package com.VillaBooking.early.application.mapper.ticketMapper;

import com.VillaBooking.early.application.dto.ticketDto.TicketReqSaveDto;
import com.VillaBooking.early.application.exception.TicketException;
import com.VillaBooking.early.domain.model.ticket.Ticket;

public class TicketReqMapper {
    public static Ticket toDomain(TicketReqSaveDto ticketReqSaveDto){
        if (ticketReqSaveDto == null) throw new TicketException("ReqDto Null");
        return new Ticket(
                ticketReqSaveDto.flightNumber()
        );
    }
}
