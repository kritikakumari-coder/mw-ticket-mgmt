package com.finnomo.mw.dto;

import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.finnomo.mw.core.model.AgentLevelData;
import com.finnomo.mw.core.model.OrgSubKYC.OrgSubKYCTypes;
import com.finnomo.mw.core.model.Ticket;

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
@ToString
@Builder
public class AgentActionDto {

	public enum ApprovalStatus {

		PENDING, SUCCESS, REJECTED, RFI, APPROVED
	}

	@NotBlank
	private String approveReason;
	@NotBlank
	private ApprovalStatus approveStatus;
	@NotBlank
	private String approveComment;
	@NotNull
	private Long ticketId;

	private List<OrgSubKYCTypes> failedOrgSubTypes;
	private String agentId;

	@JsonIgnore
	private Ticket ticket;
	@JsonIgnore
	private AgentLevelData agentLevelData;

}
