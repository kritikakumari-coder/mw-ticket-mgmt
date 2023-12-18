package com.finnomo.mw.dto;

import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor	
@NoArgsConstructor
@Builder
@ToString
public class ReleaseRequestDTO {
	private String externalReferenceId;
	private String orgId;
	private ApprovalStatus status;
}
