package com.finnomo.mw.dto;

import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.finnomo.mw.core.model.AgentDetail;
import com.finnomo.mw.core.model.AgentLevelData;
import com.finnomo.mw.core.model.OrgSubKYC.OrgSubKYCTypes;
import com.finnomo.mw.core.model.Ticket;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class AgentActionDto {

	public enum ApprovalStatus {

		PENDING, SUCCESS, REJECTED, RFI, APPROVED
	}

	@NotBlank
	@Schema(description = "This is approve reason field")
	private String approveReason;
	@NotBlank
	@Schema(description = "This is approve status field")
	private ApprovalStatus approveStatus;
	@NotBlank
	@Schema(description = "This is approve comment field")
	private String approveComment;
	@NotNull
	@Schema(description = "This is ticket Id field")
	private Long ticketId;

	@Schema(description = "This is imageIds field")
	private List<String> imageIds;

	@Schema(description = "This is failed org sub types field in org kyc rejection")
	private List<OrgSubKYCTypes> failedOrgSubTypes;

//	For user generated ticket fields for update are(status, type, subType, assignee, comment, imageIds)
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

	@JsonIgnore
	private String agentId;

	@JsonIgnore
	private AgentDetail agentDetail;

	@JsonIgnore
	private Ticket ticket;
	@JsonIgnore
	private AgentLevelData agentLevelData;

}
