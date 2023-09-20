package com.finnomo.mw.core.model;

import java.sql.Timestamp;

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
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Wallet {

	private Double balance;

	private Double lastDayBalance;

	private Timestamp lastDayBalanceDateTime;

	private Double lastMonthBalance;

	private Timestamp lastMonthBalanceDateTime;

	private Timestamp updatedTime;

	private Timestamp creationTime;
}
