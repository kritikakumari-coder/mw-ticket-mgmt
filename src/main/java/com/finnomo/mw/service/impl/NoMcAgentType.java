package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.core.model.AgentLevelData;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.service.AgentType;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class NoMcAgentType extends AgentType {

	@Override
	public AgentLevelData getAgentLevelData(HttpServletRequest request, AgentActionDto agentActionDto) {
		Long agentlevelDataId = getAgentLeveDataId(agentActionDto);
		AgentLevelData agentLevelData = null;
		if (agentlevelDataId != null) {
			log.info("agenLevelDataId: {}", agentlevelDataId);
			agentLevelData = agentLevelDataRepository.findByAgentLevelId(agentlevelDataId);
		}

		if (agentLevelData == null) {
			log.info("taking action on L1 and L2 auto fields");
			agentLevelData = AgentLevelData.builder().build();
			agentLevelData.setL1Fields(agentActionDto);
			agentLevelData.setAutoL2Fields(agentActionDto);
		} else if (agentLevelData.getL1ApproveStatus() == null
				|| ApprovalStatus.PENDING.name().equals(agentLevelData.getL1ApproveStatus())) {
			log.info("taking action on L1 and L2 auto fields");
			agentLevelData.setL1Fields(agentActionDto);
			agentLevelData.setAutoL2Fields(agentActionDto);
		} else {
			log.info("taking action on L2 fields");
			agentLevelData.setL2Fields(agentActionDto);
		}

		return agentLevelData;
	}

	@Override
	public boolean isRequestCompleted(HttpServletRequest request, AgentActionDto agentActionDto) {
		return true;
	}

	@Override
	public void setUpdateTicketFields(HttpServletRequest request, AgentActionDto agentActionDto,
			Ticket updateTicketRequest) {
		updateTicketRequest.setL1Status(agentActionDto.getAgentLevelData().getL1ApproveStatus());
		updateTicketRequest.setL2Status(agentActionDto.getApproveStatus().name());
		updateTicketRequest.setTicketStatus(ApplicationConstants.CLOSED_STATUS);
	}

}
