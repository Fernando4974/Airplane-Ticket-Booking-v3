package com.VillaBooking.early.domain.model.flight;

import com.VillaBooking.early.domain.exceptions.FlightExceptions;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;
@Data
@AllArgsConstructor @Getter
public class Flight {
    private Long id;
    private String flightNumber;
    private String origin;
    private String destination;
    private Integer occupiedSeats;
    private Integer totalSeats;
    private BigDecimal price;
    private FlightStatus flightStatus;
    private LocalDateTime arrivedDate;
    private LocalDateTime leavedDate;

    //Create new
    public Flight(

            String origin,
            String destination,
            LocalDateTime leavedDate,
            LocalDateTime arrivedDate,
            Integer totalSeats,
            BigDecimal price

    ) {
        if (totalSeats < 0) {
            throw new FlightExceptions("Total set cant be negative");
        }
        if (arrivedDate.isBefore(leavedDate))
            throw new FlightExceptions("Date Flight error");

        this.origin = origin;
        this.destination = destination;
        this.occupiedSeats = 0;
        this.totalSeats= totalSeats ;
        this.price = price;
        this.flightStatus = FlightStatus.ON_TIME;
        this.arrivedDate = arrivedDate;
        this.leavedDate = leavedDate;

        this.generateFlightNumber();

    }


    public void generateFlightNumber() {
        this.flightNumber = "FLT-" + UUID.randomUUID().toString().toUpperCase().substring(0, 12);
    }
    public void setOccupiedSeats(Integer additionalSeats) {
        int current = (this.occupiedSeats == null) ? 0 : this.occupiedSeats;
        this.occupiedSeats = current + additionalSeats;
    }
    public void setFlightStatus(FlightStatus flightStatus) {
        this.flightStatus = flightStatus;
    }
}
