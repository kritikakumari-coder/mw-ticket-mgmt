package com.finnomo.mw.service;

import javax.servlet.http.HttpServletRequest;

import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.ResponseDTO;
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

}
