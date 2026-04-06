package com.VillaBooking.early.application.mapper.flightMapper;

import com.VillaBooking.early.application.dto.flightDto.FlightReqSaveDto;
import com.VillaBooking.early.domain.exceptions.FlightExceptions;
import com.VillaBooking.early.domain.model.flight.Flight;

public class FlightReqMapper {
   public static Flight toDomain(FlightReqSaveDto flightReqSaveDto){
        if (flightReqSaveDto  == null) throw new FlightExceptions("Request Null");
        return new Flight(
                flightReqSaveDto.origin(),
                flightReqSaveDto.destination(),
                flightReqSaveDto.leavedDate(),
                flightReqSaveDto.arrivedDate(),
                flightReqSaveDto.totalSeats(),
                flightReqSaveDto.price()
        );
    }
}
