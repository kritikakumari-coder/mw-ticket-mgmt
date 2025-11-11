package com.finnomo.mw.core.repo;


import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.core.model.AgentDetail;
import com.finnomo.mw.dto.AgentAccessRightsFilterRequest;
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
	private static final String IS_ADMIN = "isAdmin";

	private static final String ORGANIZATION_ID = "organizationId";
	private static final String EMAIL = "email";

	public AgentDetail findByAgentId(Long agentId) {
		List<SearchCriteria> criterias = Arrays
				.asList(new SearchCriteria(AGENT_DETAIL_ID, agentId, SearchOperation.EQUAL));

		ResponseDTO responseDto = webClient.getDataFromCoreWithCriteria(URL, criterias, null);
		return webClient.getFirstInstance(responseDto, CLASS);
	}

	public AgentDetail findAdminAgent(Long orgId) {
		List<SearchCriteria> criterias = Arrays.asList(
				new SearchCriteria(IS_ADMIN, Boolean.TRUE, SearchOperation.EQUAL),
				new SearchCriteria(ApplicationConstants.CUSTOMER_ID, orgId, SearchOperation.EQUAL),
				new SearchCriteria(ApplicationConstants.IS_DELETED, false, SearchOperation.EQUAL));
		ResponseDTO responseDto = webClient.getDataFromCoreWithCriteria(URL, criterias, null);
		return webClient.getFirstInstance(responseDto, AgentDetail.class);
	}

	public AgentDetail findFirstByOrganisationIdAndEmailId(Long organizationId, String email) {
		List<SearchCriteria> criterias = Arrays.asList(
				new SearchCriteria(ORGANIZATION_ID, organizationId, SearchOperation.EQUAL),
				new SearchCriteria(EMAIL, email, SearchOperation.EQUAL));

		ResponseDTO responseDto = webClient.getDataFromCoreWithCriteria(CoreConstants.AGENT_DETAIL, criterias, null);

		return webClient.getFirstInstance(responseDto, AgentDetail.class);
	}
	public AgentDetail save(AgentDetail agentDetail) {
		return webClient.saveCore(URL, agentDetail, CLASS);
	}

	public AgentDetail findByAccessRights(String module, List<String> makerCheckerList) {
		AgentAccessRightsFilterRequest filterRequest = AgentAccessRightsFilterRequest.builder()
				.module(module)
				.makerCheckerList(makerCheckerList)
				.isDeleted(false)
				.build();
		
		ResponseDTO responseDto = webClient.getAgentDetailByAccessRights(filterRequest);
		return webClient.getFirstInstance(responseDto, CLASS);
	}
}
