package com.finnomo.mw.core.repo;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.APIConstants;
import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.core.model.TransactionHistory;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.utility.SearchCriteria;
import com.finnomo.mw.utility.SearchCriteria.SearchOperation;
import com.finnomo.mw.utility.WebClientUtility;

/**
 * @author sagar.kalra
 */

@Service
public class TransactionHistoryRepository {

	@Autowired
	private WebClientUtility webClient;

	@Value("${core.internal.payment.url}")
	private String coreInternalPaymentUrl;

	public static final String TRANSACTION_HISTORY = "/transaction-history";
	public static final String SAVE = "save";

	private static final String TRANSACTION_ID = "transactionId";

	private String transactionHistoryBaseUrl;

	@PostConstruct
	public void initialize() {
		transactionHistoryBaseUrl = coreInternalPaymentUrl.concat(TRANSACTION_HISTORY).concat("/");
	}

	public TransactionHistory findFirstByTransactionId(String transactionId) {
		List<SearchCriteria> criterias = Arrays
				.asList(new SearchCriteria(TRANSACTION_ID, transactionId, SearchOperation.EQUAL));

		ResponseDTO responseDTO = webClient.callCorePost(transactionHistoryBaseUrl, criterias, null);
		return webClient.getFirstInstance(responseDTO, TransactionHistory.class);
	}

	public TransactionHistory save(TransactionHistory transactionHistory) {

	    ResponseDTO responseDTO = webClient.callCorePost(transactionHistoryBaseUrl.concat(SAVE), transactionHistory,
				null);
		return webClient.getFirstInstance(responseDTO, TransactionHistory.class);
	}

	public ResponseDTO update(String txnId, Map<String, Object> hm) {

		return webClient.updateCore(TRANSACTION_HISTORY.concat(APIConstants.UPDATE)
				.concat(ApplicationConstants.FORWARD_SLASH).concat(txnId), hm, ResponseDTO.class);

	}

}
