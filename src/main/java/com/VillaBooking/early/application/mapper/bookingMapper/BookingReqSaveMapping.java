package com.VillaBooking.early.application.mapper.bookingMapper;

import com.VillaBooking.early.application.dto.bookingDto.BookingReqSaveDto;
import com.VillaBooking.early.domain.model.booking.Booking;

public class BookingReqSaveMapping {
    public static Booking toDomain(BookingReqSaveDto bookingReqSaveDto){
        return new Booking(
                bookingReqSaveDto.userId(),
                bookingReqSaveDto.flightNumber(),
                bookingReqSaveDto.ticketCount()
        );
    }
}
