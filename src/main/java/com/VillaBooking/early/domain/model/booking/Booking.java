package com.VillaBooking.early.domain.model.booking;

import com.VillaBooking.early.domain.exceptions.BookingException;
import com.VillaBooking.early.domain.model.ticket.Ticket;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
public class Booking {
    private Long id;
    private Long userId;
    private String flightNumber;
    private Integer ticketCount;
    private List<Ticket> ticketList = new ArrayList<>();
    private LocalDateTime bookingDate;
    private BookingStatus bookingStatus;
    private BigDecimal totalAmount;

    public Booking(){};
    public Booking(Long userId, String flightNumber, Integer ticketCount ){

        if (userId <= 0 || flightNumber.isEmpty()) throw new BookingException("User and Flight are required");
        if (ticketCount <= 0 ) throw new BookingException("Ticket Count Fail");
        this.userId = userId;
        this.flightNumber = flightNumber;
        this.ticketCount = ticketCount;
        this.bookingDate = LocalDateTime.now();
        this.bookingStatus = BookingStatus.PENDING;
    }

    public Booking(Long id, Long userId, String flightNumber, Integer ticketCount, List<Ticket> ticketList, LocalDateTime bookingDate, BookingStatus bookingStatus, BigDecimal totalAmount) {
        this.id = id;
        this.userId = userId;
        this.flightNumber = flightNumber;
        this.ticketCount = ticketCount;
        this.ticketList = ticketList;
        this.bookingDate = bookingDate;
        this.bookingStatus = bookingStatus;
       this.totalAmount = totalAmount;
    }
    public void generateTickets() {
        if (this.ticketCount == null || this.ticketCount <= 0) return;

        for (int i = 0; i < this.ticketCount; i++) {

            this.ticketList.add(new Ticket(this.flightNumber));
        }
    }
}
