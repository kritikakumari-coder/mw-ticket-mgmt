package com.finnomo.mw.core.model;

import java.sql.Timestamp;

import com.finnomo.mw.core.model.CustomerProfile.UserSubType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Builder(toBuilder = true)
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class OrganizationDetails {

	public enum OrganizationType {
		VF, CICO, CICO_ATM, MERCHANT, UTILITY, B2C, LFR_MERCHANT, DIGITAL_PARTNER_MERCHANT,BANKING_PARTNER;
	}

	public enum SettlementOption {
		MONTHLY, WEEKLY, DAILY, MANUAL;
	}

	public enum WalletConfiguration {
		SINGLE, MULTIPLE
	}

	private Long id;
	private String crExpiry;
	private String crNo;
	private Timestamp creationDateTime;
	private String dateOfEst;
	private String estRemarks;
	private String merchantId;
	private String notificationEmail;
	private Long orgId;
	private String orgSector;
	private OrganizationType orgType;
	private UserSubType orgSubType;
	private String overseasBranch;
	private String paDeclaration;
	private String placeOfEst;
	Timestamp updateTimestamp;
	private String vatRegNo;
	private String vatStatus;
	private String agentMobileNumber;
	private String averageExpectedTransactions;
	private String commissionType;
	private boolean digitalCapabilities;
	private boolean paymentNotifications;
	private String qcbMerchantIdentifier;
	private String referralCode;
	private String serviceOffering;
	private SettlementOption settlementOption;
	private String storeSettlement;
	private String landline;
	private String noOfBranches;
	private String businessCategory;
	private String ccEstablishmentNumber;
	private String ccExpiry;
	private String tradeName;
	private String merchantUrl;
	private WalletConfiguration walletConfiguration;
	private boolean allowPaymentNotification;
	private String isAutoStoreClearance;
	private String storeClearanceFrequency;
	private Double cutoffBalance;
	private String organizationNotificationUrl;
	private boolean fundTransferBoCapabilities;
	private boolean fundTransferApiCapabilities;
}
