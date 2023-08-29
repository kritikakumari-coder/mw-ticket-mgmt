package com.finnomo.mw.core.model;

import java.sql.Timestamp;

import com.finnomo.mw.core.enums.SettlementStatus;
import com.finnomo.mw.core.enums.TransactionAction;
import com.finnomo.mw.core.enums.TransactionStatus;
import com.finnomo.mw.core.enums.TransactionSubStatus;
import com.finnomo.mw.core.enums.TransactionSubType;
import com.finnomo.mw.core.model.CustomerProfile.ThirdPartyStatus;
import com.finnomo.mw.dto.TransactionHistoryDataObject;
import com.finnomo.mw.enums.Channel;
import com.finnomo.mw.enums.TransactionType;
import com.finnomo.mw.utility.AmountUtility;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * @author sagar.kalra
 */

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionHistory extends PayerPayee {

	public enum TransactionPurpose {

	}

	private Long transactionHistoryId;
	private Long customerId;
	private String transactionId;
	private String referenceNum;
	private TransactionType transactionType;
	private TransactionSubType transactionSubType;
	private TransactionStatus transactionStatus;
	private TransactionSubStatus transactionSubStatus;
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
	private Channel channel;
	private Boolean favTxn;
	private TransactionStatus creditStatus;
	private TransactionStatus debitStatus;
	private Double vodafoneComission;
	private Double vendorComission;
	private SettlementStatus vodaSettlementStatus;
	private SettlementStatus vendorSettlementStatus;
	private Timestamp settlementTimestamp;
	private Timestamp vodaSettlementTimestamp;
	private String vendorSettlementId;
	private String vodaSettlementId;
	private Boolean isOTPVerified;
	private String bankCommSettlementRef;
	private String vodaCommSettlementRef;
	private String fxGainExchangeRate;
	private Double fxGainAmount;
	private Double fxGainVodafoneCommission;
	private Double fxGainVendorCommission;
	private String fxCurrency;
	private Double costEquivalentAmount;
	private Double taxCharge;
	private String ticketNum;
	private String customerTrustedDeviceid;
	private String deviceLocation;
	private Timestamp transactionStatusDateTime;
	private String reversalTicketNum;
	private String cashPickupPin;
	private Boolean isDeregistered;
	private String merchantPaymentCode;
	private ThirdPartyStatus amlStatus;
	private ThirdPartyStatus qcbStatus;
	private Timestamp amlCheckDateTime;
	private Timestamp qcbCheckDateTime;
	private String customerComment;
	private Long cashbackId;

	public TransactionHistoryDataObject buildTransactionHistoryDataObject() {
		TransactionHistoryDataObject transactionHistoryDataObject = new TransactionHistoryDataObject();

		switch (this.transactionType) {
		case CUSTOMER_CASHIN:
		case CUSTOMER_CASHOUT:
		case STORE_CASHIN:
		case STORE_CASHOUT:
			transactionHistoryDataObject.setStoreId(this.getNar1ReferenceNum());
			transactionHistoryDataObject.setAgentId(this.getPayerBankCode());
			transactionHistoryDataObject.setAgentName(this.getPayerBankName());
			break;
		case REMITTANCE:
		case REMITTANCE_GE:
		case REMITTANCE_CB:
			transactionHistoryDataObject.setBenCountryCodeType(this.getNar10ReferenceNum());
			break;
		case RECHARGE_PREPAID:
			transactionHistoryDataObject.setProductInfo(this.getNar1ReferenceNum());
			transactionHistoryDataObject.setBeneficiaryNumber(this.getNar2ReferenceNum());
			break;
		case RECHARGE_POSTPAID:
			transactionHistoryDataObject.setBeneficiaryNumber(this.getNar2ReferenceNum());
			transactionHistoryDataObject.setBeneficiaryQid(this.getNar3ReferenceNum());
			break;
		case PEER_TO_MERCHANT:
		case PEERTOPEER_TRANSFER:
			transactionHistoryDataObject.setReceiverId(this.getNar1ReferenceNum());
			transactionHistoryDataObject.setTerminalId(this.getNar2ReferenceNum());
			transactionHistoryDataObject.setPaymentMode(this.getNar3ReferenceNum());
			transactionHistoryDataObject.setQrCodeType(this.getNar4ReferenceNum());
			break;
		case ADD_MONEY:
			transactionHistoryDataObject.setMaskedCardNum(this.getNar1ReferenceNum());
			break;
		default:
			break;
		}

		if (TransactionType.PEERTOPEER_TRANSFER.equals(this.getTransactionType())
				|| TransactionType.PEER_TO_MERCHANT.equals(this.getTransactionType())) {
			transactionHistoryDataObject.setPaymentMode(this.getNar3ReferenceNum());
		} else {
			transactionHistoryDataObject.setPaymentMode(this.getNar5ReferenceNum());
		}

		transactionHistoryDataObject
				.setTransactionType(this.getTransactionType() != null ? this.getTransactionType().name() : "");
		transactionHistoryDataObject.setTransactionAction(this.getTransactionAction().name());
		transactionHistoryDataObject.setPayerMobileNo(this.getPayerMobileNo());
		transactionHistoryDataObject.setPayerName(this.getPayerName());
		transactionHistoryDataObject.setPayeeName(this.getPayeeName());
		transactionHistoryDataObject.setPayeeMobileNum(this.getPayeeMobileNum());
		transactionHistoryDataObject.setTransactionDateTime(
				this.getTransactionDateTime() != null ? this.getTransactionDateTime().getTime() : null);
		transactionHistoryDataObject.setPayeeCustomerId(this.getPayeeCustomerId());
		transactionHistoryDataObject
				.setTransactionTotalAmount(AmountUtility.convertAmount(this.getTransactionTotalAmount()));
		transactionHistoryDataObject.setTransactionAmount(AmountUtility.convertAmount(this.getTransactionAmount()));
		transactionHistoryDataObject.setTransactionStatus(this.getTransactionStatus().name());

		transactionHistoryDataObject.setPayerCountryName(this.getPayerCountryName());
		transactionHistoryDataObject.setPayeeCountryName(this.getPayeeCountryName());
		transactionHistoryDataObject.setIsFavTxn(this.getFavTxn());
		transactionHistoryDataObject.setClosingBalance(
				this.getCustomerClosingBalance() != null ? String.valueOf(this.getCustomerClosingBalance()) : "");
		transactionHistoryDataObject.setPurposeOfTxn(this.getPurposeOfTransaction());
		transactionHistoryDataObject
				.setBankReferenceNum(this.getReferenceNum() == null ? this.getTransactionId() : this.getReferenceNum());
		transactionHistoryDataObject
				.setCreditStatus(this.getCreditStatus() != null ? this.getCreditStatus().name() : null);
		transactionHistoryDataObject
				.setDebitStatus(this.getDebitStatus() != null ? this.getDebitStatus().name() : null);
		transactionHistoryDataObject.setBeneBankCode(this.getPayeeBankCode());
		transactionHistoryDataObject.setBeneBankName(this.getPayeeBankName());
		transactionHistoryDataObject.setBeneAccountNumber(this.getPayeeAccountNumber());
		transactionHistoryDataObject.setTransactionStatusRemarks(this.getTransactionStatusRemarks());
		transactionHistoryDataObject.setVendorCode(this.getNar4ReferenceNum());
		transactionHistoryDataObject.setTransactionSubType(
				this.getTransactionSubType() != null ? this.getTransactionSubType().name() : null);
		transactionHistoryDataObject.setExchangeRate(this.getNar6ReferenceNum());
		transactionHistoryDataObject.setBeneRelationship(this.getNar8ReferenceNum());
		transactionHistoryDataObject.setBankAddress(this.getNar7ReferenceNum());
		transactionHistoryDataObject.setBenefeciaryCurrency(this.getFxCurrency());
		transactionHistoryDataObject.setTransactionComission(this.getTransactionFee());
		transactionHistoryDataObject.setCustomerId(this.getCustomerId());
		transactionHistoryDataObject.setTicketId(this.getTicketNum());
		transactionHistoryDataObject.setReversalTicketId(this.getReversalTicketNum());
		transactionHistoryDataObject.setTxnCompletionDateTime(
				this.getTransactionStatusDateTime() != null ? this.getTransactionStatusDateTime().getTime() : null);
		transactionHistoryDataObject.setBranchName(this.getPayeeBranchName());
		transactionHistoryDataObject.setCashPickupPin(this.getCashPickupPin());
		transactionHistoryDataObject.setTransferType(this.getNar9ReferenceNum());
		transactionHistoryDataObject.setTripId(this.getNar5ReferenceNum());
		transactionHistoryDataObject.setIsReversalTxn(null != this.getParentTransactionId());
		transactionHistoryDataObject.setParentTransactionId(this.getParentTransactionId());
		transactionHistoryDataObject.setPayeeAmount(this.getPayeeAmount());
		transactionHistoryDataObject.setAmlStatus(this.amlStatus);
		transactionHistoryDataObject.setQcbStatus(this.qcbStatus);
		transactionHistoryDataObject.setAmlCheckDateTime(this.amlCheckDateTime);
		transactionHistoryDataObject.setQcbCheckDateTime(this.qcbCheckDateTime);
		transactionHistoryDataObject.setCustomerComment(this.customerComment);
		transactionHistoryDataObject.setCashbackId(this.cashbackId);
		transactionHistoryDataObject
				.setComplianceDateTime(this.qcbCheckDateTime == null ? null : this.qcbCheckDateTime.getTime());
		transactionHistoryDataObject.setComplianceStatus(String.valueOf(this.qcbStatus));

		return transactionHistoryDataObject;
	}
}
