package com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.mapper;

import com.VillaBooking.early.application.dto.flightDto.FlightResDto;
import com.VillaBooking.early.domain.model.flight.Flight;
import com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.entities.FlightEntity;

public class FlightPersistenceMapper {
    public static FlightEntity toEntity(Flight flight) {
        return new FlightEntity(
                flight.getId(),
                flight.getFlightNumber(),
                flight.getOrigin(),
                flight.getDestination(),
                flight.getOccupiedSeats(),
                flight.getTotalSeats(),
                flight.getPrice(),
                flight.getFlightStatus(),
                flight.getArrivedDate(),
                flight.getLeavedDate()
        );
    }
    public static Flight toDomain(FlightEntity flightEntity){
        return new Flight(
                flightEntity.getId(),
                flightEntity.getFlightNumber(),
                flightEntity.getOrigin(),
                flightEntity.getDestination(),
                flightEntity.getOccupiedSeats(),
                flightEntity.getTotalSeats(),
                flightEntity.getPrice(),
                flightEntity.getFlightStatus(),
                flightEntity.getArrivedDate(),
                flightEntity.getLeavedDate()
        );
    }
}
