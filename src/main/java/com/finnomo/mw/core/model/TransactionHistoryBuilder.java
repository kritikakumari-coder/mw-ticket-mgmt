package com.finnomo.mw.core.model;

import java.sql.Timestamp;

import com.finnomo.mw.core.enums.SettlementStatus;
import com.finnomo.mw.core.enums.TransactionAction;
import com.finnomo.mw.core.enums.TransactionStatus;
import com.finnomo.mw.core.enums.TransactionSubType;
import com.finnomo.mw.core.model.TransactionHistory.TransactionPurpose;
import com.finnomo.mw.enums.Channel;
import com.finnomo.mw.enums.TransactionType;

/**
 * @author sagar.kalra
 */

public class TransactionHistoryBuilder {

	private TransactionHistoryBuilder() {
	}

	public static class TransactionHistoryParams {

		private Long payerWalletId;
		private Long payerCustomerId;
		private String payerName;
		private String payerMobileNo;
		private String payerAccountNumber;
		private String payerBankName;
		private String payerAliasName;
		private Long payeeCustomerId;
		private Long payeeWalletId;
		private String payeeAccountNumber;
		private String payeeName;
		private String parentTransactionId;
		private String payeeCountryName;
		private String payeeMobileNum;
		private String payeeBankName;
		private String payeeBankCode;
		private Double payeeAmount;
		private String transactionId;
		private String referenceNum;
		private TransactionType transactionType;
		private TransactionStatus transactionStatus;
		private TransactionAction transactionAction;
		private String transactionStatusRemarks;
		private Double customerClosingBalance;
		private Double transactionAmount;
		private Double transactionComission;
		private Double transactionFee;
		private Double transactionTax;
		private Double transactionTotalAmount;
		private String purposeOfTransaction;
		private TransactionPurpose purpose;
		private Long requestId;
		private String nar1ReferenceNum;
		private String nar2ReferenceNum;
		private String nar3ReferenceNum;
		private String nar4ReferenceNum;
		private String nar5ReferenceNum;
		private String nar6ReferenceNum;
		private String nar7ReferenceNum;
		private String nar8ReferenceNum;
		private String nar9ReferenceNum;
		private String nar10ReferenceNum;
		private Timestamp transactionDateTime;
		private Timestamp updatedTimestamp;

		private String payerBankCode;
		private String payerCountryName;
		private Channel channel;
		private TransactionSubType transactionSubType;
		private Long customerId;
		private String paymentCode;

		public String getPaymentCode() {
			return paymentCode;
		}

		public void setPaymentCode(String paymentCode) {
			this.paymentCode = paymentCode;
		}

		public Long getCustomerId() {
			return customerId;
		}

		public String getPayerBankCode() {
			return payerBankCode;
		}

		public String getPayerCountryName() {
			return payerCountryName;
		}

		public Long getPayerWalletId() {
			return payerWalletId;
		}

		public Long getPayerCustomerId() {
			return payerCustomerId;
		}

		public String getPayerName() {
			return payerName;
		}

		public String getPayerMobileNo() {
			return payerMobileNo;
		}

		public String getPayerAccountNumber() {
			return payerAccountNumber;
		}

		public String getPayerBankName() {
			return payerBankName;
		}

		public String getPayerAliasName() {
			return payerAliasName;
		}

		public Long getPayeeCustomerId() {
			return payeeCustomerId;
		}

		public Long getPayeeWalletId() {
			return payeeWalletId;
		}

		public String getPayeeAccountNumber() {
			return payeeAccountNumber;
		}

		public String getPayeeName() {
			return payeeName;
		}

		public String getParentTransactionId() {
			return parentTransactionId;
		}

		public String getPayeeCountryName() {
			return payeeCountryName;
		}

		public String getPayeeMobileNum() {
			return payeeMobileNum;
		}

		public String getPayeeBankName() {
			return payeeBankName;
		}

		public String getPayeeBankCode() {
			return payeeBankCode;
		}

		public Double getPayeeAmount() {
			return payeeAmount;
		}

		public String getTransactionId() {
			return transactionId;
		}

		public String getReferenceNum() {
			return referenceNum;
		}

		public TransactionType getTransactionType() {
			return transactionType;
		}

		public TransactionStatus getTransactionStatus() {
			return transactionStatus;
		}

		public TransactionAction getTransactionAction() {
			return transactionAction;
		}

		public String getTransactionStatusRemarks() {
			return transactionStatusRemarks;
		}

		public Double getCustomerClosingBalance() {
			return customerClosingBalance;
		}

		public Double getTransactionAmount() {
			return transactionAmount;
		}

