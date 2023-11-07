package com.finnomo.mw.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.SaveTicketResponse;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.service.CoreTicketService;
import com.finnomo.mw.utility.ValidatorUtility;
import com.finnomo.mw.utility.WebClientUtility;

@Service
public class CoreTicketServiceImpl implements CoreTicketService {

	@Autowired
	private WebClientUtility webClient;

	@Override
	public Ticket getTicket(Long ticketId) {
		ValidatorUtility.isNotNull(ticketId, ResponseCodeConstants.INVALID_REQUEST_CODE);
		if (ticketId == 0)
			throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
		return webClient.getTicketDetails(CoreConstants.TICKET_ID, ticketId, Ticket.class);
	}

	@Override
	public SaveTicketResponse updateTicket(Ticket ticket) {
		return webClient.updateTicketDetails(CoreConstants.UPDATE, ticket, SaveTicketResponse.class);
	}

	@Override
	public SaveTicketResponse saveTicket(Ticket ticket) {
		return webClient.saveTicketDetails(CoreConstants.SAVE_TICKET, ticket, SaveTicketResponse.class);
	}

}
