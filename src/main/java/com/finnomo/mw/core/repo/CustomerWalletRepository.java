package com.finnomo.mw.core.repo;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.finnomo.mw.core.model.CustomerWallet;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.utility.SearchCriteria;
import com.finnomo.mw.utility.SearchCriteria.SearchOperation;
import com.finnomo.mw.utility.WebClientUtility;

@Component
public class CustomerWalletRepository {
	
	public static final String CUSTOMER_WALLET = "/customer/wallet/";
	public static final String CUSTOMER_ID = "customerId";

	@Autowired
	private WebClientUtility webClient;

	public CustomerWallet findByCustomerId(Long customerId) {
		List<SearchCriteria> criterias = Arrays
				.asList(new SearchCriteria(CUSTOMER_ID, customerId, SearchOperation.EQUAL));

		ResponseDTO responseDto = webClient.getDataFromCoreWithCriteria(CUSTOMER_WALLET, criterias, null);

		return webClient.getFirstInstance(responseDto, CustomerWallet.class);

	}
}
