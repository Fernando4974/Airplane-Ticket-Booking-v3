package com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.repository;

import com.VillaBooking.early.application.dto.flightDto.FlightReqFlightNumber;
import com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.entities.FlightEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FlightJpaRepository extends JpaRepository<FlightEntity, Long> {



    Optional<FlightEntity>findFlightByFlightNumber(String flightNumber);
}
