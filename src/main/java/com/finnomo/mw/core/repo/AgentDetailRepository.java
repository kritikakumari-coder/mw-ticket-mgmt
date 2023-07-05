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
	private static final String ORGANIZATION_ID = "organizationId";
	private static final String AGENT_ROLE = "agentRole";

	public AgentDetail findByAgentId(Long agentId) {
		List<SearchCriteria> criterias = Arrays
				.asList(new SearchCriteria(AGENT_DETAIL_ID, agentId, SearchOperation.EQUAL));

		ResponseDTO responseDto = webClient.getDataFromCoreWithCriteria(URL, criterias, null);
		return webClient.getFirstInstance(responseDto, CLASS);
	}

	public AgentDetail findFirstByOrganizationIdAndAgentRoleLike(String orgId, String agentRole) {
		List<SearchCriteria> criterias = Arrays.asList(
				new SearchCriteria(true, AGENT_ROLE, agentRole, SearchOperation.MATCH_IGNORE_CASE),
				new SearchCriteria(true, AGENT_ROLE, "super_user", SearchOperation.MATCH_IGNORE_CASE),
				new SearchCriteria(ORGANIZATION_ID, orgId, SearchOperation.EQUAL));
		ResponseDTO responseDto = webClient.getDataFromCoreWithCriteria(CoreConstants.AGENT_DETAIL, criterias, null);

		return webClient.getFirstInstance(responseDto, AgentDetail.class);
	}

}
