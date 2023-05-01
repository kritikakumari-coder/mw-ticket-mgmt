package com.finnomo.mw.service;

import javax.servlet.http.HttpServletRequest;

import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.BulkAgentActionDto;
import com.finnomo.mw.dto.ResponseDTO;

public interface UpdateTicketService {

	ResponseDTO updateTicket(HttpServletRequest request, AgentActionDto agentActionDto);

	ResponseDTO updateBulkTicket(HttpServletRequest request, BulkAgentActionDto bulkAgentActionDto);

}
