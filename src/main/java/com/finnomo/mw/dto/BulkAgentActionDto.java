package com.finnomo.mw.dto;

import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;

import com.finnomo.mw.core.model.OrgSubKYC.OrgSubKYCTypes;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;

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
	private String approveReason;
	@NotBlank
	private ApprovalStatus approveStatus;
	@NotBlank
	private String approveComment;

	@NotEmpty
	private List<Long> ticketIds;

	private List<OrgSubKYCTypes> failedOrgSubTypes;

	public AgentActionDto getAgentActionDto() {
		return AgentActionDto.builder().approveComment(this.approveComment).approveReason(this.approveReason)
				.approveStatus(this.approveStatus).failedOrgSubTypes(this.failedOrgSubTypes).build();
	}

}
