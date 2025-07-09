package com.finnomo.mw.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@Setter
@Getter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PartnerSettlementRateDTO {
	
	private List<IMTVendorUsdRateDTO> usdRateDTO;

	private String ticketId;

	private String agentLevelDataId;
}
