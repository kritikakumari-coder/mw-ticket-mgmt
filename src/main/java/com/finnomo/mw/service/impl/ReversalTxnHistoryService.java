package com.finnomo.mw.service.impl;

import java.sql.Timestamp;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.enums.TransactionAction;
import com.finnomo.mw.core.enums.TransactionStatus;
import com.finnomo.mw.core.enums.TransactionSubType;
import com.finnomo.mw.core.model.PayerPayee;
import com.finnomo.mw.core.model.PayerPayeeBuilder;
import com.finnomo.mw.core.model.ReversalTransactionHistory;
import com.finnomo.mw.core.model.TransactionHistory;
import com.finnomo.mw.core.model.TransactionHistoryBuilder;
import com.finnomo.mw.enums.Channel;
import com.finnomo.mw.enums.TransactionType;
import com.finnomo.mw.exception.WebClientException;
import com.finnomo.mw.utility.AmountUtility;
import com.finnomo.mw.utility.DynamicIdGeneration;
import com.finnomo.mw.utility.IdGeneration;
import com.finnomo.mw.utility.Utility;

import lombok.extern.slf4j.Slf4j;

/**
 * @author sagar.kalra
 */

@Service
@Slf4j
public class ReversalTxnHistoryService {
	@Autowired
	private DynamicIdGeneration idGeneration;

	public ReversalTransactionHistory buildReversalTxnHistory(HttpServletRequest request,
			TransactionHistory txnHistory) {
		ReversalTransactionHistory reversalTransactionHistory = new ReversalTransactionHistory();
		try {
			log.info("build Reversal Txn History");
			Channel channel = Utility.getChannel(request);
			PayerPayee payerPayeeParams = PayerPayeeBuilder.buildReversalPayerPayee(txnHistory);
			Double actualAmount = txnHistory.getTransactionAmount();
			Double fee = txnHistory.getTransactionFee();
			Double balance = txnHistory.getCustomerClosingBalance();
			Double totalAmount = AmountUtility.calculateTotalAmount(actualAmount, fee, 0.0, 0.0);
			String txnId = idGeneration.getTransactionId();

			TransactionType txnType = txnHistory.getTransactionType().getReversalTxnType();

			TransactionHistory childTxnHistory = TransactionHistoryBuilder
					.setRequiredParams(payerPayeeParams, txnHistory.getCustomerId(), txnId, balance, actualAmount,
							txnType, txnHistory.getRequestId())
					.setTransactionTotalAmount(totalAmount).setTransactionFee(fee)
					.setTransactionAction(TransactionAction.CREDIT)
					.setTransactionDateTime(new Timestamp(System.currentTimeMillis()))
					.setTransactionStatus(txnHistory.getTransactionStatus()).setChannel(channel)
					.setPurposeOfTransaction("Transaction Reversal").build();

			childTxnHistory.setPayeeAmount(actualAmount);
			childTxnHistory.setTransactionSubType(TransactionSubType.REVERSAL);
			childTxnHistory.setCreditStatus(TransactionStatus.PENDING);
			childTxnHistory.setReferenceNum(txnHistory.getReferenceNum());
			childTxnHistory.setParentTransactionId(txnHistory.getTransactionId());
			childTxnHistory.setNar1ReferenceNum(txnHistory.getNar1ReferenceNum());
			childTxnHistory.setNar2ReferenceNum(txnHistory.getNar2ReferenceNum());
			childTxnHistory.setNar3ReferenceNum(txnHistory.getNar3ReferenceNum());
			childTxnHistory.setNar4ReferenceNum(txnHistory.getNar4ReferenceNum());
			childTxnHistory.setNar5ReferenceNum(txnHistory.getNar5ReferenceNum());
			childTxnHistory.setNar6ReferenceNum(txnHistory.getNar6ReferenceNum());
			childTxnHistory.setNar7ReferenceNum(txnHistory.getNar7ReferenceNum());
			childTxnHistory.setNar8ReferenceNum(txnHistory.getNar8ReferenceNum());
			childTxnHistory.setNar9ReferenceNum(txnHistory.getNar9ReferenceNum());
			childTxnHistory.setNar10ReferenceNum(txnHistory.getNar10ReferenceNum());
			childTxnHistory.setCostEquivalentAmount(txnHistory.getCostEquivalentAmount());
			childTxnHistory.setVodafoneComission(txnHistory.getVodafoneComission());
			childTxnHistory.setVendorComission(txnHistory.getVendorComission());
			childTxnHistory.setFxCurrency(txnHistory.getFxCurrency());
			childTxnHistory.setFxGainAmount(txnHistory.getFxGainAmount());
			childTxnHistory.setFxGainExchangeRate(txnHistory.getFxGainExchangeRate());
			childTxnHistory.setFxGainVendorCommission(txnHistory.getFxGainVendorCommission());
			childTxnHistory.setFxGainVodafoneCommission(txnHistory.getFxGainVodafoneCommission());

			BeanUtils.copyProperties(childTxnHistory, reversalTransactionHistory);

			log.info("ReversalTxnHIstory :{} ", reversalTransactionHistory);
			return reversalTransactionHistory;

		} catch (Exception e) {
			log.error("Error in buildReversalTxnHistory: {}, {}", e.getMessage(), ExceptionUtils.getStackTrace(e));
			throw new WebClientException(e.getMessage());
		}
	}

}
