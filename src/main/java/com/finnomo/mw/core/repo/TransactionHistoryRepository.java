package com.finnomo.mw.core.repo;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.finnomo.mw.core.enums.TransactionAction;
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
	public static final String TRANSACTION_ACTION = "transactionAction";
	public static final String TICKET_NUM = "ticketNum";
	public static final String TRANSACTION_DATE_TIME = "transactionDateTime";

	private String transactionHistoryBaseUrl;

	@PostConstruct
	public void initialize() {
		transactionHistoryBaseUrl = coreInternalPaymentUrl.concat(TRANSACTION_HISTORY).concat("/");
	}

	public TransactionHistory findFirstByTransactionId(String transactionId) {
		List<SearchCriteria> criterias = Arrays
				.asList(new SearchCriteria(TRANSACTION_ID, transactionId, SearchOperation.EQUAL));
		Map<String, Object> queryParams = new HashMap<>();
		queryParams.put(WebClientUtility.SORT, TRANSACTION_DATE_TIME + "," + WebClientUtility.ASC);
		ResponseDTO responseDTO = webClient.getTransactionHistoryDataFromCoreWithCriteria(coreInternalPaymentUrl,
				TRANSACTION_HISTORY.concat("/"), criterias,
				queryParams);
		return webClient.getFirstInstance(responseDTO, TransactionHistory.class);
	}

	public TransactionHistory save(TransactionHistory transactionHistory) {

	    ResponseDTO responseDTO = webClient.callCorePost(transactionHistoryBaseUrl.concat(SAVE), transactionHistory,
				null);
		return webClient.getFirstInstance(responseDTO, TransactionHistory.class);
	}

	public TransactionHistory findFirstByTransactionIdAndTransactionAction(String transactionId, TransactionAction transactionAction) {
		List<SearchCriteria> criterias = Arrays
				.asList(new SearchCriteria(TRANSACTION_ID, transactionId, SearchOperation.EQUAL),
						new SearchCriteria(TRANSACTION_ACTION, transactionAction, SearchOperation.EQUAL));

		ResponseDTO responseDTO = webClient.callCorePost(transactionHistoryBaseUrl, criterias, null);
		return webClient.getFirstInstance(responseDTO, TransactionHistory.class);
	}

	public TransactionHistory findFirstByTicketId(String ticketId) {
		List<SearchCriteria> criterias = Arrays
				.asList(new SearchCriteria(TICKET_NUM, ticketId, SearchOperation.EQUAL));

		ResponseDTO responseDTO = webClient.callCorePost(transactionHistoryBaseUrl, criterias, null);
		return webClient.getFirstInstance(responseDTO, TransactionHistory.class);
	}


}
