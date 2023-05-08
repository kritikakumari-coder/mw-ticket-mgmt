package com.finnomo.mw.core.model;

import java.sql.Timestamp;

import com.finnomo.mw.dto.AgentActionDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AgentLevelData {

	public enum BORequestType {

		ACCTXNNOTIFICATION, UPD_TXN_STS, UPD_ACCT_STS, UPD_TXN_ACT_STS, UPD_FRD_STS, UPD_PERM_BLACKLIST, CLAIM_ACCT,
		CHANGE_KYC, UPDATE_KYC, RESUBMIT_KYC, EXTEND_KYC, AML_TICKET, QCB_TECH_TICKET, QUESTION_ANSWER, CLAIM_ACCOUNT,
		AML_PENDING, PERIODIC_REJECTED_TRANSFER, STORE_REGISTRATION, UPDATE_ORG_KYC, RESUBMIT_ORG_KYC,
		UPDATE_ORG_DETAIL, UPDATE_ORG_BANK_ACCOUNT, RESUBMIT_REJECTED_ORG_KYC, STORE_REGISTRATION_BO_AGENT,
		ORG_REGISTRATION_BO_AGENT, TERMINAL_REGISTRATION_BO_AGENT, ADD_MONEY_QCB_FAILED_CUSTOMER,
		MERCHANT_FUNCTIONALITY, REGISTRATION, REGISTRATION_BO, DEREGISTRATION, MERCHANT_UPGRADE, FRAUD_LOCK;

		public String getAgentModule() {
			switch (this) {
			case RESUBMIT_KYC:
				return "re_submit_kyc";
			case UPDATE_KYC:
				return "update_kyc";
			case REGISTRATION:
			case REGISTRATION_BO:
				return "registration";
			case RESUBMIT_ORG_KYC:
				return "org_resubmit_kyc";
			case DEREGISTRATION:
				return "deregistration_reason_management";
			case UPDATE_ORG_DETAIL:
			case UPDATE_ORG_BANK_ACCOUNT:
			case MERCHANT_FUNCTIONALITY:
				return "org_update_profile";
			case FRAUD_LOCK:
				return "change_account_status";
			case CLAIM_ACCOUNT:
				return "claim_account";
			case QUESTION_ANSWER:
				return "delink_account";
			default:
				return null;
			}
		}
	}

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
	}

	public void setL2Fields(AgentActionDto agentActionDto) {
		this.l2AgentId = agentActionDto.getAgentId();
		this.l2ApproveComment = agentActionDto.getApproveComment();
		this.l2ApproveReason = agentActionDto.getApproveReason();
		this.l2ApproveStatus = agentActionDto.getApproveStatus().name();
		this.l2ApproveDateTime = new Timestamp(System.currentTimeMillis());
	}

}
