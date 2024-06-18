package com.finnomo.mw.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrgUpdateDetailDto {

	private OrgUpdateRequestDto updateDetails;
	private CustomerAddressDTO addressOfEst;
	private CustomerAddressDTO addressOfHq;
	private CustomerAddressDTO cardDeliveryAddress;
	private List<SignatoryUpdateModel> signatories;
	private SignatoryUpdateModel powerOfAttorney;
	private List<String> imageIds;
	private List<OrganisationServiceChargeDTO> organisationServiceCharge;
	
	private List<SignatoryUpdateModel> shareholders;


}
