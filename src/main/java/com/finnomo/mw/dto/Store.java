package com.finnomo.mw.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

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
@JsonInclude(Include.NON_NULL)
public class Store {

	private StoreFetch storeProfile;
	private CustomerAddressDTO storeAddress;
	private String storeName;
	private String storeId;
	private Boolean isStoreBalaceAlertEnabled;
	private Double cutoffBalance;
	private Long createdagentId;
	private String createdagentName;
}
