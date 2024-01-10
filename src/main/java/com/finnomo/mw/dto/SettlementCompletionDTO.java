package com.finnomo.mw.dto;

import com.finnomo.mw.core.model.CommissionSettlementHistory;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.enums.TicketStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SettlementCompletionDTO {

	private Long ticketId;
	private ApprovalStatus approvalStatus;
	private String l2AgentId;
	private String l2AgentName;
	private CommissionSettlementHistory settlementHistory;
}