		public Double getTransactionComission() {
			return transactionComission;
		}

		public Double getTransactionFee() {
			return transactionFee;
		}

		public Double getTransactionTax() {
			return transactionTax;
		}

		public Double getTransactionTotalAmount() {
			return transactionTotalAmount;
		}

		public String getPurposeOfTransaction() {
			return purposeOfTransaction;
		}

		public TransactionPurpose getPurpose() {
			return purpose;
		}

		public Long getRequestId() {
			return requestId;
		}

		public String getNar1ReferenceNum() {
			return nar1ReferenceNum;
		}

		public String getNar2ReferenceNum() {
			return nar2ReferenceNum;
		}

		public String getNar3ReferenceNum() {
			return nar3ReferenceNum;
		}

		public String getNar4ReferenceNum() {
			return nar4ReferenceNum;
		}

		public String getNar5ReferenceNum() {
			return nar5ReferenceNum;
		}

		public String getNar6ReferenceNum() {
			return nar6ReferenceNum;
		}

		public String getNar7ReferenceNum() {
			return nar7ReferenceNum;
		}

		public String getNar8ReferenceNum() {
			return nar8ReferenceNum;
		}

		public String getNar9ReferenceNum() {
			return nar9ReferenceNum;
		}

		public String getNar10ReferenceNum() {
			return nar10ReferenceNum;
		}

		public Timestamp getTransactionDateTime() {
			return transactionDateTime;
		}

		public Timestamp getUpdatedTimestamp() {
			return updatedTimestamp;
		}

		public Channel getChannel() {
			return channel;
		}

		public TransactionHistoryParams setParentTransactionId(String parentTransactionId) {
			this.parentTransactionId = parentTransactionId;
			return this;
		}

		public TransactionHistoryParams setReferenceNum(String referenceNum) {
			this.referenceNum = referenceNum;
			return this;
		}

		public TransactionHistoryParams setPurpose(TransactionPurpose txnPurpose) {
			this.purpose = txnPurpose;
			return this;
		}

		public TransactionHistoryParams setTransactionStatus(TransactionStatus transactionStatus) {
			this.transactionStatus = transactionStatus;
			return this;
		}

		public TransactionHistoryParams setTransactionAction(TransactionAction transactionAction) {
			this.transactionAction = transactionAction;
			return this;
		}

		public TransactionHistoryParams setTransactionStatusRemarks(String transactionStatusRemarks) {
			this.transactionStatusRemarks = transactionStatusRemarks;
			return this;
		}

		public TransactionHistoryParams setTransactionComission(Double transactionComission) {
			this.transactionComission = transactionComission;
			return this;
		}

		public TransactionHistoryParams setTransactionFee(Double transactionFee) {
			this.transactionFee = transactionFee;
			return this;
		}

		public TransactionHistoryParams setTransactionTax(Double transactionTax) {
			this.transactionTax = transactionTax;
			return this;
		}

		public TransactionHistoryParams setTransactionTotalAmount(Double transactionTotalAmount) {
			this.transactionTotalAmount = transactionTotalAmount;
			return this;
		}

		public TransactionHistoryParams setTransactionAmount(Double transactionAmount) {
			this.transactionAmount = transactionAmount;
			return this;
		}

		public TransactionHistoryParams setPurposeOfTransaction(String purposeOfTransaction) {
			this.purposeOfTransaction = purposeOfTransaction;
			return this;
		}

		public TransactionHistoryParams setChannel(Channel channel) {
			this.channel = channel;
			return this;
		}

		public TransactionHistoryParams setTransactionDateTime(Timestamp transactionDateTime) {
			this.transactionDateTime = transactionDateTime;
			return this;
		}

		public TransactionHistoryParams setUpdatedTimestamp(Timestamp updatedTimestamp) {
			this.updatedTimestamp = updatedTimestamp;
			return this;
		}

		public TransactionHistoryParams setTransactionSubType(TransactionSubType transactionSubType) {
			this.transactionSubType = transactionSubType;
			return this;
		}

