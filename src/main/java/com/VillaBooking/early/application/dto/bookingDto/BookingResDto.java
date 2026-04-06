package com.VillaBooking.early.application.dto.bookingDto;

import com.VillaBooking.early.domain.model.booking.BookingStatus;
import com.VillaBooking.early.domain.model.ticket.Ticket;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record BookingResDto(
        Long id,
        Long userId,
        String flightNumber,
        Integer ticketCount,
        List<Ticket> ticketList,
        LocalDateTime bookingDate,
        BookingStatus bookingStatus,
        BigDecimal totalAmount
) {
}
