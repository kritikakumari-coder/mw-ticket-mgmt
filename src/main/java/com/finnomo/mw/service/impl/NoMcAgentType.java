package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Service;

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
			agentLevelData = AgentLevelData.builder().build();
			agentLevelData.setL1Fields(agentActionDto);
		}
		if(agentLevelData.getL1ApproveStatus()==null || ApprovalStatus.PENDING.name().equals(agentLevelData.getL1ApproveStatus()))
			agentLevelData.setL1Fields(agentActionDto);

		if (isRequestCompleted(request, agentActionDto))
			agentLevelData.setL2Fields(agentActionDto);

		return agentLevelData;
	}

	@Override
	public boolean isRequestCompleted(HttpServletRequest request, AgentActionDto agentActionDto) {
		return true;
	}

	@Override
	public void setUpdateTicketFields(HttpServletRequest request, AgentActionDto agentActionDto,
			Ticket updateTicketRequest) {
		if(agentActionDto.getAgentLevelData().getL1ApproveStatus()==null
				|| ApprovalStatus.PENDING.name().equals(agentActionDto.getAgentLevelData().getL1ApproveStatus()))
			updateTicketRequest.setL1Status(agentActionDto.getApproveStatus().name());
		if (isRequestCompleted(request, agentActionDto)) {
			updateTicketRequest.setL2Status(agentActionDto.getApproveStatus().name());
			updateTicketRequest.setTicketStatus(agentActionDto.getApproveStatus().name());
		}

	}

}
