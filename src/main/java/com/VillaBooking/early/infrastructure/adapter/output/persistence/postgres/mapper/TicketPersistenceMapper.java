package com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.mapper;

import com.VillaBooking.early.application.dto.ticketDto.TicketResDto;
import com.VillaBooking.early.domain.model.ticket.Ticket;
import com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.entities.TicketEntity;
import com.VillaBooking.early.infrastructure.exception.TicketException;

public class TicketPersistenceMapper {
    public static TicketEntity toEntity(Ticket ticket){
        if (ticket == null) throw new TicketException("Model Null");

        return new TicketEntity(
                ticket.getId(),
                ticket.getTicketCode(),
                ticket.getFlightNumber(),
                ticket.getCreatedDate()
        );
    }
    public static Ticket toDomain(TicketEntity ticketEntity){
        if (ticketEntity == null) throw new TicketException("Entity Null");

        return new Ticket(
                ticketEntity.getId(),
                ticketEntity.getTicketCode(),
                ticketEntity.getFlightNumber(),
                ticketEntity.getCreatedDate()
        );
    }
}
