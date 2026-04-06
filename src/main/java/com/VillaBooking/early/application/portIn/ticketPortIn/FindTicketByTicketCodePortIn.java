package com.VillaBooking.early.application.portIn.ticketPortIn;

import com.VillaBooking.early.application.dto.ticketDto.TicketResDto;
import com.VillaBooking.early.domain.model.flight.Flight;

public interface FindTicketByTicketCodePortIn {
    TicketResDto execute(String ticketCode);
}
