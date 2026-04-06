package com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres;

import com.VillaBooking.early.domain.model.ticket.Ticket;
import com.VillaBooking.early.domain.portOut.TicketRepositoryPortOut;
import com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.entities.TicketEntity;
import com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.mapper.TicketPersistenceMapper;
import com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.repository.TicketJpaRepository;
import com.VillaBooking.early.infrastructure.exception.TicketException;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Profile("prod")
@Repository
@AllArgsConstructor
public class TicketPersistenceAdapter implements TicketRepositoryPortOut {
    public final TicketJpaRepository jpaRepository;

    @Override
    public Ticket save(Ticket ticket) {

        TicketEntity ticketEntityToSaved = TicketPersistenceMapper.toEntity(ticket);
        TicketEntity ticketEntitySaved = this.jpaRepository.save(ticketEntityToSaved);


        return TicketPersistenceMapper.toDomain(ticketEntitySaved);
    }

    @Override

    public Optional<Ticket> findByTicketCode(String ticketCode) {

        return this.jpaRepository.findTicketEntitiesByTicketCode(ticketCode)
                .map(TicketPersistenceMapper::toDomain);

//        TicketEntity entity = jpaRepository.findTicketEntitiesByTicketCode(ticketCode)
//                .orElseThrow(() -> new TicketException("Not found"));
//        return Optional.of(TicketPersistenceMapper.toDomain(entity));
    }
}
