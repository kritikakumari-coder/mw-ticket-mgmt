package com.finnomo.mw.dto;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Organisation {
	private float id;
	private String name;
	private String type;
	private String emailId;
	private String msisdn;
	private String uniqueId;
	private String username;
	private String mobile;
	private String email;
	private String notificationEmail;
	private String agentMobileNumber;
	private String amlStatus;
	private String businessCategory;
	private String businessWalletType;
	private String ccEstablishmentNumber;
	private String ccExpiry;
	private String commissionType;
	private boolean digitalCapabilities;
	private String landlineNumber;
	private String latitude;
	private String longitude;
	private String numberOfBranches;
	private boolean paymentNotifications;
	private String organisationType;
	private String subType;
	private String nationality;
	private String orgWalletType;
	private String commercialRegistrationNumber;
	private String commercialRegistrationExpiry;
	private String merchantIdentifierParameter;
	private String organisationSector;
	private String vatRegNo;
	private String vatStatus;
	private String residentId;
	private String residentIdType;
	private String rfiDateOfEst;
	private String rfiEstRemarks;
	private String rfiOverseasBranch;
	private String rfiPaDeclaration;
	private String rfiPlaceOfEst;
	private String qcbMerchantIdentifier;
	private String referralCode;
	ArrayList<Object> rfiFields;
	private String organisationAgreement;
	private String settlementOption;
	private String storeSettlement;
	private String url;
	private String addressOfHQ;
	private String addressOfEstDto;
	private String powerOfAttorney;
	ArrayList<Object> signatory;
	private String organizationCode;
	private boolean rfiRequired;
	private boolean fundTransferBoCapabilities;
	private boolean fundTransferApiCapabilities;
}
