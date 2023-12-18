package com.finnomo.mw.dto;

import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.WpsConsent;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class NotifyConsentDTO {

	CustomerProfile customerProfile;
	WpsConsent wpsConsent;
	Long requestId;
}
