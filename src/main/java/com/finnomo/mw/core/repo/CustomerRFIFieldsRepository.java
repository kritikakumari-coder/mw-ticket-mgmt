package com.finnomo.mw.core.repo;

import static com.finnomo.mw.constants.ApplicationConstants.CUSTOMER_ID;
import static com.finnomo.mw.utility.SearchCriteria.SearchOperation.EQUAL;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.core.model.CustomerRFIFields;
import com.finnomo.mw.core.model.CustomerRFIFields.RFIField;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.utility.SearchCriteria;
import com.finnomo.mw.utility.SearchCriteria.SearchOperation;
import com.finnomo.mw.utility.WebClientUtility;

/**
 * @author sagar.kalra
 */

@Service
public class CustomerRFIFieldsRepository {

	@Autowired
	private WebClientUtility webClient;

	private static final Class<CustomerRFIFields> clazz = CustomerRFIFields.class;
	private static final String URL = CoreConstants.CUSTOMER_RFI_FIELD;

	private static final String IS_ACTIVE = "isActive";
	public static final String RFI_FIELD_NAME = "rfiFieldName";

	public List<CustomerRFIFields> findAllByCustomerIdAndIsActive(Long customerId, boolean isActive) {
		List<SearchCriteria> criterias = Arrays.asList(new SearchCriteria(CUSTOMER_ID, customerId, EQUAL),
				new SearchCriteria(IS_ACTIVE, isActive, EQUAL));

		ResponseDTO responseDto = webClient.getDataFromCoreWithCriteria(URL, criterias, null);

		return webClient.getInstances(responseDto, clazz);
	}

	public List<CustomerRFIFields> findAllByCustomerIdAndIsActiveAndRfiFieldValueIsNull(Long customerId,
			boolean isActive) {
		List<CustomerRFIFields> customerRFIFields = findAllByCustomerIdAndIsActive(customerId, isActive);
		return customerRFIFields.stream().filter(f -> f.getRfiFieldValue() == null).collect(Collectors.toList());
	}

	public List<CustomerRFIFields> findAllByCustomerIdAndIsActiveAndRfiFieldNameIn(Long customerId, Boolean isActive,
			Collection<RFIField> rfiFieldNames) {
		List<SearchCriteria> criterias = Arrays.asList(new SearchCriteria(CUSTOMER_ID, customerId, EQUAL),
				new SearchCriteria(IS_ACTIVE, isActive, EQUAL),
				new SearchCriteria(RFI_FIELD_NAME, rfiFieldNames, SearchOperation.IN));

		ResponseDTO responseDTO = webClient.getDataFromCoreWithCriteria(URL, criterias, null);

		return webClient.getInstances(responseDTO, clazz);
	}

	public List<CustomerRFIFields> saveAll(List<CustomerRFIFields> customerRFIFields) {
		if (CollectionUtils.isEmpty(customerRFIFields))
			return customerRFIFields;
		ResponseDTO responseDTO = webClient.saveCore(CoreConstants.CUSTOMER_RFI_FIELD_SAVE_ALL, customerRFIFields);
		return webClient.getInstances(responseDTO, clazz);
	}
}
