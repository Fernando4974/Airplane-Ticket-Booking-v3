package com.VillaBooking.early.application.dto.bookingDto;

import com.VillaBooking.early.domain.model.booking.BookingStatus;

import java.time.LocalDateTime;

public record BookingReqSaveDto(
        Long userId,
        String flightNumber,
        Integer ticketCount

) {
}
