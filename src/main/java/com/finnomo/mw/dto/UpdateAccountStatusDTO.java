package com.finnomo.mw.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.finnomo.mw.core.model.CustomerProfile.UserSubType;
import com.finnomo.mw.core.model.CustomerProfile.UserType;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.enums.BORequestType;
import com.finnomo.mw.enums.LockType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateAccountStatusDTO {

	
	private String mobile;

	private Long agentLevelDataId;
	
	private String agentId;
	
	private String approveReason;
	
	private ApprovalStatus approveStatus;
	
	private String aprroveComment;
	
	private String agentName;	

	private BORequestType requestType;
	
	private String userType;
	
	private Boolean ischeckerReqd;
	
	private Boolean isActive;
	
	private String ticketCategory;

	private String referenceId;
	
	private UserType userTypeCheck;
	private UserSubType userSubType;
	
	private LockType lockType;
	
	private List<String> imageIds;

	private String tempUnlockDays;
}
