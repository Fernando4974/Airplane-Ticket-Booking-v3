package com.VillaBooking.early.application.services.flightServicesImpl;

import com.VillaBooking.early.application.dto.flightDto.FlightResDto;
import com.VillaBooking.early.application.mapper.flightMapper.FlightResMapper;
import com.VillaBooking.early.application.portIn.flightPortIn.FindAllFlightPortIn;
import com.VillaBooking.early.domain.model.flight.Flight;
import com.VillaBooking.early.domain.model.page.PageResponse;
import com.VillaBooking.early.domain.portOut.FlightRepositoryPortOut;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional(readOnly = true)
@RequiredArgsConstructor
public class FindAllFlightServiceImplApp implements FindAllFlightPortIn {
    private final FlightRepositoryPortOut flightRepositoryPortOut;

    @Override
    public PageResponse<FlightResDto> execute(int page, int size) {

        PageResponse<Flight> domainPage = this.flightRepositoryPortOut.findAll(page, size);

        // 2. Convertir la lista de modelos de dominio a DTOs de respuesta
        List<FlightResDto> dtoList = domainPage.getContent().stream()
                .map(FlightResMapper::toResponse)
                .toList();

        // 3. Retornar un nuevo PageResponse con el contenido mapeado a DTOs
        return new PageResponse<>(
                dtoList,
                domainPage.getPageNumber(),
                domainPage.getPageSize(),
                domainPage.getTotalElements(),
                domainPage.getTotalPages(),
                domainPage.isLast()
        );
    }
    }


//    @Override
//    public List<FlightResDto> execute() {
//
//        List<Flight> flightList = this.flightRepositoryPorOut.findAll();
//        return flightList.stream().map(FlightResMapper::toResponse).toList();
//
//    }

