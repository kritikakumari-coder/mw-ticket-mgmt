package com.finnomo.mw.dto;

import javax.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class OffUsFileTicketActionRequestDTO {
	
	@NotNull(message = "sessionId cannot be null")
	private Long sessionId;
}
