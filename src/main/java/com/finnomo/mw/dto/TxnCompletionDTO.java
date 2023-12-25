package com.finnomo.mw.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.finnomo.mw.core.enums.TransactionStatus;
import com.finnomo.mw.core.model.TransactionHistory;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString 
@NoArgsConstructor
public class TxnCompletionDTO {

	@JsonProperty("transactionHistory")
	private TransactionHistory payerTransactionHistory;
	private TransactionStatus txnStatus;
	private String remarks;
	private String transactionId;
}
