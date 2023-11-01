package com.finnomo.mw.dto;

import java.util.Date;
import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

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
public class UserTicketRemarksAssignmentDTO {

	private String userType;
	private String orgVendor;
	private Long techUserId;
	private Long boAgentId;
	private String techUserName;
	private String techUserRole;
	private Date assignedDate;
	private Date updateDate;
	private String comment;
	@JsonIgnore
	private String previousComment;
	@JsonIgnore
	private Date previousUpdateDate;
	@JsonIgnore
	private Long previousHistoryId;
	
	private List<TicketAttachment> ticketAttachments;
}
