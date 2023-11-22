	package com.finnomo.mw.core.model;

import com.finnomo.mw.core.enums.WpsConsentStatus;
import com.finnomo.mw.core.model.RolesAccessMapping.TicketStatus;
import com.google.protobuf.Timestamp;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WpsConsent {
	private Long id;

	private Long customerId;

	private String mobile;

	private String removedBy;

	private WpsConsentStatus status;

	private String referanceId;

	private Timestamp lastUpdatedDateTime;
	
	private Long employerOrgId;
	
	private Long ticketId;
	
	private TicketStatus ticketStatus;
	
	private String deviceId;
	
	private String idNumber;
}
