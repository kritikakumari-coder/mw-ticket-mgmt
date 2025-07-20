package com.finnomo.mw.enums;

public enum OrgWpsStatus {

	SUCCESS("success") , PENDING("pending"),FAILURE("failure");
	private String value;
	private OrgWpsStatus(String value) {
		this.value = value;
	}
	public String getValue() {
		return value;
	}
}
