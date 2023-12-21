package com.finnomo.mw.core.model;

import com.finnomo.mw.enums.AddressUserType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class Address {

	public enum AddressTypeEnum {
		PRIMARY, SECONDARY,DELIVERY, OTHER
	}

	private Long id;
	private AddressTypeEnum addressType;
	private String pinCode;
	private String city;
	private String zoneNumber;
	private String streetNumber;
	private String unitNumber;
	private String country;
	private String houseNo;
	private String addressLine1;
	private String addressLine2;
	private String addressLine3;
	private Long referenceId;
	private String nationality;
	private String state;
	private String stateId;
	private String cityId;
	private Long customerId;
	private Boolean isDeleted;
	private AddressUserType userType;
	private String town;
	private String buildingNumber;
	private Long signatoryId;
}
