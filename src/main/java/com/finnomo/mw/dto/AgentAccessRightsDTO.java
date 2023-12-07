package com.finnomo.mw.dto;

import java.sql.Timestamp;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AgentAccessRightsDTO {
	@JsonProperty(value = "ID")
	private Long id;
	
	@JsonProperty(value = "parentModule")
	private String parentModule;
	
	@JsonProperty(value = "module")
	private String module;
	
	@JsonProperty(value = "isAllowed")
	private Boolean isAllowed;
	
	@JsonProperty(value = "makerChecker")
	private String makerChecker;

	@JsonProperty(value = "userId")
	private Long userId;
	
	@JsonProperty(value = "updatedTimestamp")
	private Timestamp updatedTimestamp;

	@JsonProperty(value = "createdTimestamp")
	private Timestamp createdTimestamp;

}
