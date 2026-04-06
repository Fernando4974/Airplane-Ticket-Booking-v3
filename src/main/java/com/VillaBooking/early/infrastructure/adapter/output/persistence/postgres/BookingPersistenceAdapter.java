package com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres;

import com.VillaBooking.early.domain.model.booking.Booking;
import com.VillaBooking.early.domain.model.page.PageResponse;
import com.VillaBooking.early.domain.portOut.BookingRepositoryPortOut;
import com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.entities.BookingEntity;
import com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.mapper.BookingPersistenceMapper;
import com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.repository.BookingJpaRepository;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Profile("prod")
@Repository
@AllArgsConstructor
public class BookingPersistenceAdapter implements BookingRepositoryPortOut {
    public final BookingJpaRepository bookingJpaRepository;
    @Override
    public Booking save(Booking booking) {
        BookingEntity bookingToSave = BookingPersistenceMapper.toEntity(booking);
        BookingEntity bookingSaved = this.bookingJpaRepository.save(bookingToSave);

        return BookingPersistenceMapper.toDomain(bookingSaved);
    }

    @Override
    public PageResponse<Booking> findAll(int page, int size) {
        return null;
    }

    @Override
    public  Optional<Booking> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public  PageResponse<Booking> findByUserId(Long userId, int page, int size) {
        int fixedSize = 3;
        Pageable pageable  = PageRequest.of(page, fixedSize);

        Page<BookingEntity> bookingPage = this.bookingJpaRepository
                .findBookingEntitiesByUserId(userId, pageable);

        List<Booking> bookingList = bookingPage.getContent().stream()
                .map(BookingPersistenceMapper::toDomain)
                .toList();

        return new PageResponse<>(
                bookingList,
                bookingPage.getNumber(),
                bookingPage.getSize(),
                bookingPage.getTotalElements(),
                bookingPage.getTotalPages(),
                bookingPage.isLast()
        );
    }


}
