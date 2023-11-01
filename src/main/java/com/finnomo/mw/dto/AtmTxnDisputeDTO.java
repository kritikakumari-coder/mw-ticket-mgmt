package com.finnomo.mw.dto;

import java.sql.Timestamp;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.finnomo.mw.core.enums.TransactionStatus;
import com.finnomo.mw.enums.TransactionType;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class AtmTxnDisputeDTO {

	public enum RefundType {
		FULL, PARTIAL
	}

	@NotNull
	@NotEmpty
	@NotBlank
	private String transactionId;

	private TransactionStatus txnStatus;

	
	private String agentId;

	
	private String agentName;
	
	
	private TransactionType transactionType;

	private String ticketId;

	private String actionType;

	private RefundType refundType;

	private String comment;
	private String reversalReason;
	
    private String l2ApproveStatus;

	private String l2ApproveComment;

	private Timestamp l2ApproveDateTime;

	private String l2AgentName;

	private String l2AgentId;
	

	

}
