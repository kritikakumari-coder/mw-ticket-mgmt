package com.finnomo.mw.core.repo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections.MapUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.core.model.CustomerKyc;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.utility.SearchCriteria;
import com.finnomo.mw.utility.SearchCriteria.SearchOperation;
import com.finnomo.mw.utility.WebClientUtility;

@Service
public class CustomerKycRepository {

	private static final String CUSTOMER_ID = "customerId";
	private static final String CREATION_DATE_TIME = "creationDateTime";
	public static final String IS_ENABLED = "isEnabled";
	public static final String RID_EXPIRY_DATE = "ridExpiryDate";
	public static final String KYC_TICKET_ID = "kycTicketId";
	public static final String TICKET_TYPE = "ticketType";
	public static final String KYC_STATUS = "kycStatus";

	@Autowired
	private WebClientUtility webClient;

	public CustomerKyc findFirstByCustomerIdOrderByCreationDateTimeDesc(Long customerId) {

		List<SearchCriteria> params = new ArrayList<>();
		params.add(new SearchCriteria(CUSTOMER_ID, customerId, SearchOperation.EQUAL));
		Map<String, Object> queryParams = new HashMap<>();
		queryParams.put(WebClientUtility.SORT, CREATION_DATE_TIME + "," + WebClientUtility.DESC);
		ResponseDTO responseDTO = webClient.getDataFromCoreWithCriteria(CoreConstants.CUSTOMER_KYC, params,
				queryParams);
		return webClient.getFirstInstance(responseDTO, CustomerKyc.class);
	}

	public CustomerKyc findFirstByCustomerIdAndIsEnabledOrderByCreationDateTimeDesc(Long customerId, Boolean enabled) {
		List<SearchCriteria> params = new ArrayList<>();
		params.add(new SearchCriteria(CUSTOMER_ID, customerId, SearchOperation.EQUAL));
		params.add(new SearchCriteria(IS_ENABLED, enabled, SearchOperation.EQUAL));
		Map<String, Object> queryParams = new HashMap<>();
		queryParams.put(WebClientUtility.SORT, CREATION_DATE_TIME + "," + WebClientUtility.DESC);
		ResponseDTO responseDTO = webClient.getDataFromCoreWithCriteria(CoreConstants.CUSTOMER_KYC, params,
				queryParams);
		return webClient.getFirstInstance(responseDTO, CustomerKyc.class);
	}

	public CustomerKyc updateCustomerKyc(CustomerKyc customerKyc, Map<String, Object> updateParams) {
		if (MapUtils.isEmpty(updateParams)) {
			return customerKyc;
		}
		return webClient.updateCore(CoreConstants.CUSTOMER_KYC + customerKyc.getKycDetailsId(), updateParams,
				CustomerKyc.class);
	}

	public CustomerKyc save(CustomerKyc customerKyc) {
		return webClient.saveCore(CoreConstants.CUSTOMER_KYC, customerKyc, CustomerKyc.class);
	}
}
