package com.finnomo.mw.dto;

import java.sql.Timestamp;

import com.finnomo.mw.core.model.CustomerProfile.ThirdPartyStatus;
import com.finnomo.mw.core.model.TransactionHistory;
import com.finnomo.mw.enums.TransactionType;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * @author sagar.kalra
 */

@Getter
@Setter
@ToString
@NoArgsConstructor
public class TransactionHistoryDataObject {

	private String transactionId;
	private String transactionType;
	private String transactionAction;
	private String payerName;
	private String payerMobileNo;
	private String payeeName;
	private String payeeMobileNum;
	private Long transactionDateTime;
	private Double transactionTotalAmount;
	private Double transactionAmount;
	private Double transactionComission;
	private String transactionStatus;
	private String transactionStatusRemarks;
	private String payerCountryName;
	private String payeeCountryName;
	private Boolean isFavTxn;
	private String closingBalance;
	private String purposeOfTxn;
	private String bankReferenceNum;
	private String maskedCardNum;
	private String agentId;
	private String agentName;
	private String email;
	private String creditStatus;
	private String debitStatus;
	private String beneBankName;
	private String beneBankCode;
	private String beneAccountNumber;
	private String vendorCode;
	private String transactionSubType;
	private String exchangeRate;
	private String benefeciaryCurrency;
	private String bankAddress;
	private String beneRelationship;
	private Long customerId;
	private String l1AgentId;
	private String l1AgentName;
	private String l1ApproveComment;
	private Long l1ApproveDateTime;
	private String l2ApproveStatus;
	private String l2ApproveComment;
	private Long l2ApproveDateTime;
	private String l2AgentName;
	private String l2AgentId;
	private String ticketId;
	private String reversalTicketId;
	private String storeId;
	private Long transactionStatusDateTime;
	private String complianceStatus;
	private Long complianceDateTime;
	private Long txnCompletionDateTime;
	private String branchName;
	private String cashPickupPin;
	private String cashPickupPinStatus;
	private Long cashPickupPinExpiryTime;
	private String transferType;
	private String productInfo;// nar1
	private String beneficiaryNumber;// nar2
	private String beneficiaryQid;// nar3
	private String receiverId;// nar1
	private String terminalId;// nar2
	private String paymentMode;// nar3
	private String qrCodeType;// nar4
	private String benCountryCodeType;// nar10 -IMT only
	private Double lastChildTxnAmount;
	private String lastChildTxnId;
	private Boolean isReversalTxn;
	private Long p2pUnregRegistrationGracePeriod;
	private Long userRegistrationDateTime;
	private Integer totalPages;
	private String parentTransactionId;
	private TransactionHistory cashbackParentTxn;
	private TransactionHistory referralParentTxn;
	private String promoReferrerMobileNo;
	private Double payeeAmount;
	private String tripId;
	private Double remainingAmount;
	private Long payeeCustomerId;
	private Long campaignID;
	private TransactionType cashBackParentTxnType;
	private ThirdPartyStatus amlStatus;
	private ThirdPartyStatus qcbStatus;
	private Timestamp amlCheckDateTime;
	private Timestamp qcbCheckDateTime;
	private String customerComment;
	private Long cashbackId;
}
