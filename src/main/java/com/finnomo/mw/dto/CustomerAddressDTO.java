package com.finnomo.mw.dto;

import com.finnomo.mw.core.model.Address.AddressTypeEnum;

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
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerAddressDTO {

	private String customerPinCode;

	private String customerCity;

	private String customerBuildingName;

	private String zoneNumber;

	private String customerStreet;

	private String unitNumber;

	private String country;

	private AddressTypeEnum customerAddressType;
	
	private String customerTown;
	
	private String buildingNumber;
	
	private String longitude;
	
	private String latitude;

}
