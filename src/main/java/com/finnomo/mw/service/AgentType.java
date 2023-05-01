package com.finnomo.mw.service;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;

import com.finnomo.mw.core.model.AgentLevelData;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.core.repo.AgentLevelDataRepository;
import com.finnomo.mw.dto.AgentActionDto;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public abstract class AgentType {

	@Autowired
	protected AgentLevelDataRepository agentLevelDataRepository;

	public abstract AgentLevelData getAgentLevelData(HttpServletRequest request, AgentActionDto agentActionDto);

	public abstract boolean isRequestCompleted(HttpServletRequest request, AgentActionDto agentActionDto);

	public abstract void setUpdateTicketFields(HttpServletRequest request, AgentActionDto agentActionDto,
			Ticket updateTicketRequest);

	protected Long getAgentLeveDataId(AgentActionDto agentActionDto) {
		Long agentLevelDataId = null;
		if (StringUtils.isNotBlank(agentActionDto.getTicket().getAgentLevelDataId())) {
			try {
				return Long.valueOf(agentActionDto.getTicket().getAgentLevelDataId());
			} catch (Exception e) {
				log.info("Invalid agentLevelDataId : {}", agentActionDto.getTicket().getAgentLevelDataId());
			}
		}

		return agentLevelDataId;
	}

}
