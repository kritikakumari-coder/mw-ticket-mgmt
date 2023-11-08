package com.finnomo.mw.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.finnomo.mw.core.model.RolesAccessMapping.TicketStatus;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Setter
@Getter
public class CompleteCommissionPostingDTO {

	@NotNull
	@NotEmpty
	@NotBlank
	private String transactionId;

	@NotNull
	@NotEmpty
	private String ticketId;

	@NotNull
	private TicketStatus ticketStatus;

	@NotNull
	@NotEmpty
	private String agentId;

	@NotNull
	@NotEmpty
	private String agentName;

	private String comment;
}
