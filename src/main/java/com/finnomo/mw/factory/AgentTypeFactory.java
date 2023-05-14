package com.finnomo.mw.factory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.service.AgentType;
import com.finnomo.mw.service.impl.CheckerAgentType;
import com.finnomo.mw.service.impl.MakerAgentType;
import com.finnomo.mw.service.impl.MakerCheckerAgentType;
import com.finnomo.mw.service.impl.NoMcAgentType;

@Service
public class AgentTypeFactory {

	@Autowired
	private MakerAgentType makerAgentType;

	@Autowired
	private MakerCheckerAgentType makerCheckerAgentType;

	@Autowired
	private CheckerAgentType checkerAgentType;

	@Autowired
	private NoMcAgentType noMcAgentType;

	public AgentType getInstance(String agentLevel) {
		AgentType agentType = null;
		switch (agentLevel) {
		case ApplicationConstants.MAKER:
			agentType = makerAgentType;
			break;
		case ApplicationConstants.CHECKER:
			agentType = checkerAgentType;
			break;
		case ApplicationConstants.MAKER_CHECKER:
			agentType = makerCheckerAgentType;
			break;
		case ApplicationConstants.NO_MC:
			agentType = noMcAgentType;
			break;
		default:
			break;
		}
		return agentType;
	}

}
