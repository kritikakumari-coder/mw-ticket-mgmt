package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.AgentLevelData;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.service.AgentType;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class CheckerAgentType extends AgentType {

	@Override
	public AgentLevelData getAgentLevelData(HttpServletRequest request, AgentActionDto agentActionDto) {
		String agentLevelDataId = agentActionDto.getTicket().getAgentLevelDataId();
		AgentLevelData agentLevelData = null;
		if (agentLevelDataId != null) {
			agentLevelData = agentLevelDataRepository.findByAgentLevelId(Long.valueOf(agentLevelDataId));
			if (agentLevelData == null
					|| !ApplicationConstants.APPROVED_STATUS.equals(agentLevelData.getL1ApproveStatus())) {
				log.info("Not approved from L1");
				throw new ValidationException(ResponseCodeConstants.L1_L2_MISMATCH_CODE);
			}
		} else {
			agentLevelData = new AgentLevelData();
			agentLevelData.setL1Fields(agentActionDto);
		}
		if (isRequestCompleted(request, agentActionDto))
			agentLevelData.setL2Fields(agentActionDto);

		return agentLevelData;
	}

	@Override
	public boolean isRequestCompleted(HttpServletRequest request, AgentActionDto agentActionDto) {
		return true;
	}

}
