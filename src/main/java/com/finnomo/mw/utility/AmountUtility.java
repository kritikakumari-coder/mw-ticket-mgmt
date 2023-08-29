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

}
