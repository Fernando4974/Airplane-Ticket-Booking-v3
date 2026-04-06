package com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.mapper;

import com.VillaBooking.early.domain.model.booking.Booking;
import com.VillaBooking.early.domain.model.booking.BookingStatus;
import com.VillaBooking.early.domain.model.ticket.Ticket;
import com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.entities.BookingEntity;
import com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.entities.TicketEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BookingPersistenceMapper {

    public static BookingEntity toEntity(Booking booking) {
        if (booking == null) return null;

        BookingEntity entity = new BookingEntity();
        entity.setId(booking.getId());
        entity.setUserId(booking.getUserId());
        entity.setFlightNumber(booking.getFlightNumber());
        entity.setTicketCount(booking.getTicketCount());
        entity.setBookingDate(booking.getBookingDate());
        entity.setBookingStatus(booking.getBookingStatus());
        entity.setTotalAmount(booking.getTotalAmount());


        if (booking.getTicketList() != null) {
            List<TicketEntity> ticketEntities = booking.getTicketList().stream()
                    .map(ticket -> {
                        TicketEntity tEntity = TicketPersistenceMapper.toEntity(ticket);

                        return tEntity;
                    })
                    .collect(Collectors.toList());
            entity.setTicketList(ticketEntities);
        }

        return entity;
    }

    public static Booking toDomain(BookingEntity entity) {
        if (entity == null) return null;


        List<Ticket> domainTickets = new ArrayList<>();

        if (entity.getTicketList() != null) {
            domainTickets = entity.getTicketList().stream()
                    .map(TicketPersistenceMapper::toDomain)
                    .collect(Collectors.toList());
        }

        return new Booking(
                entity.getId(),
                entity.getUserId(),
                entity.getFlightNumber(),
                entity.getTicketCount(),
                domainTickets,
                entity.getBookingDate(),
                entity.getBookingStatus(),
                entity.getTotalAmount()
        );
    }
}
