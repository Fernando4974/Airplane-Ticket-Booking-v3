package com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.entities;


import com.VillaBooking.early.domain.model.booking.BookingStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Table(name = "bookings")
@AllArgsConstructor @NoArgsConstructor
public class BookingEntity {
    @Id()
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @NotNull(message = "User Id is required")
    @Column()
    Long userId;
    @NotBlank(message = "Flight is required")
    @Column()
    String flightNumber;
    @NotNull(message = "Amount tickets is required")
    @Column()
    Integer ticketCount;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "booking_id")
    @NotNull(message = "Ticket list cannot be empty")
    List<TicketEntity> ticketList;

    @NotNull(message = "Booking date is required")
    @Column()
    @DateTimeFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    LocalDateTime bookingDate;
    @Column()
    @Enumerated(EnumType.STRING)
    @NotNull(message = "Booking Status is required")
    BookingStatus bookingStatus;
    @Column()
    @NotNull(message = "Total amount is required")
    BigDecimal totalAmount;

}