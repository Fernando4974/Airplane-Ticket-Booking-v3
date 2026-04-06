package com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.repository;

import com.VillaBooking.early.domain.portOut.TicketRepositoryPortOut;
import com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.entities.TicketEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TicketJpaRepository extends JpaRepository<TicketEntity, Long> {
    Optional<TicketEntity> findTicketEntitiesByTicketCode(String ticketCode);
}
