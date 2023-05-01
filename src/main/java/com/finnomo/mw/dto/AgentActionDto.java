package com.finnomo.mw.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.finnomo.mw.core.model.AgentLevelData;
import com.finnomo.mw.core.model.Ticket;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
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
	private String agentId;
	
	@JsonIgnore
	private Ticket ticket;
	@JsonIgnore
	private AgentLevelData agentLevelData;
	

}
