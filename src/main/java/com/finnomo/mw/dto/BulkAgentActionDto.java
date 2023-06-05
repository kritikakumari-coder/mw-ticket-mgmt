package com.finnomo.mw.dto;

import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;

import com.finnomo.mw.core.model.OrgSubKYC.OrgSubKYCTypes;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class BulkAgentActionDto {

	@NotBlank
	@Schema(description = "This is approve reason field")
	private String approveReason;
	@NotBlank
	@Schema(description = "This is approve status field")
	private ApprovalStatus approveStatus;
	@NotBlank
	@Schema(description = "This is approve comment field")
	private String approveComment;

	@NotEmpty
	@Schema(description = "This is ticket Ids field")
	private List<Long> ticketIds;
	
	@Schema(description = "This is failed org sub types field in org kyc rejection")
	private List<OrgSubKYCTypes> failedOrgSubTypes;

	public AgentActionDto getAgentActionDto() {
		return AgentActionDto.builder().approveComment(this.approveComment).approveReason(this.approveReason)
				.approveStatus(this.approveStatus).failedOrgSubTypes(this.failedOrgSubTypes).build();
	}

}
