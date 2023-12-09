package com.finnomo.mw.mw.repo;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.core.model.WpsConsent;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.utility.SearchCriteria;
import com.finnomo.mw.utility.WebClientUtility;
import com.finnomo.mw.utility.SearchCriteria.SearchOperation;

@Service
public class WpsConsentRepository {

	private static final String URL = CoreConstants.WPS_CONSENT;
	private static final Class<WpsConsent> CLASS = WpsConsent.class;
	private static final String CUSTOMER_ID = "customerId";
	@Autowired
	private WebClientUtility webClient;

	public WpsConsent findFirstByCustomerId(Long customerId) {
		List<SearchCriteria> criterias = Arrays
				.asList(new SearchCriteria(CUSTOMER_ID, customerId, SearchOperation.EQUAL));

		ResponseDTO responseDto = webClient.getDataFromCoreWithCriteria(URL, criterias, null);
		return webClient.getFirstInstance(responseDto, CLASS);

	}
	
	public WpsConsent save(WpsConsent consent) {
		return webClient.saveCore(URL, consent, CLASS);
	}

}
