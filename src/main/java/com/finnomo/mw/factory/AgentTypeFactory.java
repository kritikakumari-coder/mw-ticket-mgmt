package com.finnomo.mw.factory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.service.AgentType;
import com.finnomo.mw.service.impl.CheckerAgentType;
import com.finnomo.mw.service.impl.MakerAgentType;

@Service
public class AgentTypeFactory {

	@Autowired
	private MakerAgentType makerAgentType;

	@Autowired
	private CheckerAgentType checkerAgentType;

	public AgentType getInstance(String agentLevel) {
		AgentType agentType = null;
		switch (agentLevel) {
		case ApplicationConstants.NO_MC:
			agentType = checkerAgentType;
			break;
		default:
			agentType = makerAgentType;
			break;
		}
		return agentType;
	}

}
