package com.finnomo.mw.core.repo;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.core.model.AgentLevelData;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.utility.SearchCriteria;
import com.finnomo.mw.utility.SearchCriteria.SearchOperation;
import com.finnomo.mw.utility.WebClientUtility;

@Service
public class AgentLevelDataRepository {

	@Autowired
	private WebClientUtility webClient;

	private static final String URL = CoreConstants.AGENT_LEVEL_DATA;
	private static final Class<AgentLevelData> CLASS = AgentLevelData.class;
	private static final String AGENT_LEVEL_ID = "agentLevelId";

	public AgentLevelData findByAgentLevelId(Long agentLevelId) {
		List<SearchCriteria> criterias = Arrays
				.asList(new SearchCriteria(AGENT_LEVEL_ID, agentLevelId, SearchOperation.EQUAL));

		ResponseDTO responseDto = webClient.getDataFromCoreWithCriteria(URL, criterias, null);
		return webClient.getFirstInstance(responseDto, CLASS);
	}

	public AgentLevelData save(AgentLevelData agentLevelData) {
		return webClient.saveCore(URL, agentLevelData, CLASS);
	}

	public AgentLevelData update(AgentLevelData agentLevelData, Map<String, Object> agentLevelDataUpdates) {
		if (agentLevelDataUpdates == null || agentLevelDataUpdates.isEmpty())
			return agentLevelData;
		return webClient.updateCore(URL + agentLevelData.getAgentLevelId(), agentLevelDataUpdates, CLASS);
	}

}
