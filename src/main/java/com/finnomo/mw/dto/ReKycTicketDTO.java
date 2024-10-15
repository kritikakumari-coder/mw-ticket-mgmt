package com.finnomo.mw.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReKycTicketDTO {

	private Long cusomerId;
	List<String> rekycImages;
	String idExpiry;
	String visaExpiry;
	
}
