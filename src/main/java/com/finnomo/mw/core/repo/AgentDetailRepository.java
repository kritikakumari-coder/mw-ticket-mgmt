package com.finnomo.mw.core.repo;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.core.model.AgentDetail;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.utility.SearchCriteria;
import com.finnomo.mw.utility.SearchCriteria.SearchOperation;
import com.finnomo.mw.utility.WebClientUtility;

/**
 * @author sagar.kalra
 */

@Service
public class AgentDetailRepository {

	@Autowired
	private WebClientUtility webClient;

	private static final String URL = CoreConstants.AGENT_DETAIL;
	private static final Class<AgentDetail> CLASS = AgentDetail.class;
	private static final String AGENT_DETAIL_ID = "agentDetailId";

	public AgentDetail findByAgentId(Long agentId) {
		List<SearchCriteria> criterias = Arrays
				.asList(new SearchCriteria(AGENT_DETAIL_ID, agentId, SearchOperation.EQUAL));

		ResponseDTO responseDto = webClient.getDataFromCoreWithCriteria(URL, criterias, null);
		return webClient.getFirstInstance(responseDto, CLASS);
	}

}
