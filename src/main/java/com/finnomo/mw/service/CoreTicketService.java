package com.finnomo.mw.service;

import com.finnomo.mw.core.model.Ticket;

public interface CoreTicketService {

	Ticket getTicket(Long ticketId);
	
	Ticket updateTicket(Ticket ticket);

}
