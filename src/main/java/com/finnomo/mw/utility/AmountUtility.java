package com.finnomo.mw.utility;

import java.math.BigDecimal;
import java.math.RoundingMode;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * @author sagar.kalra
 */

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class AmountUtility {
	
	public static Double convertAmount(Double amount) {
		amount = amount != null ? amount : 0.000;
		return BigDecimal.valueOf(amount).setScale(2, RoundingMode.HALF_EVEN).doubleValue();
	}
	
	public static Double calculateTotalAmount(Double actualAmount, Double fee, Double tax, Double comissionAmount) {
		return BigDecimal.valueOf(
				convertAmount(actualAmount) + convertAmount(comissionAmount) + convertAmount(fee) + convertAmount(tax))
				.setScale(2, RoundingMode.HALF_EVEN).doubleValue();
	}

	public static Double calculateUtilityReversalTxnAmount(Double totalAmount, Double fee) {
		return BigDecimal.valueOf(convertAmount(totalAmount) - convertAmount(fee)).setScale(2, RoundingMode.HALF_EVEN)
				.doubleValue();
	}

}
