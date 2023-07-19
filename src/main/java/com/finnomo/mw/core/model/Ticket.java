package com.finnomo.mw.core.model;

import java.util.Date;
import java.util.List;

import com.finnomo.mw.dto.UserTicketRemarks;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
// now we will get the ticket Data in ticketData field not in attachments
public class Ticket {

	private Long ticketId;
	private String ticketStatus;
	private String l1Status;
	private String l2Status;
	private String requesterUserType;
	private String customerId;
	private String techUserId;
	private String organisationDetailsId;
	private String requestSubject;
	private String requestDescription;
	private String ticketParentCategory;
	private String ticketParentCategoryDescription;
	private String ticketCategory;
	private String ticketCategoryDescription;
	private String categoryType;
	private Long ticketCategoryId;
	private String openedby;
	private String initiatedBy;
	private String modifiedBy;
	private Long assignTo;
	private String comment;
	private Boolean showCommentToCustomer;
	private String reason;
	private Date requestDate;
	private Date updateDate;
	private Date closedDate;
	private Date dueByDate;
	private String ticketPriority;
	private Boolean isEscalated;
	private String orderId;
	private Boolean isAttachment;
	private String nationality;
	private String language;
	private String param;
	private String moduleName;
	private String ticketData;
	private String agentLevelDataId;
	private String techUserRole;
	private String orgCode;
	private String orgType;
	private UserTicketRemarks userTicketRemarks;
	private List<String> imageIds;

	public Ticket(Long ticketId, String techUserId, List<String> imageIds) {
		this.ticketId = ticketId;
		this.techUserId = techUserId;
		this.imageIds = imageIds;
	}

	public Ticket(Long ticketId, String techUserId) {
		this.ticketId = ticketId;
		this.techUserId = techUserId;
	}

	public Ticket() {
	}

}