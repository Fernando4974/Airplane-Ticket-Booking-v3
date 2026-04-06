package com.VillaBooking.early.application.dto.ticketDto;

import java.time.LocalDateTime;

public record TicketResDto(
        Long id,
        String ticketCode,
        String flightNumber,
        LocalDateTime createdDate
) {
}
