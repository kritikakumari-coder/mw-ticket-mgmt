package com.finnomo.mw.core.enums;

import java.util.Arrays;
import java.util.List;

public enum WpsConsentStatus {

	ACCEPTED("Consent Approved"), REJECTED("Consent Rejected"), PENDING("Consent Pending"), REMOVED("Consent Rejected"),
	NO_CONSENT("Consent Not Sent");

	private String value;

	private static List<WpsConsentStatus> rejected =  Arrays.asList(REMOVED,REJECTED);

	
	private WpsConsentStatus(String value) {
		this.value = value;
	}

	public String getValue() {
		return value;
	}
	public static List<WpsConsentStatus> getRejectedCases() {
		return rejected;
	}

	
}
