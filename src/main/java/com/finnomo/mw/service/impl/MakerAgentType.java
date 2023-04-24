package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Service;

import com.finnomo.mw.core.model.AgentLevelData;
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
			agentLevelData.setL2Fields(agentActionDto);

		return agentLevelData;
	}

	@Override
	public boolean isRequestCompleted(HttpServletRequest request, AgentActionDto agentActionDto) {
		return agentActionDto.getApproveStatus().equals(ApprovalStatus.REJECTED);
	}

}
