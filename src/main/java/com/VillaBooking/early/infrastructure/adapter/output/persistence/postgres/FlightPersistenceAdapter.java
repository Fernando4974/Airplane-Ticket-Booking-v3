package com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres;

import com.VillaBooking.early.domain.model.flight.Flight;
import com.VillaBooking.early.domain.model.page.PageResponse;
import com.VillaBooking.early.domain.portOut.FlightRepositoryPortOut;
import com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.entities.FlightEntity;
import com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.mapper.FlightPersistenceMapper;
import com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.repository.FlightJpaRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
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
public class FlightPersistenceAdapter implements FlightRepositoryPortOut {
public final FlightJpaRepository flightJpaRepository;
    @Override
    public Flight save(Flight flight) {

        FlightEntity flightPersistenceMapper = FlightPersistenceMapper.toEntity(flight);
        FlightEntity flightEntitySaved = this.flightJpaRepository.save(flightPersistenceMapper);
        return FlightPersistenceMapper.toDomain(flightEntitySaved);
    }

    @Override
    public Optional<Flight> findByFlightNumber(String flightNumber) {

            return this.flightJpaRepository.findFlightByFlightNumber(flightNumber)
                    .map(FlightPersistenceMapper::toDomain);
        }

    @Override
    public PageResponse<Flight> findAll(int page , int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<FlightEntity> flightEntityPage = flightJpaRepository.findAll(pageable);

        List<Flight> flights = flightEntityPage.getContent()
                .stream()
                .map(FlightPersistenceMapper::toDomain)
                .toList();
        return new PageResponse<>(
                flights,
                flightEntityPage.getNumber(),
                flightEntityPage.getSize(),
                flightEntityPage.getTotalElements(),
                flightEntityPage.getTotalPages(),
                flightEntityPage.isLast()
        );
    }

}
