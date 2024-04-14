package com.finnomo.mw.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@JsonInclude(Include.NON_NULL)
public class RegulatoryResponseDTO {

	private String regulatoryRejectCode;
	
	private String regulatoryRejectReason;
	
	private String referanceId;
	
	private String registrationCode;
	
	private String messageId;
}
