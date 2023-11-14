package com.finnomo.mw.dto;

import java.util.List;

import com.finnomo.mw.core.enums.TransactionSubType;
import com.finnomo.mw.core.model.CustomerProfile.UserSubType;
import com.finnomo.mw.core.model.CustomerProfile.UserType;
import com.finnomo.mw.enums.ActionType;
import com.finnomo.mw.enums.TransactionType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InternalPaymentsRequest {

	String transactionAmount;

	String fee;

	String tax;

	Boolean isFavTxn;

	String remarks;

	UserType senderUserType;

	UserType receiverUserType;

	UserSubType senderUserSubType;

	UserSubType receiverUserSubType;

	private ActionType validationVia;

	private String validationValue;

	String terminalId;

//	PaymentMode paymentMode;

//	QRCodeType codeType;

	String receiverNameEncrypted;

	String receiverName;

	TransactionType transactionType;

	TransactionSubType transactionSubType;

	String qrCodeId;

	Long cashbackOfferId;

	String channel;

	String paymentCode;

	String requestId;

	Long customerId;

	String beneficiaryAccountNumber;

	Long beneficiaryCustomerId;

	String transactionTotalAmount;

	String senderMobileNumber;

	String receiverMobileNumber;

	String beneficiaryName;

	// AccountOwnership accountOwnership;

	String agentId;

	String agentName;

// added for Digital partner
	String otp;
	String transactionRemarks;

	String referenceId;

	private List<String> imageIds;

}
