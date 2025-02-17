package com.finnomo.mw.service.impl;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import com.finnomo.mw.dto.ReversalDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.ReversalTransactionHistory;
import com.finnomo.mw.core.model.TransactionHistory;
import com.finnomo.mw.dto.CompleteTransactionHistoryDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.WebClientUtility;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.util.DefaultUriBuilderFactory;

/**
 * @author sagar.kalra
 */

@Service
@Slf4j
public class PaymentService {

	private static final int COMPLETE_FAILURE = 22222;
	private static final int MARK_UNSETTLE = 33333;

	@Autowired
	private WebClientUtility webClient;

	@Value("${core.internal.payment.url}")
	private String coreInternalPaymentUrl;

	@Value("${mw.payment.url}")
	private String mwPaymentUrl;

	public static final String INITIATE_TRANSACTION = "/initiateTransaction";
	public static final String COMPLETE_TRANSACTION = "/completeTransaction";
	public static final String PAYMENT_REVERSAL_TICKET = "/reversal-ticket";

	public ResponseDTO initiatePayment(HttpServletRequest request, TransactionHistory transactionHistory) {
		ResponseDTO responseDTO = webClient.callCorePost(coreInternalPaymentUrl.concat(INITIATE_TRANSACTION),
				transactionHistory, getPassingHeaders(request));
		if (responseDTO.getStatusCode() == ResponseCodeConstants.SUCCESS_CODE)
			responseDTO.setData(webClient.getFirstInstance(responseDTO, TransactionHistory.class));
		return responseDTO;
	}

	public ResponseDTO chargeBack(HttpServletRequest request, TransactionHistory payerTransactionHistory,
			TransactionHistory payeeTransactionHistory, TransactionHistory payeeCashBackTxnHistory) {
		return callCompleteTransactionApi(request, payerTransactionHistory, payeeTransactionHistory,
				payeeCashBackTxnHistory, COMPLETE_FAILURE);
	}
	
	public ResponseDTO chargeBackInUnSettle(HttpServletRequest request, TransactionHistory payerTransactionHistory,
			TransactionHistory payeeTransactionHistory, TransactionHistory payeeCashBackTxnHistory) {
		return callCompleteTransactionApi(request, payerTransactionHistory, payeeTransactionHistory,
				payeeCashBackTxnHistory, MARK_UNSETTLE);
	}

	public ResponseDTO completePayment(HttpServletRequest request, TransactionHistory payerTransactionHistory,
			TransactionHistory payeeTransactionHistory, TransactionHistory payeeCashBackTxnHistory) {
		return callCompleteTransactionApi(request, payerTransactionHistory, payeeTransactionHistory,
				payeeCashBackTxnHistory, 0);
	}

	public ResponseDTO completePaymentSuccess(HttpServletRequest request, TransactionHistory payerTransactionHistory,
			TransactionHistory payeeTransactionHistory, TransactionHistory payeeCashBackTxnHistory) {
		return callCompleteTransactionApi(request, payerTransactionHistory, payeeTransactionHistory,
				payeeCashBackTxnHistory, ResponseCodeConstants.SUCCESS_CODE);
	}

	private ResponseDTO callCompleteTransactionApi(HttpServletRequest request,
			TransactionHistory payerTransactionHistory, TransactionHistory payeeTransactionHistory,
			TransactionHistory payeeCashBackTxnHistory, int statusCode) {
		CompleteTransactionHistoryDTO completeTransactionHistoryDTO = CompleteTransactionHistoryDTO.builder()
				.payerTransactionHistory(payerTransactionHistory).payeeTransactionHistory(payeeTransactionHistory)
				.payeeCashBackTxnHistory(payeeCashBackTxnHistory).statusCode(statusCode).build();
		ResponseDTO responseDTO = webClient.callCorePost(coreInternalPaymentUrl.concat(COMPLETE_TRANSACTION),
				completeTransactionHistoryDTO, getPassingHeaders(request));
		if (responseDTO.getStatusCode() == ResponseCodeConstants.SUCCESS_CODE)
			responseDTO.setData(webClient.getFirstInstance(responseDTO, CompleteTransactionHistoryDTO.class));
		return responseDTO;
	}

	private Map<String, String> getPassingHeaders(HttpServletRequest request) {
		Map<String, String> passingHeaders = new HashMap<>();
		passingHeaders.put(ApplicationConstants.CHANNEL, Utility.getChannel(request).name());
		passingHeaders.put(ApplicationConstants.CUSTOMER_ID, String.valueOf(Utility.getCustomerId(request)));
		passingHeaders.put(ApplicationConstants.REQUEST_ID, String.valueOf(Utility.getRequestId(request)));
		passingHeaders.put(ApplicationConstants.CORRELATION_ID, String.valueOf(Utility.getRequestId(request)));
		return passingHeaders;
	}

	public ResponseDTO reversalTxn(HttpServletRequest request, ReversalDto reversalDto) {
		try {
			String token = request.getHeader(ApplicationConstants.X_CORRELATION_ID);
			String url = mwPaymentUrl + PAYMENT_REVERSAL_TICKET;
			log.info("hitting bank payment reversal API : {}, correlationID : {}", url, token);
			HttpHeaders headers = new HttpHeaders();
			headers.add(ApplicationConstants.REQUEST_ID, request.getHeader(ApplicationConstants.REQUEST_ID));
			return webClient.callMwPayment(coreInternalPaymentUrl.concat(COMPLETE_TRANSACTION),
					reversalDto, getPassingHeaders(request));
		} catch (Exception e) {
			log.info("Exception caught in bank payment reversal, exception: {}", e.getMessage());
		}
		return null;

	}
}