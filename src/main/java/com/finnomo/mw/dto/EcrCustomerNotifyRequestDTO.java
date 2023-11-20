package com.finnomo.mw.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EcrCustomerNotifyRequestDTO {

	private EcrNotifyRequestDTO notifyRequestDTO;
	private String status;
	private Long requestId;
}
