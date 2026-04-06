package com.VillaBooking.early.infrastructure.adapter.output.persistence.mysql;

import com.VillaBooking.early.domain.model.booking.Booking;
import com.VillaBooking.early.domain.model.page.PageResponse;
import com.VillaBooking.early.domain.portOut.BookingRepositoryPortOut;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Profile("dev")
@Component
public class BookingPersistenceDev implements BookingRepositoryPortOut {
    @Override
    public Booking save(Booking booking) {

        return null;
    }

    @Override
    public PageResponse<Booking> findAll(int page, int size) {
        return null;
    }

    @Override
    public Optional<Booking> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public PageResponse<Booking> findByUserId(Long userId, int page, int size) {
        return null;
    }
}
