package com.finnomo.mw.dto;

import java.util.List;

import com.finnomo.mw.core.model.CustomerProfile.UserSubType;
import com.finnomo.mw.core.model.CustomerProfile.UserType;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class ResetPasscodeDTO {
	private String mobile;

	private String nationality = "ALL";

	private UserType userType;

	private UserSubType userSubType;

	private String oldPassword;

	private String newPassword;

	private String comment;

	private String reason;

	private ApprovalStatus approveStatus;

	private String ticketId;

	@Schema(description = "This is List of image Ids field")
	private List<String> imageIds;
}