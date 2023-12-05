package com.finnomo.mw.dto;

import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class CompleteManualAdjReqDTO {
	private String txnType;
	private String txnRequestId;
	private ApprovalStatus ticketStatus;
}
