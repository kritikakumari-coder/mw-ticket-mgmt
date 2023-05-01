package com.finnomo.mw.core.model;

import java.io.Serializable;
import java.sql.Timestamp;

import com.finnomo.mw.core.model.CustomerKyc.KycStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class OrgSubKYC implements Serializable {

	public enum OrgSubKYCTypes {
		COMPUTER_CARD, COMMERCIAL_REGISTRATION, ORG_ADMIN_DETAILS, BANK_ACCOUNT, SIGNATURE, MERCHANT_AGREEMENT_FORM,
		SIGNATORY_QID
	}

	private static final long serialVersionUID = -7222127358956696808L;

	private Long id;
	private OrgSubKYCTypes subKycType;
	private Boolean isActive;
	private KycStatus subKycStatus;
	private String customerId;
	private Long customerKycId;
	private Timestamp creationDateTime;
	private Timestamp updateTimestamp;

}