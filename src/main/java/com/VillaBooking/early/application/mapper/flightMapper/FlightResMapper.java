package com.VillaBooking.early.application.mapper.flightMapper;

import com.VillaBooking.early.application.dto.flightDto.FlightResDto;
import com.VillaBooking.early.domain.model.flight.Flight;

public class FlightResMapper {
    public static FlightResDto toResponse(Flight flight){
        return new FlightResDto(
                flight.getId(),
                flight.getFlightNumber(),
                flight.getOrigin(),
                flight.getDestination(),
                flight.getOccupiedSeats(),
                flight.getTotalSeats(),
                flight.getPrice(),
                flight.getFlightStatus().getDescription(),
                flight.getArrivedDate(),
                flight.getLeavedDate()
        );
    }
}
