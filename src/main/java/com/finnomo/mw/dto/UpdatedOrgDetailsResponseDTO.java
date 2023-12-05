package com.finnomo.mw.dto;

import java.util.List;
import java.util.Map;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class UpdatedOrgDetailsResponseDTO {

	private List<OrgUpdatedData> orgUpdateDataList;
	private Map<String, List<OrgUpdatedData>> signatories;
	private List<OrganisationServiceChargeDTO> oldCommissionDetails;
	private List<OrganisationServiceChargeDTO> newCommissionDetails;

}
