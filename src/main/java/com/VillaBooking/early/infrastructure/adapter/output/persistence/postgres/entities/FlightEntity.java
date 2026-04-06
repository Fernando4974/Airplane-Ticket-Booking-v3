package com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.entities;

import com.VillaBooking.early.domain.model.flight.FlightStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "flights")
@AllArgsConstructor @NoArgsConstructor
public class FlightEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String flightNumber;

    @Column(nullable = false)
    @NotBlank(message = "Origin is required")
    private String origin;

    @Column(nullable = false, length = 30)
    @NotBlank(message = "Destination is required")
    private String destination;

    @NotNull(message = "Occupied seats is required")
    @Min(0)
    @Column(nullable = false)
    private Integer occupiedSeats;

    @NotNull(message = "Total seats is required")
    @Min(0)
    @Column(nullable = false)
    private Integer totalSeats;

    @Min(0)
    @Column(nullable = false, precision = 12, scale = 2)
    @NotNull(message = "Price is required")
    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @NotNull(message = "Flight status is required")
    private FlightStatus flightStatus;


    @NotNull(message = "Arrive time is required")
    @Column(nullable = false)
    private LocalDateTime arrivedDate;

    @NotNull(message = "Leave time is required")
    @Column(nullable = false)
    private LocalDateTime leavedDate;



}
