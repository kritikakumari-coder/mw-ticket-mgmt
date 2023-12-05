package com.finnomo.mw.dto;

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
public class StoreFetch {
	private Long storeId;
	private String storeType;
	private String storeName;
	private String storeLocation;
	private String storeEmailId;
	private String mobile;
	private Boolean isActive;
	private String level;
	private Boolean isDeleted;
	private Boolean isStoreBalaceAlertEnabled;
	private Double cutoffBalance;
	private String createdagentId;
	private String createdagentName;
	private String residentId;
	private String organizationName;
	private Long organizationId;
	private String storeLevel;
	private String longitude;
	private String latitude;
	private String storeSubType;
	private Double balance;
}
