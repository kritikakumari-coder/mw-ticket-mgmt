package com.finnomo.mw.dto;

import java.sql.Timestamp;
import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.finnomo.mw.core.model.RolesAccessMapping.TicketStatus;
import com.finnomo.mw.enums.BORequestType;
import com.finnomo.mw.enums.TransactionType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * @author sagar.kalra
 */

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class TransactionIdDto {

	@NotNull
	@NotEmpty
	@NotBlank
	private String transactionId;
	
	BORequestType ticketCategory;
	
	String l2AgentName;
	String l2AgentId;
	TicketStatus ticketStatus;
	String requesterUserType; 
	String l1ApproveStatus;
	String requestSubject;
	String l1ApproveComment;
	String l1ApproveReason;
	String requestDescription;
	String nationality;
	String initiatedBy;
	TransactionType transactionType;
	Timestamp l2ApproveDateTime;
	String l2ApproveComment;
	String l2ApproveStatus;
	List<String> imageIds;

}
