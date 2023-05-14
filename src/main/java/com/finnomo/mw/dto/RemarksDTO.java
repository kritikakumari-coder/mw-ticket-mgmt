package com.finnomo.mw.dto;

import java.util.Date;
import java.util.Set;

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
public class RemarksDTO {

	private Long techUserId;
	private String techUserName;

	private Date updateDate;

	private String comment;
	private String reason;
	private String status;

	private boolean showCommentToCustomer;

	private Set<TicketAttachment> ticketAttachments;

}