package com.finnomo.mw.core.model;

import java.sql.Timestamp;

import com.finnomo.mw.core.enums.SettlementStatus;
import com.finnomo.mw.core.enums.TransactionAction;
import com.finnomo.mw.core.enums.TransactionStatus;
import com.finnomo.mw.core.enums.TransactionSubType;
import com.finnomo.mw.core.model.CustomerProfile.ThirdPartyStatus;
import com.finnomo.mw.enums.Channel;
import com.finnomo.mw.enums.GERefundStatus;
import com.finnomo.mw.enums.TransactionType;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * @author sagar.kalra
 */

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class ReversalTransactionHistory {

	private Long customerId;

	private String transactionId;

	private String referenceNum;

	private TransactionType transactionType;

	private TransactionSubType transactionSubType;

	private TransactionStatus transactionStatus;

	private TransactionAction transactionAction;
	
	private String payerAccountNumber;
	
	private Long id;

	private String merchantPaymentCode;

	private String transactionStatusRemarks;

	private Double customerClosingBalance;

	private Double transactionAmount;

	private Double transactionComission;

	private Double transactionFee;

	private Double transactionTax;

	private Double transactionTotalAmount;

	private String purposeOfTransaction;

	private String purpose;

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

	private String l1AgentId;

	private String l1AgentName;

	private String l1ApproveComment;

	private Timestamp l1ApproveDateTime;

	private String l2ApproveStatus;

	private String l2ApproveComment;

	private Timestamp l2ApproveDateTime;

	private String l2AgentName;

	private String l2AgentId;

	private String ticketId;

	private boolean atnReceived;

	private Double reversalCharges;

	private Double actualAmount;

	private boolean reversalWithCommission;

	private boolean reversalChargeApplied;

	private String atnResponse;

	private Timestamp remittanceResultRetyTime;

	private GERefundStatus geRefundStatus;

	private boolean cancelAndNoRefund;

	private boolean isAutoReversal;

	private Timestamp geRefundRetryTime;

	private String reversalReason;

	private String ticketNum;

	private Timestamp transactionStatusDateTime;

	// payer-payee
	private Long payerWalletId;

	private Long payerCustomerId;

	private String payerName;

	private String payerMobileNumber;

	private String payerBankName;

	private String payerBankCode;

	private String payerCountryName;

	private String payerAliasName;

	private Long payeeCustomerId;

	private Long payeeWalletId;

	private String payeeAccountNumber;

	private String payeeName;

	private String payeeCountryName;

	private String payeeMobileNum;

	private String payeeBankName;

	private String payeeBankCode;

	private Double payeeAmount;

	private String payeeBranchCode;

	private String payeeBranchName;

	private String parentTransactionId;

	private ThirdPartyStatus amlStatus;

	private ThirdPartyStatus qcbStatus;

	private Timestamp amlCheckDateTime;

	private Timestamp qcbCheckDateTime;

	private String customerComment;

	private Long cashbackId;


}
