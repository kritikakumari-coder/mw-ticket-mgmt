package com.finnomo.mw.core.repo;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.CustomerProfile.UserType;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.utility.SearchCriteria;
import com.finnomo.mw.utility.SearchCriteria.SearchOperation;
import com.finnomo.mw.utility.WebClientUtility;

@Service
public class CustomerProfileRepository {

	@Autowired
	private WebClientUtility webClient;

	private static final String URL = CoreConstants.CUSTOMER_PROFILE;
	private static final Class<CustomerProfile> CLASS = CustomerProfile.class;

	public static final String CUSTOMER_ID = "customerId";
	public static final String USER_TYPE = "userType";
	public static final String RESIDENT_ID = "residentId";
	public static final String RESIDENT_ID_TYPE = "residentIdType";
	public static final String VISA_NUMBER = "qatarVisaNumber";
	public static final String VISA_EXPIRY = "qatarVisaExpiryDate";
	public static final String PASSPORT_EXPIRY_DATE = "passPortExpiryDate";
	public static final String PASSPORT_NUM = "passPortNum";
	public static final String IS_DELETED = "isDeleted";

	public CustomerProfile findByCustomerId(Long customerId) {

		List<SearchCriteria> criterias = Arrays.asList(
				new SearchCriteria(CUSTOMER_ID, customerId, SearchOperation.EQUAL),
				new SearchCriteria(IS_DELETED, false, SearchOperation.EQUAL));

		ResponseDTO responseDTO = webClient.getDataFromCoreWithCriteria(URL, criterias, null);

		return webClient.getFirstInstance(responseDTO, CLASS);
	}

	public CustomerProfile update(CustomerProfile customerProfile, Map<String, Object> updateParams) {
		if (updateParams == null || updateParams.isEmpty())
			return customerProfile;
		return webClient.updateCore(URL + customerProfile.getCustomerProfileId(), updateParams, CLASS);
	}

	public CustomerProfile findFirstByCustomerIdAndUserType(Long orgId, UserType organization) {
		List<SearchCriteria> criterias = Arrays.asList(
				new SearchCriteria(USER_TYPE, organization, SearchOperation.EQUAL),
				new SearchCriteria(CUSTOMER_ID, orgId, SearchOperation.EQUAL),
				new SearchCriteria(IS_DELETED, false, SearchOperation.EQUAL));

		ResponseDTO responseDTO = webClient.getDataFromCoreWithCriteria(URL, criterias, null);

		return webClient.getFirstInstance(responseDTO, CLASS);
	}
	public CustomerProfile save(CustomerProfile customerProfile) {
		return webClient.saveCore(URL, customerProfile, CLASS);
	}

}
