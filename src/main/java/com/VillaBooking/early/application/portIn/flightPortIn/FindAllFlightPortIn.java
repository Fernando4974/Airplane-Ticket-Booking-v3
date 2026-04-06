package com.VillaBooking.early.application.portIn.flightPortIn;

import com.VillaBooking.early.application.dto.flightDto.FlightResDto;
import com.VillaBooking.early.domain.model.page.PageResponse;
import org.springframework.stereotype.Service;

import java.util.List;


public interface FindAllFlightPortIn {
    PageResponse<FlightResDto> execute(int page, int size);
}
