package com.finnomo.mw.core.repo;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.core.model.Address;
import com.finnomo.mw.core.model.Address.AddressTypeEnum;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.utility.SearchCriteria;
import com.finnomo.mw.utility.SearchCriteria.SearchOperation;
import com.finnomo.mw.utility.WebClientUtility;

@Service
public class AddressRepository {

	@Autowired
	private WebClientUtility webClient;

	public static final String CUSTOMER_ID = "customerId";
	public static final String ADDRESS_TYPE = "addressType";

	public Address findByCustomerIdAndAddressType(Long customerId, AddressTypeEnum addressType) {
		List<SearchCriteria> criterias = Arrays.asList(
				new SearchCriteria(CUSTOMER_ID, customerId, SearchOperation.EQUAL),
				new SearchCriteria(ADDRESS_TYPE, addressType, SearchOperation.EQUAL));
		ResponseDTO responseDto = webClient.getDataFromCoreWithCriteria(CoreConstants.CUSTOMER_ADDRESS, criterias,
				null);

		return webClient.getFirstInstance(responseDto, Address.class);

	}

}
