package com.VillaBooking.early.application.portIn.flightPortIn;

import com.VillaBooking.early.application.dto.flightDto.FlightReqFlightNumber;
import com.VillaBooking.early.application.dto.flightDto.FlightResDto;

public interface FindFlightByFlightNumberPortIn {
    FlightResDto execute(String flightNumber);
}
