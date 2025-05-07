package com.finnomo.mw.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IMTVendorUsdRateDTO {
	private String vendorCode;
	private Double buyingRate;
	private Double sellingRate;
}