package com.finnomo.mw.core.model;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.finnomo.mw.dto.IdDetail.ResidentIdType;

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
public class SignatoryModel {

	public enum SignatoryUserType {
		POWER_OF_ATTORNEY, SIGNATORY,SHAREHOLDER;
	}

	private Long id;
	private String organizationId;
	private String name;
	private ResidentIdType idType;
	private String idNumber;
	private Timestamp idExpiry;
	private String visaNumber;
	private Timestamp visaExpiry;
	private String nationality;
	private Timestamp dob;
	private String attachment;
	private String rfiFlagSignatory;
	private String rfiOtherNames;
	private String rfiCountryOfBirth;
	private String rfiCountryOfResidence;
	private String rfiCountryOfStudy;
	private String rfiProfession;
	private String amlStatus;
	private SignatoryUserType userType;
	private Timestamp createdTimestamp;
	private Timestamp updatedTimestamp;

	private String lastName;
	private String otherName;
	private String countryOfBirth;
	private String countryOfStudy;
	private String countryOfResidence;
	private String profession;
	private List<Address> addresses;
	private List<String> imageIds;

	public void addAddress(Address address) {
		if (this.addresses == null)
			this.addresses = new ArrayList<>();
		this.addresses.add(address);
	}

}