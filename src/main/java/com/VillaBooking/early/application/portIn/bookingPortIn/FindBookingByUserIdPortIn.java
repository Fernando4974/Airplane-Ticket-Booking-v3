package com.VillaBooking.early.application.portIn.bookingPortIn;

import com.VillaBooking.early.application.dto.bookingDto.BookingResDto;
import com.VillaBooking.early.domain.model.page.PageResponse;

import java.util.List;

public interface FindBookingByUserIdPortIn {
    PageResponse<BookingResDto> execute(Long userId, int page, int size);
}
