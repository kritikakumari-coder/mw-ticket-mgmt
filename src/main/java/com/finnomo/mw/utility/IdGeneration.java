package com.finnomo.mw.utility;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;

import com.finnomo.mw.constants.ApplicationConstants;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * @author sagar.kalra
 */

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class IdGeneration {

	private static final SecureRandom rnd = new SecureRandom();
	private static Long lastTransactionIdRandomTime = System.currentTimeMillis() / 1000;
	private static List<Integer> transactionRandomListInTime = new ArrayList<>();
	private static List<String> transactionIdListInTime = new ArrayList<>();

	public static String getTransactionId(String mobile, String moduleCode) {
		try {
			WebClientUtility webClient = new WebClientUtility();
			return webClient.getTransactionId();
		} catch (Exception e) {
			return null;
		}
	}

	public static String getTransactionId() {
		WebClientUtility webClient = new WebClientUtility();
		return webClient.getTransactionId();

	}

}
