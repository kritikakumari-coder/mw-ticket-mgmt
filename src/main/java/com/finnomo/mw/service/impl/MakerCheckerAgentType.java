package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.core.model.AgentLevelData;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.service.AgentType;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class MakerCheckerAgentType extends AgentType {

	@Autowired
	private MakerAgentType makerAgentType;

	@Autowired
	private CheckerAgentType checkerAgentType;

	@Override
	public AgentLevelData getAgentLevelData(HttpServletRequest request, AgentActionDto agentActionDto) {
		return getMakerCheckerAction(agentActionDto).getAgentLevelData(request, agentActionDto);
	}

	@Override
	public boolean isRequestCompleted(HttpServletRequest request, AgentActionDto agentActionDto) {
		return getMakerCheckerAction(agentActionDto).isRequestCompleted(request, agentActionDto);
	}

	@Override
	public void setUpdateTicketFields(HttpServletRequest request, AgentActionDto agentActionDto,
			Ticket updateTicketRequest) {
		getMakerCheckerAction(agentActionDto).setUpdateTicketFields(request, agentActionDto, updateTicketRequest);
	}

	private AgentType getMakerCheckerAction(AgentActionDto agentActionDto) {
		Ticket ticket = agentActionDto.getTicket();
		if (ticket.getL1Status() == null
				|| ApplicationConstants.PENDING_STATUS.equalsIgnoreCase(ticket.getL1Status())) {
			log.info("makerChecker agent is behaving as Maker agent only");
			return makerAgentType;
		}
		log.info("makerChecker agent is behaving as Checker agent only");
		return checkerAgentType;
	}

}
