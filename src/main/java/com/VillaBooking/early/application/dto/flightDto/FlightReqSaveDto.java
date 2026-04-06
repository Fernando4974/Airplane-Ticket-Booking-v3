package com.VillaBooking.early.application.dto.flightDto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record FlightReqSaveDto(
        String origin,
        String destination,
        LocalDateTime leavedDate,
        LocalDateTime arrivedDate,
        Integer totalSeats,
        BigDecimal price
) {
}
