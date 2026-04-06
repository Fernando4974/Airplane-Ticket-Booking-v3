package com.VillaBooking.early.infrastructure.adapter.input.rest.controllers;

import com.VillaBooking.early.application.dto.flightDto.FlightReqSaveDto;
import com.VillaBooking.early.application.dto.flightDto.FlightResDto;
import com.VillaBooking.early.application.portIn.flightPortIn.CreateFlightPortIn;
import com.VillaBooking.early.application.portIn.flightPortIn.FindAllFlightPortIn;
import com.VillaBooking.early.application.portIn.flightPortIn.FindFlightByFlightNumberPortIn;
import com.VillaBooking.early.domain.model.page.PageResponse;
import com.VillaBooking.early.infrastructure.adapter.input.apiConfig.ApiResponse;
import com.VillaBooking.early.infrastructure.adapter.input.rest.controllers.pagination.AllFlightPaginationDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/flight")
@RequiredArgsConstructor
public class FlightController {
    public final CreateFlightPortIn createFlightPortIn;
    public final FindFlightByFlightNumberPortIn findFlightByFlightNumberPortIn;
    public final FindAllFlightPortIn findAllFlightPortIn;



    @PostMapping("/save")
    public ResponseEntity<ApiResponse<FlightResDto>>
    save(@Valid @RequestBody FlightReqSaveDto flightReqSaveDto){

        FlightResDto flightResDto = this.createFlightPortIn.execute(flightReqSaveDto);

        ApiResponse<FlightResDto> response = ApiResponse.<FlightResDto>builder()
                .data(flightResDto).status(HttpStatus.CREATED.value()).message("Flight Created").build();

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    @GetMapping("/{flightNumber}")
    public ResponseEntity<ApiResponse<FlightResDto>>
    findByNumberFlight(@PathVariable String flightNumber){
        FlightResDto flightResDto= this.findFlightByFlightNumberPortIn.execute(flightNumber);

        ApiResponse<FlightResDto> response = ApiResponse.<FlightResDto>builder()
                .data(flightResDto).status(HttpStatus.OK.value()).message("Found flight").build();

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    @GetMapping("/all")
    public ResponseEntity<ApiResponse<PageResponse<FlightResDto>>>
    getAll(@ModelAttribute AllFlightPaginationDto paginationDto){
        PageResponse<FlightResDto> flightPage = findAllFlightPortIn.execute(
                paginationDto.getPage(),
                paginationDto.getSize()
        );

        // 2. Construir la respuesta genérica envolviendo el PageResponse
        ApiResponse<PageResponse<FlightResDto>> response = ApiResponse.<PageResponse<FlightResDto>>builder()
                .data(flightPage)
                .status(HttpStatus.OK.value())
                .message("Flights retrieved successfully")
                .build();

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
