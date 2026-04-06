package com.VillaBooking.early.domain.model.ticket;

import com.VillaBooking.early.domain.model.flight.Flight;
import lombok.Data;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class Ticket {
    private Long id;
    private String ticketCode;
    private String flightNumber;
    private final LocalDateTime createdDate;


    public void generateTicketCode() {
        this.ticketCode = "TKT-" + UUID.randomUUID().toString().toUpperCase().substring(0, 8);
    }
    //to create
    public Ticket(String flightNumber){

        this.flightNumber=flightNumber;
        this.createdDate= LocalDateTime.now();

        this.generateTicketCode();
    }
    //to response from persistence
    public Ticket(Long id, String ticketCode, String flightNumber, LocalDateTime createdDate){
        this.id= id;
        this.ticketCode = ticketCode;
        this.flightNumber = flightNumber;
        this.createdDate =  createdDate;
    }
}
