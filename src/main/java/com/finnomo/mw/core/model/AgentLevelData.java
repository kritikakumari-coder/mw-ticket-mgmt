package com.finnomo.mw.core.model;

import java.sql.Timestamp;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.enums.BORequestType;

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
public class AgentLevelData {

	private Long agentLevelId;
	private Long customerId;
	private BORequestType module;
	private String recordId;
	private String l1AgentId;
	private String l1AgentName;
	private String l1ApproveReason;
	private String l1ApproveComment;
	private String l1ApproveStatus;
	private String l2ApproveStatus;
	private String l2AgentId;
	private String l2AgentName;
	private String l2ApproveReason;
	private String l2ApproveComment;
	private Timestamp l2ApproveDateTime;
	private Timestamp l1ApproveDateTime;
	private Timestamp creationDateTime;
	private Timestamp updateTimestamp;

	public void setL1Fields(AgentActionDto agentActionDto) {
		this.l1AgentId = agentActionDto.getAgentId();
		this.l1ApproveComment = agentActionDto.getApproveComment();
		this.l1ApproveReason = agentActionDto.getApproveReason();
		this.l1ApproveStatus = agentActionDto.getApproveStatus().name();
		this.l1ApproveDateTime = new Timestamp(System.currentTimeMillis());
		if (agentActionDto.getAgentDetail() != null)
			this.l1AgentName = agentActionDto.getAgentDetail().getAgentName();
	}

	public void setL2Fields(AgentActionDto agentActionDto) {
		this.l2AgentId = agentActionDto.getAgentId();
		this.l2ApproveComment = agentActionDto.getApproveComment();
		this.l2ApproveReason = agentActionDto.getApproveReason();
		this.l2ApproveStatus = agentActionDto.getApproveStatus().name();
		this.l2ApproveDateTime = new Timestamp(System.currentTimeMillis());
		if (agentActionDto.getAgentDetail() != null)
			this.l2AgentName = agentActionDto.getAgentDetail().getAgentName();
	}

	public void setAutoL2Fields(AgentActionDto agentActionDto) {
		this.l2AgentId = agentActionDto.getAgentId();
		String status = "";
		if (ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus()))
			status = ApplicationConstants.SYSTEM_REJECTED;
		else
			status = ApplicationConstants.SYSTEM_APPROVED;
		this.l2ApproveComment = status;
		this.l2ApproveReason = status;
		this.l2ApproveStatus = agentActionDto.getApproveStatus().name();
		this.l2ApproveDateTime = new Timestamp(System.currentTimeMillis());
		if (agentActionDto.getAgentDetail() != null)
			this.l2AgentName = agentActionDto.getAgentDetail().getAgentName();
	}

}
