package com.finnomo.mw.dto;

import com.finnomo.mw.core.model.TransactionHistory;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * @author sagar.kalra
 */

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class CompleteTransactionHistoryDTO {

	private int statusCode;

	private TransactionHistory payerTransactionHistory;

	private TransactionHistory payeeTransactionHistory;

	private TransactionHistory payeeCashBackTxnHistory;

}