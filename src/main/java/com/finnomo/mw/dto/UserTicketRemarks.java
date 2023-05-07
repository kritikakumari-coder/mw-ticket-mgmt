package com.finnomo.mw.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * The Class UserTicketRemarksEntity.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(value = Include.NON_NULL)
public class UserTicketRemarks {

	/** The l1 remarks. */
	private RemarksDTO l1Remarks;

	/** The l2 remarks. */
	private RemarksDTO l2Remarks;

	private List<RemarksDTO> remarks;

	
}
