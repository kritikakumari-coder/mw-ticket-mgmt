package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.EnumUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.core.model.AgentLevelData;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.enums.BORequestType;
import com.finnomo.mw.model.AgentAccessRights;
import com.finnomo.mw.mw.repo.AgentAccessRightsRepository;
import com.finnomo.mw.service.AgentType;

import lombok.extern.slf4j.Slf4j;



@Service
@Slf4j
public class MakerAgentType extends AgentType {

    @Autowired
	private AgentAccessRightsRepository agentAccessRightsRepository;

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
        log.info("Inside setUpdateTicketFields : {} AgentActionDto : {}", updateTicketRequest, agentActionDto);
        updateTicketRequest.setL1Status(agentActionDto.getApproveStatus().name());
        if (isRequestCompleted(request, agentActionDto)) {
            updateTicketRequest.setL2Status(agentActionDto.getApproveStatus().name());
            updateTicketRequest.setTicketStatus(ApplicationConstants.CLOSED_STATUS);
            try {
                if (BORequestType.COMPLETION.equals(
                        EnumUtils.getEnum(BORequestType.class, agentActionDto.getTicket().getTicketCategory().toUpperCase()))) {
                    updateTicketRequest.setL2Status(ApprovalStatus.PENDING.name());
                    updateTicketRequest.setTicketStatus(ApplicationConstants.PENDING_STATUS);
                    log.info("updateTicketRequest created is: {}", updateTicketRequest);
                }
            } catch (Exception ex) {
                log.error("exception in completion ticket creation", ex);
            }
        }
    }

}
