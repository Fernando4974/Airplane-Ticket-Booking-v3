package com.VillaBooking.early.application.services.flightServicesImpl;

import com.VillaBooking.early.application.dto.flightDto.FlightReqSaveDto;
import com.VillaBooking.early.application.dto.flightDto.FlightResDto;
import com.VillaBooking.early.application.mapper.flightMapper.FlightReqMapper;
import com.VillaBooking.early.application.mapper.flightMapper.FlightResMapper;
import com.VillaBooking.early.application.portIn.flightPortIn.CreateFlightPortIn;
import com.VillaBooking.early.domain.exceptions.FlightExceptions;
import com.VillaBooking.early.domain.model.flight.Flight;
import com.VillaBooking.early.domain.portOut.FlightRepositoryPortOut;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Primary
@Service
@RequiredArgsConstructor
public class CreateFlightServiceImplAppV2 implements CreateFlightPortIn {
    private final FlightRepositoryPortOut flightRepositoryPortOut;
    @Override
    public FlightResDto execute(FlightReqSaveDto flightReqSaveDto) {
        if (flightReqSaveDto== null) throw new FlightExceptions("Request Null");

        Flight flight = FlightReqMapper.toDomain(flightReqSaveDto);
        flight.setFlightNumber(flight.getFlightNumber() + " -- PFT --");
        flight.setPrice(BigDecimal.ZERO);
        Flight flightSaved = this.flightRepositoryPortOut.save(flight);

        return FlightResMapper.toResponse(flightSaved);
    }
}
