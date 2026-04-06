package com.VillaBooking.early.application.dto.flightDto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record FlightResDto(
        Long id,
        String flightNumber,
        String origin,
        String destination,
        Integer occupiedSeats,
        Integer totalSeats,
        BigDecimal price,
        String flightStatus,
        LocalDateTime arrivedDate,
        LocalDateTime leavedDate

) {
}
