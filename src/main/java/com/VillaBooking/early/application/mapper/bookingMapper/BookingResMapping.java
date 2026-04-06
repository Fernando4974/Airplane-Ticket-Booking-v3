package com.VillaBooking.early.application.mapper.bookingMapper;

import com.VillaBooking.early.application.dto.bookingDto.BookingResDto;
import com.VillaBooking.early.domain.model.booking.Booking;

public class BookingResMapping {

    public static BookingResDto toResponse(Booking booking){
        return new BookingResDto(
                booking.getId(),
                booking.getUserId(),
                booking.getFlightNumber(),
                booking.getTicketCount(),
                booking.getTicketList(),
                booking.getBookingDate(),
                booking.getBookingStatus(),
                booking.getTotalAmount()
        );
    }
}
