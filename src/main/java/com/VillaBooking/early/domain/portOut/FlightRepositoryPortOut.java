package com.VillaBooking.early.domain.portOut;

import com.VillaBooking.early.domain.model.flight.Flight;
import com.VillaBooking.early.domain.model.page.PageResponse;

import java.util.Optional;

public interface FlightRepositoryPortOut {
    Flight save(Flight flight);
    Optional<Flight> findByFlightNumber(String flightNumber);
    PageResponse<Flight> findAll(int page, int size);

}
