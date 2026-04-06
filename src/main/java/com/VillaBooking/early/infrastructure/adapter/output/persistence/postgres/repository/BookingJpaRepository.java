package com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.repository;

import com.VillaBooking.early.domain.model.page.PageResponse;
import com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.entities.BookingEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BookingJpaRepository extends JpaRepository<BookingEntity, Long> {
    Page<BookingEntity> findBookingEntitiesByUserId(Long userId, Pageable pageable);

}
