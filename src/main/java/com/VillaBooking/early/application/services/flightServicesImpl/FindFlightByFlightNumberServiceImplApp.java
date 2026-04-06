package com.VillaBooking.early.application.services.flightServicesImpl;

import com.VillaBooking.early.application.dto.flightDto.FlightResDto;
import com.VillaBooking.early.application.mapper.flightMapper.FlightResMapper;
import com.VillaBooking.early.application.portIn.flightPortIn.FindFlightByFlightNumberPortIn;
import com.VillaBooking.early.domain.exceptions.FlightExceptions;
import com.VillaBooking.early.domain.model.flight.Flight;
import com.VillaBooking.early.domain.portOut.FlightRepositoryPortOut;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindFlightByFlightNumberServiceImplApp implements FindFlightByFlightNumberPortIn {
    private final FlightRepositoryPortOut flightRepositoryPortOut;
    @Override
    public FlightResDto execute(String flightNumber) {
        if (flightNumber == null || flightNumber.isEmpty())
            throw new FlightExceptions("Flight Number NULL");

       System.out.println(flightNumber);

        Flight flight = this
                .flightRepositoryPortOut.findByFlightNumber(flightNumber)
                .orElseThrow(()-> new FlightExceptions("Flight not found"));

        return FlightResMapper.toResponse(flight);
    }
}
