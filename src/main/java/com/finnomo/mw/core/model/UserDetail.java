package com.finnomo.mw.core.model;

import java.io.Serializable;
import java.sql.Timestamp;

import com.finnomo.mw.core.model.CustomerProfile.UserSubType;
import com.finnomo.mw.core.model.CustomerProfile.UserType;

import lombok.Getter;
import lombok.Setter;

/**
 * @author sagar.kalra
 */
@Getter
@Setter
public class UserDetail implements Serializable {

	public enum UserDetailType {
		SELF_USER, AGENT_USER, POS_USER
	}

	private static final long serialVersionUID = 5135790550161803612L;

	private Long userDetailId;
	private String email;
	private String mobile;
	private Timestamp createdOn;
	private Timestamp updateTimestamp;
	private String referenceId;
	private String username;
	private UserDetailType loginType;
	private UserType userType;
	private UserSubType userSubType;
	private Long customerId;
	private Boolean isDeleted;

}
