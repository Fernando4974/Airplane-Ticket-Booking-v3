package com.VillaBooking.early.application.services.bookingServicesImpl;

import com.VillaBooking.early.application.dto.bookingDto.BookingReqSaveDto;
import com.VillaBooking.early.application.dto.bookingDto.BookingResDto;
import com.VillaBooking.early.application.exception.BookingException;
import com.VillaBooking.early.application.mapper.bookingMapper.BookingReqSaveMapping;
import com.VillaBooking.early.application.mapper.bookingMapper.BookingResMapping;
import com.VillaBooking.early.application.portIn.bookingPortIn.CreateBookingPortIn;
import com.VillaBooking.early.domain.model.booking.Booking;
import com.VillaBooking.early.domain.model.flight.Flight;
import com.VillaBooking.early.domain.model.flight.FlightStatus;
import com.VillaBooking.early.domain.portOut.BookingRepositoryPortOut;
import com.VillaBooking.early.domain.portOut.FlightRepositoryPortOut;
import com.VillaBooking.early.domain.portOut.UserRepositoryPortOut;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import  org.slf4j.Logger;
import  org.slf4j.LoggerFactory;
import java.math.BigDecimal;



@Transactional
@AllArgsConstructor
public class CreateBookingServiceImplApp implements CreateBookingPortIn {
    private final static Logger logger = LoggerFactory.getLogger(CreateBookingServiceImplApp.class);
    public final BookingRepositoryPortOut bookingRepositoryPortOut;
    public final FlightRepositoryPortOut flightRepositoryPortOut;
    public  final UserRepositoryPortOut userRepositoryPortOut;

    @Override
    public BookingResDto execute(BookingReqSaveDto bookingReqSaveDto) {
        logger.info("Initializing save booking process...");

        Booking bookingToSave = BookingReqSaveMapping.toDomain(bookingReqSaveDto);


        this.userRepositoryPortOut.findById(bookingToSave.getUserId()).orElseThrow(
                ()-> new BookingException("User Id Not Found")
        );
        Flight flight = this.flightRepositoryPortOut.findByFlightNumber(bookingToSave.getFlightNumber())
                .orElseThrow(()-> new BookingException("Flight Number not Found"));

        if (!FlightStatus.ON_TIME.equals(flight.getFlightStatus())){
            throw new BookingException("Flight Is not available for booking");
        };
        int availableSeats = flight.getTotalSeats() - flight.getOccupiedSeats();
        if (bookingToSave.getTicketCount() > availableSeats){
            throw new BookingException("Not enough available requested seats");
        }

        flight.setOccupiedSeats(flight.getOccupiedSeats() + bookingToSave.getTicketCount());
        this.flightRepositoryPortOut.save(flight);

        BigDecimal total = flight.getPrice()
                .multiply(BigDecimal.valueOf(bookingToSave.getTicketCount()));
        bookingToSave.setTotalAmount(total);

        bookingToSave.generateTickets();

        Booking bookingSaved = this.bookingRepositoryPortOut.save(bookingToSave);


        return BookingResMapping.toResponse(bookingSaved);
    }
}
