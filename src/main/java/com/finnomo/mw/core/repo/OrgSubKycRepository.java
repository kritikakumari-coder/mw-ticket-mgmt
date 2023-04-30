package com.finnomo.mw.core.repo;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.core.model.OrgSubKYC;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.utility.SearchCriteria;
import com.finnomo.mw.utility.SearchCriteria.SearchOperation;
import com.finnomo.mw.utility.WebClientUtility;

@Service
public class OrgSubKycRepository {

	@Autowired
	private WebClientUtility webClient;

	private static final String CUSTOMER_KYC_ID = "customerKycId";

	private static final String URL = CoreConstants.SUB_KYC;
	private static final Class<OrgSubKYC> CLASS = OrgSubKYC.class;

	public List<OrgSubKYC> findAllByCustomerKycId(Long customerKycId) {
		List<SearchCriteria> criterias = Arrays
				.asList(new SearchCriteria(CUSTOMER_KYC_ID, customerKycId, SearchOperation.EQUAL));

		ResponseDTO responseDto = webClient.getDataFromCoreWithCriteria(URL, criterias, null);

		return webClient.getInstances(responseDto, CLASS);

	}
}

