package com.finnomo.mw.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.finnomo.mw.core.enums.TransactionStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class CompleteAtmTxnDisputeDTO {

	@NotNull
	@NotEmpty
	@NotBlank
	private String transactionId;

	@NotNull
	private TransactionStatus txnStatus;

	@NotNull
	@NotEmpty
	private String agentId;

	@NotNull
	@NotEmpty
	private String agentName;

	@NotNull
	@NotEmpty
	private String ticketId;

	@NotNull
	@NotEmpty
	private String refundAmount;

	private String comment;
}
