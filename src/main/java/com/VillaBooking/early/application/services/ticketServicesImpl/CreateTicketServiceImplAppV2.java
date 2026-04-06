package com.VillaBooking.early.application.services.ticketServicesImpl;

import com.VillaBooking.early.application.dto.ticketDto.TicketReqSaveDto;
import com.VillaBooking.early.application.dto.ticketDto.TicketResDto;
import com.VillaBooking.early.application.mapper.ticketMapper.TicketReqMapper;
import com.VillaBooking.early.application.mapper.ticketMapper.TicketResMapper;
import com.VillaBooking.early.application.portIn.ticketPortIn.CreateTicketPortIn;
import com.VillaBooking.early.domain.model.ticket.Ticket;
import com.VillaBooking.early.domain.portOut.TicketRepositoryPortOut;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
@Primary
@Service
@RequiredArgsConstructor
public class CreateTicketServiceImplAppV2 implements CreateTicketPortIn {
    public final TicketRepositoryPortOut ticketRepositoryPortOut;

    @Override
    public TicketResDto execute(TicketReqSaveDto ticketReqSaveDto) {
        System.out.println("-Ticket V2");
        Ticket ticketToSave = TicketReqMapper.toDomain(ticketReqSaveDto);
        ticketToSave.setTicketCode(ticketToSave.getTicketCode() + "-V2");
        Ticket ticketSaved = this.ticketRepositoryPortOut.save(ticketToSave);

        return TicketResMapper.toresponse(ticketSaved);
    }

}
