package com.finnomo.mw.core.repo;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.core.model.Address;
import com.finnomo.mw.core.model.Address.AddressTypeEnum;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.enums.AddressUserType;
import com.finnomo.mw.utility.SearchCriteria;
import com.finnomo.mw.utility.SearchCriteria.SearchOperation;
import com.finnomo.mw.utility.WebClientUtility;

@Service
public class AddressRepository {

	@Autowired
	private WebClientUtility webClient;

	public static final String CUSTOMER_ID = "customerId";
	public static final String ADDRESS_TYPE = "addressType";
	private static final String SIGNATORY_ID = "signatoryId";
	private static final String USER_TYPE = "userType";

	public Address findByCustomerIdAndAddressType(Long customerId, AddressTypeEnum addressType) {
		List<SearchCriteria> criterias = Arrays.asList(
				new SearchCriteria(CUSTOMER_ID, customerId, SearchOperation.EQUAL),
				new SearchCriteria(ADDRESS_TYPE, addressType, SearchOperation.EQUAL));
		ResponseDTO responseDto = webClient.getDataFromCoreWithCriteria(CoreConstants.CUSTOMER_ADDRESS, criterias,
				null);

		return webClient.getFirstInstance(responseDto, Address.class);
	}

	public Address findFirstBySignatoryIdAndCustomerAddressTypeAndUserType(Long signatoryId,
			AddressTypeEnum addressType, AddressUserType userType) {

		List<SearchCriteria> params = Arrays.asList(
				new SearchCriteria(SIGNATORY_ID, signatoryId, SearchOperation.EQUAL),
				new SearchCriteria(ADDRESS_TYPE, addressType, SearchOperation.EQUAL),
				new SearchCriteria(USER_TYPE, userType, SearchOperation.EQUAL));
		ResponseDTO responseDTO = webClient.getDataFromCoreWithCriteria(CoreConstants.CUSTOMER_ADDRESS, params, null);
		return webClient.getFirstInstance(responseDTO, Address.class);
	}

	public Address findFirstByCustomerIdAndCustomerAddressTypeAndUserType(Long customerId, AddressTypeEnum addressType,
			AddressUserType userType) {
		List<SearchCriteria> params = Arrays.asList(
				new SearchCriteria(CUSTOMER_ID, customerId, SearchOperation.EQUAL),
				new SearchCriteria(ADDRESS_TYPE, addressType, SearchOperation.EQUAL),
				new SearchCriteria(USER_TYPE, userType, SearchOperation.EQUAL));
		ResponseDTO responseDTO = webClient.getDataFromCoreWithCriteria(CoreConstants.CUSTOMER_ADDRESS, params, null);
		return webClient.getFirstInstance(responseDTO, Address.class);
	}

}
