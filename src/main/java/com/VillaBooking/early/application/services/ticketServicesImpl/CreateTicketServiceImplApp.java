package com.VillaBooking.early.application.services.ticketServicesImpl;

import com.VillaBooking.early.application.dto.ticketDto.TicketReqSaveDto;
import com.VillaBooking.early.application.dto.ticketDto.TicketResDto;
import com.VillaBooking.early.application.mapper.ticketMapper.TicketReqMapper;
import com.VillaBooking.early.application.mapper.ticketMapper.TicketResMapper;
import com.VillaBooking.early.application.portIn.ticketPortIn.CreateTicketPortIn;
import com.VillaBooking.early.domain.model.flight.Flight;
import com.VillaBooking.early.domain.model.ticket.Ticket;
import com.VillaBooking.early.domain.portOut.TicketRepositoryPortOut;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
@Service
@RequiredArgsConstructor
public class CreateTicketServiceImplApp implements CreateTicketPortIn {
    public final TicketRepositoryPortOut ticketRepositoryPortOut;

    @Override
    public TicketResDto execute(TicketReqSaveDto ticketReqSaveDto) {
        System.out.println("-Ticket V1");
        Ticket ticketToSave = TicketReqMapper.toDomain(ticketReqSaveDto);
        Ticket ticketSaved = this.ticketRepositoryPortOut.save(ticketToSave);
        return TicketResMapper.toresponse(ticketSaved);
    }

}
