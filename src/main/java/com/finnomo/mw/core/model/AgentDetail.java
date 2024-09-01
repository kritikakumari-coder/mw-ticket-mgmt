package com.finnomo.mw.core.model;

import java.sql.Timestamp;

import com.finnomo.mw.core.model.CustomerProfile.UserSubType;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * @author sagar.kalra
 */

@Getter
@Setter
@ToString
public class AgentDetail {

	public enum AgentLevel {
		L0, L1, L2, BOTH;
	}

	private Long agentDetailId;
	private String agentCode;
	private String agentName;
	private AgentLevel agentLevel;
	private Long customerId;
	private String email;
	private String mobile;
	private String organizationId;
	private String storeId;
	private String agentRole;
	private UserSubType userSubType;
	private Timestamp createdOn;
	private Timestamp updateTimestamp;
	private String additionalName;
	private Boolean isDeleted;
	private String createdBy;
	private Boolean isAdmin;

}