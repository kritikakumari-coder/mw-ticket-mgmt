package com.finnomo.mw.core.model;

import java.sql.Timestamp;

import com.finnomo.mw.enums.SettlementStatus;
import com.finnomo.mw.enums.TicketStatus;
import com.finnomo.mw.enums.TransactionType;
import com.finnomo.mw.enums.VendorCodeEnum;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CommissionSettlementHistory {

	private Long id;
	private String settlementId;
	private Long requestId;
	private String beneBankAccountNumber;
	private String beneName;
	private String purposeOfRemitance;
	private String debitAccountNumber;
	private String creditAccountCurrency;
	private Double totalPaybleAmount;
	private Double fxGainCommission;
	private Double commission;
	private String customerReference;
	private String beneReference;
	private String settlementRef;
	private SettlementStatus settlementStatus;
	private TransactionType txnType;
	private int settledRecordCounts;
	private int settlementRetryCounts;
	private String txnHistoryIds;
	private String apiResponse;
	private String apiRequest;
	private VendorCodeEnum commissionVendor;
	private boolean isMoneyMovementDone;
	private Integer apiResponseCode;
	private Timestamp creationDateTime;
	private Timestamp updateTimeStamp;
	private Timestamp lastRetryDateTime;
	private String txnTypeCode;
	private Double principleAmount;
	private String apiResponseTxnStatus;
	private String retryApiResponse;
	private Double reversalAmount;
	private String reversalTxnIds;
	private Double reversalUnsettleAmount;
	private String reversalUnsettleTxnIds;
	private Long payerCustomerId;
	private Long payeeCustomerId;
	private String ticketId;
	private Timestamp ticketCreateTime;
	private Timestamp ticketUpdateTime;
	private String l2AgentName;
	private String l2AgentId;
	private TicketStatus ticketStatus;
	private Double pgCommissionAmount;
	private Double commissionWalletOpeningBalance;
	private Double commissionWalletClosingBalance;

}
