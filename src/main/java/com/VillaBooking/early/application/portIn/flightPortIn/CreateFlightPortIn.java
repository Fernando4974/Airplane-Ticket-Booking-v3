package com.VillaBooking.early.application.portIn.flightPortIn;

import com.VillaBooking.early.application.dto.flightDto.FlightReqSaveDto;
import com.VillaBooking.early.application.dto.flightDto.FlightResDto;

public interface CreateFlightPortIn {
    FlightResDto  execute(FlightReqSaveDto flightReqSaveDto);
}
