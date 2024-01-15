package com.finnomo.mw.service;

import javax.servlet.http.HttpServletRequest;

import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.BulkAgentActionDto;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.RevertTicketDTO;
import com.finnomo.mw.dto.UpdateTicketDetailsDto;

public interface UpdateTicketService {

	ResponseDTO updateTicket(HttpServletRequest request, AgentActionDto agentActionDto);

	ResponseDTO updateTicketDetails(HttpServletRequest request, UpdateTicketDetailsDto updateTicketDetailsDto);

	ResponseDTO updateBulkTicket(HttpServletRequest request, BulkAgentActionDto bulkAgentActionDto);

	ResponseDTO updateRevertTicket(HttpServletRequest request, RevertTicketDTO bulkAgentActionDto);
}
