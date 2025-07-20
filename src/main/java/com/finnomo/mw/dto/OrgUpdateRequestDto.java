package com.finnomo.mw.dto;

import java.util.List;

import com.finnomo.mw.core.model.CustomerProfile.AccountType;
import com.finnomo.mw.core.model.OrganizationDetails.SettlementOption;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrgUpdateRequestDto {

	private String orgSector;
	private String notificationEmail;
	private Boolean digitalCapabilities;
	private String merchantUrl;
	private Boolean paymentNotifications;
	private String landline;
	private String serviceOffering;
	private String averageExpectedTransactions;
	private String businessCategory;
	private String vatRegNo;
	private String vatStatus;
	private String noOfBranches;
	private SettlementOption settlementOption;
	private String commissionType;
	private String tradeName;
	private String autoStoreClearance;
	private Double cutoffBalance;

	private String orgName;
	private String agentCode;
	private String longitude;
	private String latitude;
	private String appLanguage;
	private Boolean isTxnEmailNotificationEnabled;
	private Boolean isNotificationEnabled;

	private String crNo;
	private String crExpiry;
	private String ccExpiry;
	private String ccEstablishmentNumber;

	private AccountType accountType;
	private String storeClearanceFrequency;
	private Boolean isRfiRequired;

	private Long estDate;
	private String estRemarks;
	private String overseasBranch;
	private String paDeclaration;
	private String placeOfEst;
	private Boolean isBiometricPopUp;
	
	private String adminAgentEmail;
	
	private List<OrgCC> ccList;
	private List<OrgCC> existingCcList;

}