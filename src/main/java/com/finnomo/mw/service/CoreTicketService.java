package com.finnomo.mw.service;

import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.SaveTicketResponse;

public interface CoreTicketService {

	Ticket getTicket(Long ticketId);
	
	SaveTicketResponse updateTicket(Ticket ticket);
	
	SaveTicketResponse saveTicket(Ticket ticket);

}
