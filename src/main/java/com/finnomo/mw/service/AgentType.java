package com.finnomo.mw.service;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;

import com.finnomo.mw.core.model.AgentLevelData;
import com.finnomo.mw.core.repo.AgentLevelDataRepository;
import com.finnomo.mw.dto.AgentActionDto;

public abstract class AgentType {
	
	@Autowired
	protected AgentLevelDataRepository agentLevelDataRepository;

	public abstract AgentLevelData getAgentLevelData(HttpServletRequest request, AgentActionDto agentActionDto);
	
	public abstract boolean isRequestCompleted(HttpServletRequest request, AgentActionDto agentActionDto);

}
