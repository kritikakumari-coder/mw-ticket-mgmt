package com.finnomo.mw.dto;

import java.util.Date;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class SearchUserTicketDTO {
	/** The tech user id. */

	private Long techUserId;

	/** The customer id. */
	private Long customerId;

	/** The creation date from. */
	private Date creationDateFrom;

	/** The creation date to. */
	private Date creationDateTo;

	/** The ticket status. */
	private String ticketStatus;

	/** The ticket id or msisdn. */
	private String ticketIdOrMsisdn;

	/** The view type. */
	private String viewType;

	/** The nationality. */
	private String nationality;

	/** The language. */
	private String language;

	private String organisationRole;

	private String organisationMsisdn;

	private String organisationCode;

	private String ticketCategory;

	private String categoryType;

	private List<String> categoryTypes;

	private String orgVendor;

	private String msisdnType;

	private List<Long> ticketCategoryIds;

	private List<String> accessRightNames;
	
	private String mobile;
}
