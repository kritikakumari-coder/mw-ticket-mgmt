package com.finnomo.mw.core.repo;

import static com.finnomo.mw.constants.ApplicationConstants.FORWARD_SLASH;

import java.util.Arrays;
import java.util.List;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.finnomo.mw.core.model.CommissionSettlementHistory;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.utility.SearchCriteria;
import com.finnomo.mw.utility.SearchCriteria.SearchOperation;
import com.finnomo.mw.utility.WebClientUtility;

@Service
public class CommissionSettlementHistoryRepository {

	@Value("${core.internal.payment.url}")
	private String coreInternalPaymentUrl;

	@Autowired
	private WebClientUtility webClient;

	public static final String COMMISSION_SETTLEMENT_HISTORY = "/commission-settlement-history";
	private static final String TICKET_ID = "ticketId";

	private String commissionSettlementHistoryBaseUrl;

	@PostConstruct
	public void initilize() {
		commissionSettlementHistoryBaseUrl = coreInternalPaymentUrl.concat(COMMISSION_SETTLEMENT_HISTORY);
	}

	public CommissionSettlementHistory saveAndFlush(CommissionSettlementHistory commissionSettlementHistory) {
		ResponseDTO responseDTO = webClient.callCorePost(commissionSettlementHistoryBaseUrl,
				commissionSettlementHistory, null);
		return webClient.getFirstInstance(responseDTO, CommissionSettlementHistory.class);
	}

	public CommissionSettlementHistory findByTicketId(String ticketId) {

		List<SearchCriteria> criterias = Arrays.asList(new SearchCriteria(TICKET_ID, ticketId, SearchOperation.EQUAL));

		ResponseDTO responseDTO = webClient.getDataFromCoreWithCriteria(coreInternalPaymentUrl,
				COMMISSION_SETTLEMENT_HISTORY + FORWARD_SLASH, criterias, null);
		return webClient.getFirstInstance(responseDTO, CommissionSettlementHistory.class);
	}

}
