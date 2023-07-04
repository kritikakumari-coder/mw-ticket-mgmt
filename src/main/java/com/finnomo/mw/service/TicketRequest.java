package com.finnomo.mw.service;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.RemarksDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.TicketAttachment;
import com.finnomo.mw.exception.WebClientException;

public interface TicketRequest {

//	handle both success and rejected case 
	ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto);

	String getAgentModule();

	default Long getCustomerId(AgentActionDto agentActionDto) {
		try {
			return Long.valueOf(agentActionDto.getTicket().getCustomerId());
		} catch (Exception e) {
			throw new WebClientException(e.getMessage());
		}
	}

//	This is how ticketData is extracted
//	Reason: if any agent simply update the ticket by adding imageIds, ticketData field will be null in that case
	default String getTicketData(Ticket ticket) {
		if (ticket.getUserTicketRemarks() != null
				&& CollectionUtils.isNotEmpty(ticket.getUserTicketRemarks().getRemarks())) {
			for (RemarksDTO remarksDTO : ticket.getUserTicketRemarks().getRemarks()) {
				for (TicketAttachment attachment : remarksDTO.getTicketAttachments()) {
					if (StringUtils.isNotBlank(attachment.getTicketData())) {
						return attachment.getTicketData();
					}
				}
			}
		}
		return null;
	}

}
