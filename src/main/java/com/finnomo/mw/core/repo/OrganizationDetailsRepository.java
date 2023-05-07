package com.finnomo.mw.core.repo;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.core.model.OrganizationDetails;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.utility.SearchCriteria;
import com.finnomo.mw.utility.SearchCriteria.SearchOperation;
import com.finnomo.mw.utility.WebClientUtility;

@Service
public class OrganizationDetailsRepository {

	@Autowired
	private WebClientUtility webClient;

	private static final String ORG_ID = "orgId";

	public OrganizationDetails findByOrgId(Long customerId) {
		List<SearchCriteria> criterias = Arrays.asList(new SearchCriteria(ORG_ID, customerId, SearchOperation.EQUAL));
		ResponseDTO responseDto = webClient.getDataFromCoreWithCriteria(CoreConstants.ORGANIZATION_DETAILS, criterias,
				null);
		return webClient.getFirstInstance(responseDto, OrganizationDetails.class);
	}

}
