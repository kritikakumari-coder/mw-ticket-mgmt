package com.finnomo.mw.core.repo;

import java.util.Arrays;
import java.util.List;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.finnomo.mw.core.model.ReversalTransactionHistory;
import com.finnomo.mw.dto.InitiateTransactionReversalDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.utility.SearchCriteria;
import com.finnomo.mw.utility.SearchCriteria.SearchOperation;
import com.finnomo.mw.utility.WebClientUtility;

import lombok.extern.slf4j.Slf4j;

/**
 * @author sagar.kalra
 */
@Slf4j
@Service
public class ReversalTransactionHistoryRepository {

	@Value("${core.internal.payment.url}")
	private String coreInternalPaymentUrl;

	public static final String REVERSAL_TRANSACTION = "/reversal-transaction";
	public static final String SAVE = "save";
	public static final String INITIATE = "/initiate";
	@Autowired
	private WebClientUtility webClient;

	private static final String PARENT_TRANSACTION_ID = "parentTransactionId";
	private static final String TRANSACTION_ID = "parentTransactionId";
	private static final String REV_TRANSACTION_ID = "transactionId";

//	use this for all searchCriterias call
	private String reversalTransactionHistoryBaseUrl;

	@PostConstruct
	public void initialize() {
		reversalTransactionHistoryBaseUrl = coreInternalPaymentUrl.concat(REVERSAL_TRANSACTION).concat("/");
	}

	public ReversalTransactionHistory findFirstByParentTxnId(String parentTxnId) {
		List<SearchCriteria> criterias = Arrays
				.asList(new SearchCriteria(PARENT_TRANSACTION_ID, parentTxnId, SearchOperation.EQUAL));

		ResponseDTO responseDTO = webClient.callCorePost(reversalTransactionHistoryBaseUrl, criterias, null);
		return webClient.getFirstInstance(responseDTO, ReversalTransactionHistory.class);
	}

	public ReversalTransactionHistory saveReversalTransactionHistory(
			InitiateTransactionReversalDTO initiateTransactionReversalDTO) {
		ResponseDTO responseDTO = webClient.callCorePost(
				coreInternalPaymentUrl.concat(REVERSAL_TRANSACTION).concat(INITIATE), initiateTransactionReversalDTO,
				null);

		return webClient.getFirstInstance(responseDTO, ReversalTransactionHistory.class);
	}

	public void saveReversalTransactionHistory(ReversalTransactionHistory reversalTransactionHistory) {
		ResponseDTO responseDTO = webClient.callCorePost(reversalTransactionHistoryBaseUrl.concat(SAVE),
				reversalTransactionHistory, null);
		log.info("Saved reversal txn history, dto:{}: " + responseDTO);
	}
	
	public ReversalTransactionHistory findFirstByTransactionId(String txnId) {
		List<SearchCriteria> criterias = Arrays
				.asList(new SearchCriteria(TRANSACTION_ID, txnId, SearchOperation.EQUAL));

		ResponseDTO responseDTO = webClient.callCorePost(reversalTransactionHistoryBaseUrl, criterias, null);
		return webClient.getFirstInstance(responseDTO, ReversalTransactionHistory.class);
	}

	public ReversalTransactionHistory findFirstByReversalTransactionId(String txnId) {
		List<SearchCriteria> criterias = Arrays
				.asList(new SearchCriteria(REV_TRANSACTION_ID, txnId, SearchOperation.EQUAL));

		ResponseDTO responseDTO = webClient.callCorePost(reversalTransactionHistoryBaseUrl, criterias, null);
		return webClient.getFirstInstance(responseDTO, ReversalTransactionHistory.class);
	}

}
