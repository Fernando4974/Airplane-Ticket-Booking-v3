package com.VillaBooking.early.application.services.ticketServicesImpl;

import com.VillaBooking.early.application.dto.ticketDto.TicketResDto;
import com.VillaBooking.early.application.exception.TicketException;
import com.VillaBooking.early.application.mapper.ticketMapper.TicketResMapper;
import com.VillaBooking.early.application.portIn.ticketPortIn.FindTicketByTicketCodePortIn;
import com.VillaBooking.early.domain.model.ticket.Ticket;
import com.VillaBooking.early.domain.portOut.TicketRepositoryPortOut;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindTicketByTicketCodeServiceImplApp implements FindTicketByTicketCodePortIn {
    public final TicketRepositoryPortOut ticketRepositoryPortOut;

    @Override
    public TicketResDto execute(String ticketCode) {

        Ticket ticketFound = this.ticketRepositoryPortOut.findByTicketCode(ticketCode).orElseThrow(
                () -> new TicketException("Ticket not Found")
        );
        return TicketResMapper.toresponse(ticketFound);
    }
}
