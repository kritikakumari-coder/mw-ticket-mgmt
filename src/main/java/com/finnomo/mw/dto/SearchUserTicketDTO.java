package com.finnomo.mw.dto;

import java.util.Date;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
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

	@Schema(description = "This is tech user id field")
	private Long techUserId;
	@Schema(description = "This is customer id field")
	/** The customer id. */
	private Long customerId;
	@Schema(description = "This is creation date from field")
	/** The creation date from. */
	private Date creationDateFrom;
	@Schema(description = "This is creation date to field")
	/** The creation date to. */
	private Date creationDateTo;
	@Schema(description = "This is ticket status field")
	/** The ticket status. */
	private String ticketStatus;
	@Schema(description = "This is ticket id or mobile number field")
	/** The ticket id or msisdn. */
	private String ticketIdOrMsisdn;
	@Schema(description = "This is view type field")
	/** The view type. */
	private String viewType;
	@Schema(description = "This is nationality field")
	/** The nationality. */
	private String nationality;
	@Schema(description = "This is language field")
	/** The language. */
	private String language;
	@Schema(description = "This is organization role field")
	private String organisationRole;
	@Schema(description = "This is organization mobile field")
	private String organisationMsisdn;
	@Schema(description = "This is organization code field")
	private String organisationCode;
	@Schema(description = "This is ticket category field")
	private String ticketCategory;
	@Schema(description = "This is catehory type field")
	private String categoryType;
	@Schema(description = "This is category types field")
	private List<String> categoryTypes;
	@Schema(description = "This is org vendor field")
	private String orgVendor;
	@Schema(description = "This is mobile type field")
	private String msisdnType;
	@Schema(description = "This is ticket category ids field")
	private List<Long> ticketCategoryIds;
	@Schema(description = "This is access right names field")
	private List<String> accessRightNames;
	@Schema(description = "This is mobile number to search ticket")
	private String mobile;
	@Schema(description = "This is ticket type to search ticket")
	private String ticketType;
	@Schema(description = "This is agent type (L1/L2) to search ticket")
	private String assignedTo;
}
