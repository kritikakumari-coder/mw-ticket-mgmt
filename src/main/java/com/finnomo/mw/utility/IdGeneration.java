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
			Long currTime = System.currentTimeMillis()%10000000000L;
			if (currTime > lastTransactionIdRandomTime) {
				lastTransactionIdRandomTime = currTime;
				transactionIdListInTime.clear();
				transactionRandomListInTime.clear();
			}
			boolean loopFlag = true;
			Integer random = null;
			while (loopFlag) {
				random = rnd.nextInt(10000);
				if (random > 999)
					loopFlag = transactionRandomListInTime.contains(random);
			}
			transactionRandomListInTime.add(random);
			StringBuilder s = new StringBuilder("");
			s = s.append(currTime);
			s = s.append(ApplicationConstants.MS_SERVICE_ID);
			s = s.append(random);
			String txnId = s.toString();
			if (transactionIdListInTime.contains(txnId))
				txnId = getTransactionId(mobile, moduleCode);

			transactionIdListInTime.add(txnId);
			return txnId;
		} catch (Exception e) {
			return null;
		}
	}

}
