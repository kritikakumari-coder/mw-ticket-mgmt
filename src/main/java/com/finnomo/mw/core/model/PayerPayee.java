package com.finnomo.mw.core.model;

import lombok.Getter;
import lombok.Setter;

/**
 * @author sagar.kalra
 */

@Getter
@Setter
public class PayerPayee {

	private Long payerWalletId;

	private Long payerCustomerId;

	private String payerName;

	private String payerMobileNo;

	private String payerAccountNumber;

	private String payerBankName;

	private String payerBankCode;

	private String payerCountryName;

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

	private String payeeBranchCode;

	private String payeeBranchName;

}
