package com.finnomo.mw.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.finnomo.mw.core.model.AgentLevelData.BORequestType;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.enums.Channel;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class DelinkRequestDTO {

	@NotNull(message = "residentId can not be null")
	private String residentId;
	private String mobile;
	private Long agentLevelDataId;
	@NotEmpty
	@NotBlank
	@NotNull
	private String approveReason;

	@NotNull
	private ApprovalStatus approveStatus;

	@NotEmpty
	@NotBlank
	@NotNull
	private String approveComment;

	@NotNull
	private BORequestType requestType;
	
	private Channel channel;
}
