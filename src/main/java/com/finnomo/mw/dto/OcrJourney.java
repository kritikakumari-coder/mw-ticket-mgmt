package com.finnomo.mw.dto;

import com.finnomo.mw.enums.OcrAction;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OcrJourney {

    private String mobile;
	private OcrAction action;
	private String kycRejectionReason;

}
