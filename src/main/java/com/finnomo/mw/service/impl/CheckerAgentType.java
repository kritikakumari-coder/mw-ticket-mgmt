package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.AgentLevelData;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.service.AgentType;
import com.finnomo.mw.utility.ValidatorUtility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class CheckerAgentType extends AgentType {

	@Override
	public AgentLevelData getAgentLevelData(HttpServletRequest request, AgentActionDto agentActionDto) {
		Long agentLevelDataId = getAgentLeveDataId(agentActionDto);
		ValidatorUtility.isNotNull(agentLevelDataId, ResponseCodeConstants.L1_L2_MISMATCH_CODE);

		AgentLevelData agentLevelData = agentLevelDataRepository.findByAgentLevelId(agentLevelDataId);
		if (agentLevelData == null) {
			log.info("agentleveldate is null: ");
			throw new ValidationException(ResponseCodeConstants.L1_L2_MISMATCH_CODE);
		}

		log.info("Ticket Category : {} ", agentActionDto.getTicket().getTicketCategory());
		String tktCategory = agentActionDto.getTicket().getTicketCategory();
		if (!tktCategory.equalsIgnoreCase("PERIODIC_REJECTED_TRANSFER")) {
			if (!tktCategory.equals("COMPLETION")
					&& !ApplicationConstants.APPROVED_STATUS.equals(agentLevelData.getL1ApproveStatus())) {
				log.info("L1 status is : {}, Not approved from L1", agentLevelData.getL1ApproveStatus());
				throw new ValidationException(ResponseCodeConstants.L1_L2_MISMATCH_CODE);
			}
		}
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
		if (isRequestCompleted(request, agentActionDto)) {
			updateTicketRequest.setL2Status(agentActionDto.getApproveStatus().name());
			updateTicketRequest.setTicketStatus(ApplicationConstants.CLOSED_STATUS);
		}
	}

}