		TransactionHistoryParams(PayerPayee params, String transactionId, Long customerId,
				Double customerClosingBalance, Double transactionAmount, TransactionType txnType, Long requestId) {
			this.transactionId = transactionId;
			this.customerId = customerId;
			this.customerClosingBalance = customerClosingBalance;
			this.transactionAmount = transactionAmount;
			this.transactionType = txnType;
			this.requestId = requestId;

			this.payerWalletId = params.getPayerWalletId();
			this.payerCustomerId = params.getPayerCustomerId();
			this.payerName = params.getPayerName();
			this.payerMobileNo = params.getPayerMobileNo();
			this.payerAccountNumber = params.getPayerAccountNumber();
			this.payerBankName = params.getPayerBankName();
			this.payerAliasName = params.getPayerAliasName();
			this.payerBankCode = params.getPayerBankCode();
			this.payerCountryName = params.getPayerCountryName();

			this.payeeWalletId = params.getPayeeWalletId();
			this.payeeAccountNumber = params.getPayeeAccountNumber();
			this.payeeAmount = params.getPayeeAmount();
			this.payeeCustomerId = params.getPayeeCustomerId();
			this.payeeCountryName = params.getPayeeCountryName();
			this.payeeBankName = params.getPayeeBankName();
			this.payeeBankCode = params.getPayeeBankCode();
			this.payeeMobileNum = params.getPayeeMobileNum();
			this.payeeName = params.getPayeeName();
		}

		public TransactionHistory build() {
			return buildTransactionHistory(this);
		}

		public TransactionSubType getTransactionSubType() {
			return transactionSubType;
		}

	}

	public static TransactionHistoryParams setRequiredParams(PayerPayee params, Long customerId, String transactionId,
			Double customerClosingBalance, Double transactionAmount, TransactionType txnType, Long requestId) {
		return new TransactionHistoryParams(params, transactionId, customerId, customerClosingBalance,
				transactionAmount, txnType, requestId);
	}

	static TransactionHistory buildTransactionHistory(TransactionHistoryParams params) {

		TransactionHistory txnHistory = new TransactionHistory();
		txnHistory.setParentTransactionId(params.getParentTransactionId());
		txnHistory.setTransactionId(params.getTransactionId());
		txnHistory.setCustomerId(params.getCustomerId());
		txnHistory.setPayerCustomerId(params.getPayerCustomerId());
		txnHistory.setTransactionAmount(params.getTransactionAmount());
		txnHistory.setPurpose(params.getPurpose());
		txnHistory.setRequestId(params.getRequestId());
		txnHistory.setCustomerClosingBalance(params.getCustomerClosingBalance());

		txnHistory.setPayerWalletId(params.getPayerWalletId());
		txnHistory.setPayerCustomerId(params.getPayerCustomerId());
		txnHistory.setPayerName(params.getPayerName());
		txnHistory.setPayerMobileNo(params.payerMobileNo);
		txnHistory.setPayerAccountNumber(params.getPayerAccountNumber());
		txnHistory.setPayerBankName(params.getPayerBankName());
		txnHistory.setPayerBankCode(params.getPayerBankCode());
		txnHistory.setPayerAliasName(params.getPayerAliasName());
		txnHistory.setPayerCountryName(params.getPayerCountryName());

		txnHistory.setPayeeWalletId(params.getPayeeWalletId());
		txnHistory.setPayeeAccountNumber(params.getPayeeAccountNumber());
		txnHistory.setPayeeAmount(params.getPayeeAmount());
		txnHistory.setPayeeCustomerId(params.getPayeeCustomerId());
		txnHistory.setPayeeCountryName(params.getPayeeCountryName());
		txnHistory.setPayeeBankName(params.getPayeeBankName());
		txnHistory.setPayeeBankCode(params.getPayeeBankCode());
		txnHistory.setPayeeMobileNum(params.getPayeeMobileNum());
		txnHistory.setPayeeName(params.getPayeeName());

		txnHistory.setPurpose(params.getPurpose());
		txnHistory.setPurposeOfTransaction(params.getPurposeOfTransaction());
		txnHistory.setReferenceNum(params.getReferenceNum());
		txnHistory.setTransactionComission(params.getTransactionComission());
		txnHistory.setTransactionFee(params.getTransactionFee());
		txnHistory.setTransactionStatus(params.getTransactionStatus());
		txnHistory.setTransactionStatusRemarks(params.getTransactionStatusRemarks());
		txnHistory.setTransactionAction(params.getTransactionAction());
		txnHistory.setTransactionTotalAmount(params.getTransactionTotalAmount());
		txnHistory.setTransactionTax(params.getTransactionTax());
		txnHistory.setTransactionType(params.getTransactionType());
		txnHistory.setVodaSettlementStatus(SettlementStatus.PENDING);
		txnHistory.setVendorSettlementStatus(SettlementStatus.SUCCESS);
		txnHistory.setChannel(params.getChannel());
		txnHistory.setTransactionSubType(params.getTransactionSubType());
		txnHistory.setFavTxn(false);
		txnHistory.setIsOTPVerified(false);
		txnHistory.setTransactionDateTime(params.getTransactionDateTime());

		return txnHistory;
	}

}
