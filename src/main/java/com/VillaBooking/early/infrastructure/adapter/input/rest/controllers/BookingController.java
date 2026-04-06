package com.VillaBooking.early.infrastructure.adapter.input.rest.controllers;

import com.VillaBooking.early.application.dto.bookingDto.BookingReqSaveDto;
import com.VillaBooking.early.application.dto.bookingDto.BookingResDto;
import com.VillaBooking.early.application.portIn.bookingPortIn.CreateBookingPortIn;
import com.VillaBooking.early.application.portIn.bookingPortIn.FindBookingByUserIdPortIn;
import com.VillaBooking.early.domain.model.page.PageResponse;
import com.VillaBooking.early.infrastructure.adapter.input.apiConfig.ApiResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/booking")
@AllArgsConstructor
public class BookingController {

    public final CreateBookingPortIn createBookingPortIn;
    public final FindBookingByUserIdPortIn findBookingByUserIdPortIn;


    @PostMapping("/save")
    public ResponseEntity<ApiResponse<BookingResDto>>
    create(@RequestBody BookingReqSaveDto bookingReqSaveDto){

        BookingResDto resDto = this.createBookingPortIn.execute(bookingReqSaveDto);

        ApiResponse<BookingResDto> response = ApiResponse.<BookingResDto>builder()
                .data(resDto)
                .status(HttpStatus.CREATED.value())
                .message("Booking Created")
                .build();

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<PageResponse<BookingResDto>>>
    create(@PathVariable Long userId){

        PageResponse<BookingResDto> resDto = this.findBookingByUserIdPortIn.execute(userId,0,3);

        ApiResponse<PageResponse<BookingResDto>> response = ApiResponse.<PageResponse<BookingResDto>>builder()
                .data(resDto)
                .status(HttpStatus.OK.value())
                .message("Bookings Found")
                .build();

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
