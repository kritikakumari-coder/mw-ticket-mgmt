package com.finnomo.mw.dto;

import java.util.List;

import javax.validation.constraints.NotNull;

import com.finnomo.mw.constants.ApplicationConstants;

import io.swagger.v3.oas.annotations.media.Schema;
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
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class UpdateTicketDetailsDto {

//	For user generated ticket fields for update are(status, type, subType, assignee, comment, imageIds)

	@NotNull
	private Long ticketId;
	@Schema(description = "This is status field", allowableValues = { ApplicationConstants.PENDING_STATUS,
			ApplicationConstants.CLOSED_STATUS })
	private String status;
	@Schema(description = "This is comment field")
	private String comment;
	@Schema(description = "This is imageIds field")
	private List<String> imageIds;
	@Schema(description = "This is assignTo field")
	private Long assignTo;
	@Schema(description = "This is ticket category Id field")
	private Long ticketCategoryId;
	@Schema(description = "This is categoryType field")
	private String categoryType;
	@Schema(description = "This is ticketCategory field")
	private String ticketCategory;
	@Schema(description = "This is show Comment To customer  field")
	private Boolean showCommentToCustomer;
}
