package com.finnomo.mw.mw.repo;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.model.AgentAccessRights;
import com.finnomo.mw.utility.SearchCriteria;
import com.finnomo.mw.utility.SearchCriteria.SearchOperation;
import com.finnomo.mw.utility.WebClientUtility;

@Component
public class AgentAccessRightsRepository {

	
	@Autowired
	private WebClientUtility webClient;
	
	private static final String URL = CoreConstants.AGENT_ACCESS;
	private static final String USER_ID = "userId";
	private static final String MODULE = "module";
	
	public AgentAccessRights findFirstByModuleIgnoreCaseAndUserId(String module, String userId) {
		List<SearchCriteria> criterias = Arrays.asList(
				new SearchCriteria(USER_ID, userId, SearchOperation.EQUAL),
				new SearchCriteria(MODULE, module, SearchOperation.EQUAL_IGNORE_CASE));

		ResponseDTO responseDto = webClient.getDataFromCoreWithCriteria(URL, criterias, null);

		return webClient.getFirstInstance(responseDto, AgentAccessRights.class);
	}

	public List<AgentAccessRights> findFirstByModuleInIgnoreCaseAndUserId(List<String> modules, String userId) {
		List<String> lowercaseModules = modules.stream().map(String::toLowerCase).collect(Collectors.toList());

		List<SearchCriteria> criterias = Arrays.asList(new SearchCriteria(USER_ID, userId, SearchOperation.EQUAL),
				new SearchCriteria(MODULE, lowercaseModules, SearchOperation.IN));

		ResponseDTO responseDto = webClient.getDataFromCoreWithCriteria(URL, criterias, null);

		return webClient.getInstances(responseDto, AgentAccessRights.class);
	}
	
}
