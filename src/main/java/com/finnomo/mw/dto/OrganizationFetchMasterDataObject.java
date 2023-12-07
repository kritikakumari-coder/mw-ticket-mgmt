package com.finnomo.mw.dto;

import java.util.List;

import org.aspectj.weaver.loadtime.Agent;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(Include.NON_NULL)
public class OrganizationFetchMasterDataObject extends FetchMasterDataObject {
	
	private UpdatedOrgDetailsResponseDTO updatedOrgDetails;
	
	private OrgAccessFunctionalities orgAccessFunctionalities;
	private List<String> roleList;
	private List<Agent> signatories;
	private Agent powerOfAttorney;
	private List<Store> storeList;
	private List<TerminalDTO> terminal;
	private Object pageData;
	private List<AgentAccessRightsDTO> accessRights;
	
}
