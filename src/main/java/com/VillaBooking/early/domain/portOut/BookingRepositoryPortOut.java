package com.VillaBooking.early.domain.portOut;

import com.VillaBooking.early.domain.model.booking.Booking;
import com.VillaBooking.early.domain.model.page.PageResponse;

import java.util.Optional;

public interface BookingRepositoryPortOut {
    Booking save(Booking booking);
    PageResponse<Booking> findAll(int page, int size);
    Optional<Booking> findById(Long id);
    PageResponse<Booking> findByUserId(Long userId, int page, int size);
}
