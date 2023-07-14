package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.core.model.AgentLevelData;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.service.AgentType;

@Service
public class MakerAgentType extends AgentType {

	@Override
	public AgentLevelData getAgentLevelData(HttpServletRequest request, AgentActionDto agentActionDto) {
		AgentLevelData agentLevelData = AgentLevelData.builder().build();
		agentLevelData.setL1Fields(agentActionDto);
		if (isRequestCompleted(request, agentActionDto))
			agentLevelData.setAutoL2Fields(agentActionDto);

		return agentLevelData;
	}

	@Override
	public boolean isRequestCompleted(HttpServletRequest request, AgentActionDto agentActionDto) {
		return ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus());
	}

	@Override
	public void setUpdateTicketFields(HttpServletRequest request, AgentActionDto agentActionDto,
			Ticket updateTicketRequest) {
		updateTicketRequest.setL1Status(agentActionDto.getApproveStatus().name());
		if (isRequestCompleted(request, agentActionDto)) {
			updateTicketRequest.setL2Status(agentActionDto.getApproveStatus().name());
			updateTicketRequest.setTicketStatus(ApplicationConstants.CLOSED_STATUS);
		}
	}

}
