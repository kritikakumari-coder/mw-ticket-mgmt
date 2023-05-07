package com.finnomo.mw.mw.model;

import java.sql.Timestamp;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AgentAccessRights {

	
	private Long id;

	
	private boolean isAllowed;

	
	private String makerChecker;

	
	private String module;

	
	private String parentModule;

	
	private String userId;

	
	private Timestamp updatedTimestamp;

	
	private Timestamp createdTimestamp;
}
