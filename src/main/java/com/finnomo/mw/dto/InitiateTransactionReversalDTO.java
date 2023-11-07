package com.finnomo.mw.dto;

import com.finnomo.mw.core.model.ReversalTransactionHistory;
import com.finnomo.mw.core.model.TransactionHistory;
import com.finnomo.mw.enums.TransactionType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * @author Anuj Kumar Pal
 */

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InitiateTransactionReversalDTO {

	private TransactionType transactionType;

	private TransactionHistory transactionHistory;

	private ReversalTransactionHistory reversalTransactionHistory;

}
