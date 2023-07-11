package com.finnomo.mw.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class KycLimitMaster implements Serializable {

	private static final long serialVersionUID = -7803657180386952626L;

	private KycLimitEmbeddable id;

	private Double minTxnAmount;

	private Integer maxTxnTypeCount;

	private Double maxTxnAmount;

	private Double dailyDebitLimit;

	private Double weeklyDebitLimit;

	private Double monthlyDebitLimit;

	private Double dailyCreditLimit;

	private Double weeklyCreditLimit;

	private Double monthlyCreditLimit;

	private Double minWalletBalanceLimit;

	private Double maxWalletBalanceLimit;

	private Integer dailyMaxTotalTxnCount;

	private Double dailyMaxTotalTxnAmount;

	private Double dailyTotalDebitLimit;

	private Double weeklyTotalDebitLimit;

	private Double monthlyTotalDebitLimit;

	private Double dailyTotalCreditLimit;

	private Double weeklyTotalCreditLimit;

	private Double monthlyTotalCreditLimit;

	Timestamp updateTimestamp;

	private Long agentId;

	Timestamp createdTimestamp;

	private Long getUpdateTimestamp;

}