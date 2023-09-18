package com.finnomo.mw.core.model;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.core.enums.BusinessWalletType;
import com.finnomo.mw.enums.TransactionType;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * @author sagar.kalra
 */

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class PayerPayeeBuilder {

	public static PayerPayee buildReversalPayerPayee(TransactionHistory txnHistory) {
		
		PayerPayee payerPayee = new PayerPayee();
		payerPayee.setPayeeWalletId(txnHistory.getPayerWalletId());
		payerPayee.setPayeeCountryName(txnHistory.getPayerCountryName());
		payerPayee.setPayeeBankCode(txnHistory.getPayerBankCode());
		payerPayee.setPayeeBankName(txnHistory.getPayerBankName());
		payerPayee.setPayeeMobileNum(txnHistory.getPayerMobileNo());
		payerPayee.setPayeeCustomerId(txnHistory.getPayerCustomerId());
		payerPayee.setPayeeName(txnHistory.getPayerName());

		payerPayee.setPayerWalletId(txnHistory.getPayeeWalletId());
		payerPayee.setPayerCountryName(txnHistory.getPayeeCountryName());
		payerPayee.setPayerBankCode(txnHistory.getPayeeBankCode());
		payerPayee.setPayerBankName(txnHistory.getPayeeBankName());
		payerPayee.setPayerMobileNo(txnHistory.getPayeeMobileNum());
		payerPayee.setPayerCustomerId(txnHistory.getPayeeCustomerId());
		payerPayee.setPayerName(txnHistory.getPayeeName());

		if (txnHistory.getTransactionType().equals(TransactionType.REMITTANCE)) {
			if (ApplicationConstants.CB.equals(txnHistory.getNar4ReferenceNum())) {
				payerPayee.setPayerWalletId(BusinessWalletType.REMITTANCE.getBusinessWalletId());
				payerPayee.setPayerName(ApplicationConstants.CB);
			}
			if (ApplicationConstants.GE.equals(txnHistory.getNar4ReferenceNum())) {
				payerPayee.setPayerWalletId(BusinessWalletType.REMITTANCE.getBusinessWalletId());
				payerPayee.setPayerName(ApplicationConstants.GE);
			}
		}

		if (txnHistory.getTransactionType().equals(TransactionType.PEERTOBANK_TRANSFER)
				|| txnHistory.getTransactionType().equals(TransactionType.BANK_CASHOUT)) {
			payerPayee.setPayerWalletId(BusinessWalletType.PEER_TO_BANK.getBusinessWalletId());
			payerPayee.setPayerName(ApplicationConstants.CB);

		}
		if (txnHistory.getTransactionType().equals(TransactionType.PEERTOPEER_INWARD_TRANSFER)
				|| txnHistory.getTransactionType().equals(TransactionType.PEERTOPEER_INWARD_TRANSFER_REVERSAL)) {
			payerPayee.setPayerWalletId(BusinessWalletType.P2P_OFFUS_WALLET.getBusinessWalletId());
			payerPayee.setPayerName(txnHistory.getPayeeName());

		}
		if (txnHistory.getTransactionType().equals(TransactionType.ATM_CASHIN)) {
			payerPayee.setPayeeWalletId(txnHistory.getPayeeWalletId());
			payerPayee.setPayeeCountryName(txnHistory.getPayeeCountryName());
			payerPayee.setPayeeBankCode(txnHistory.getPayeeBankCode());
			payerPayee.setPayeeBankName(txnHistory.getPayeeBankName());
			payerPayee.setPayeeMobileNum(txnHistory.getPayeeMobileNum());
			payerPayee.setPayeeCustomerId(txnHistory.getPayeeCustomerId());
			payerPayee.setPayeeName(txnHistory.getPayeeName());

			payerPayee.setPayerWalletId(BusinessWalletType.EXTERNAL.getBusinessWalletId());
			payerPayee.setPayerCountryName(null);
			payerPayee.setPayerBankCode(null);
			payerPayee.setPayerBankName(null);
			payerPayee.setPayerMobileNo(null);
			payerPayee.setPayerCustomerId(null);
			payerPayee.setPayerName(BusinessWalletType.EXTERNAL.name());
		}

		return payerPayee;
	}

}
