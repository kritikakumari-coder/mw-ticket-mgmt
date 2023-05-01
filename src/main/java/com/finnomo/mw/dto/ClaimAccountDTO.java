package com.finnomo.mw.dto;

import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.finnomo.mw.core.model.AgentLevelData.BORequestType;
import com.finnomo.mw.core.model.CustomerProfile.UserSubType;
import com.finnomo.mw.core.model.CustomerProfile.UserType;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.IdDetail.ResidentIdType;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@NoArgsConstructor
@ToString
public class ClaimAccountDTO {

	private ResidentIdType ridType;

	@NotNull
	@NotBlank
	@NotEmpty
	private String rid;

	@NotNull
	@NotBlank
	@NotEmpty
	private String updateMobileNo;
	private String mobile;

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

	private List<String> imageIds;

	private UserType userType;
	private UserSubType userSubType;

}