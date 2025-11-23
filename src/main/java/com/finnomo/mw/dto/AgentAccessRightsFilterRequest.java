package com.finnomo.mw.dto;

import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Request DTO for filtering AgentAccessRights with AgentDetail join
 */
@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AgentAccessRightsFilterRequest {
	
	@JsonProperty(value = "module")
	@NotBlank(message = "Module cannot be blank")
	private String module;
	
	@JsonProperty(value = "makerCheckerList")
	@NotNull(message = "Maker checker list cannot be null")
	private List<String> makerCheckerList;
	
	@JsonProperty(value = "isDeleted")
	@Builder.Default
	private Boolean isDeleted = false; // Default to false to fetch non-deleted agent records
}

