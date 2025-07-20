	package com.finnomo.mw.core.model;

import java.sql.Timestamp;

import com.finnomo.mw.core.enums.WpsConsentStatus;
import com.finnomo.mw.core.model.RolesAccessMapping.TicketStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author shiv1.pandey
 *
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class WpsConsent {

	private Long id;

	private Long customerId;

	private String mobile;

	private String updatedBy;

	private WpsConsentStatus status;

	private String referanceId;

	private Timestamp lastUpdatedDateTime;
	
	private Long employerOrgId;
	
	private Long ticketId;
	
	private TicketStatus ticketStatus;
	
	private String deviceId;
	
	private String idNumber;
	
}

