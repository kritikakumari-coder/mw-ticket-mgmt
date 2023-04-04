package com.finnomo.mw.ticketmgt.dto;

import java.util.Date;
import java.util.List;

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

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("SearchUserTicketEntity [");
		if (techUserId != null) {
			builder.append("techUserId=");
			builder.append(techUserId);
			builder.append(", ");
		}
		if (customerId != null) {
			builder.append("customerId=");
			builder.append(customerId);
			builder.append(", ");
		}
		if (creationDateFrom != null) {
			builder.append("creationDateFrom=");
			builder.append(creationDateFrom);
			builder.append(", ");
		}
		if (creationDateTo != null) {
			builder.append("creationDateTo=");
			builder.append(creationDateTo);
			builder.append(", ");
		}
		if (ticketStatus != null) {
			builder.append("ticketStatus=");
			builder.append(ticketStatus);
			builder.append(", ");
		}
		if (ticketIdOrMsisdn != null) {
			builder.append("ticketIdOrMsisdn=");
			builder.append(ticketIdOrMsisdn);
			builder.append(", ");
		}
		if (viewType != null) {
			builder.append("viewType=");
			builder.append(viewType);
			builder.append(", ");
		}
		if (nationality != null) {
			builder.append("nationality=");
			builder.append(nationality);
			builder.append(", ");
		}
		if (language != null) {
			builder.append("language=");
			builder.append(language);
			builder.append(", ");
		}
		if (organisationRole != null) {
			builder.append("organisationRole=");
			builder.append(organisationRole);
			builder.append(", ");
		}
		if (organisationMsisdn != null) {
			builder.append("organisationMsisdn=");
			builder.append(organisationMsisdn);
			builder.append(", ");
		}
		if (organisationCode != null) {
			builder.append("organisationCode=");
			builder.append(organisationCode);
			builder.append(", ");
		}
		if (ticketCategory != null) {
			builder.append("ticketCategory=");
			builder.append(ticketCategory);
			builder.append(", ");
		}
		if (categoryType != null) {
			builder.append("categoryType=");
			builder.append(categoryType);
			builder.append(", ");
		}
		if (categoryTypes != null) {
			builder.append("categoryTypes=");
			builder.append(categoryTypes);
			builder.append(", ");
		}
		if (orgVendor != null) {
			builder.append("orgVendor=");
			builder.append(orgVendor);
			builder.append(", ");
		}
		if (msisdnType != null) {
			builder.append("msisdnType=");
			builder.append(msisdnType);
			builder.append(", ");
		}
		if (ticketCategoryIds != null) {
			builder.append("ticketCategoryIds=");
			builder.append(ticketCategoryIds);
			builder.append(", ");
		}
		if (accessRightNames != null) {
			builder.append("accessRightNames=");
			builder.append(accessRightNames);
		}
		builder.append("]");
		return builder.toString();
	}
}
