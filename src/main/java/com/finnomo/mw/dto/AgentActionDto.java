package com.finnomo.mw.dto;

import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.finnomo.mw.core.model.AgentDetail;
import com.finnomo.mw.core.model.AgentLevelData;
import com.finnomo.mw.core.model.OrgSubKYC.OrgSubKYCTypes;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.enums.BORequestType;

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
	@NotNull
	@Schema(description = "This is approve reason field")
	private String approveReason;

	@NotNull
	@Schema(description = "This is approve status field")
	private ApprovalStatus approveStatus;
	@NotBlank
	@NotNull
	@Schema(description = "This is approve comment field")
	private String approveComment;
	@NotNull
	@Positive
	@Schema(description = "This is ticket Id field")
	private Long ticketId;

	@Schema(description = "This is imageIds field")
	private List<String> imageIds;

	@Schema(description = "This is failed org sub types field in org kyc rejection")
	private List<OrgSubKYCTypes> failedOrgSubTypes;

	@Schema(description = "This is failed org sub types field in org kyc rejection")
	private RfiForTicketDTO amlForTicketDTO;

	// for internal use
	@JsonIgnore
	private String agentId;

	@JsonIgnore
	private AgentDetail agentDetail;

	@JsonIgnore
	private Ticket ticket;
	@JsonIgnore
	private AgentLevelData agentLevelData;
	private String externalReferenceId;
	private String orgId;
	private BORequestType moduleName;
	private String ticketData;

}
