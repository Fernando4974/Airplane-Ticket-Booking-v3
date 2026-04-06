package com.VillaBooking.early.application.portIn.bookingPortIn;

import com.VillaBooking.early.application.dto.bookingDto.BookingReqSaveDto;
import com.VillaBooking.early.application.dto.bookingDto.BookingResDto;

public interface CreateBookingPortIn {
    BookingResDto execute(BookingReqSaveDto bookingReqSaveDto);
}
