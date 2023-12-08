package com.finnomo.mw.dto;

import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.enums.BORequestType;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter 
@Builder
public class PeriodicRejectionAmountTransferApprovalStatusDTO {

	private String ticketId;

	private BORequestType ticketCategory;

	private String agentId;

	private String approveReason;

	private ApprovalStatus approveStatus;

	private String aprroveComment;

	private String agentName;

	private String referenceId;

	private String techUserId;

}
