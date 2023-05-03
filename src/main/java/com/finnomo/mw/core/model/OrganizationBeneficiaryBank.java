package com.finnomo.mw.core.model;

import java.sql.Timestamp;

import com.fasterxml.jackson.annotation.JsonProperty;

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
@AllArgsConstructor
@NoArgsConstructor
public class OrganizationBeneficiaryBank {

	public enum OrganizationSubAccountType {
		PREPAID, POSTPAID, GENERAL, UTILITY_KARAWA
	}

	private Long organizationBeneficiaryId;
	private Long organizationCode;
	@JsonProperty("iBan")
	private String iBan;
	private String beneficiaryName;
	private String addressLine1;
	private String addressLine2;
	private String addressLine3;
	private String accountNumber;
	private String swiftCode;
	private String bankName;
	private String branchName;
	private String branchAddress;
	private Boolean isActive;
	private Timestamp updatedTimestamp;
	private Timestamp creationTimestamp;
	private Timestamp deletionTimestamp;
	private Boolean isAccountVerified;
	private OrganizationSubAccountType organizationSubAccountType;

}
