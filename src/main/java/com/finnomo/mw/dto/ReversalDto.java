package com.finnomo.mw.dto;

import java.sql.Timestamp;
import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.finnomo.mw.core.enums.TransactionStatus;
import com.finnomo.mw.enums.BORequestType;
import com.finnomo.mw.enums.TransactionType;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * @author sagar.kalra
 */

@Getter
@Setter
@ToString
public class ReversalDto {
	
	@NotNull
	@NotEmpty
	@NotBlank
	private String transactionId;
	
	@NotNull
	private TransactionStatus txnStatus;
		
	private boolean revrsalWithCommission;
	
	private boolean reversalChargeApplied;
	
	private String reversalReason;

    private boolean isAutoReversal;
    
    private String l2ApproveStatus;

	private String l2ApproveComment;

	private Timestamp l2ApproveDateTime;

	private String l2AgentName;

	private String l2AgentId;
	
	private TransactionType transactionType;
	
	private BORequestType ticketCategory;

    private String l1ApproveStatus;

	private String l1ApproveComment;

	private String l1ApproveReason;
	
	private List<String> imageIds;


}
