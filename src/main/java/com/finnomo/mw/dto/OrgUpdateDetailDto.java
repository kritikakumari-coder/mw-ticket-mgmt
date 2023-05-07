package com.finnomo.mw.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.finnomo.mw.core.model.Address;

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
@Builder
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrgUpdateDetailDto {

	private OrgUpdateRequestDto updateDetails;
	private Address addressOfEst;
	private Address addressOfHq;
}
