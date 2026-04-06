package com.VillaBooking.early.application.portIn.ticketPortIn;

import com.VillaBooking.early.application.dto.ticketDto.TicketReqSaveDto;
import com.VillaBooking.early.application.dto.ticketDto.TicketResDto;

public interface CreateTicketPortIn {

    TicketResDto execute(TicketReqSaveDto ticketReqSaveDto);
}
