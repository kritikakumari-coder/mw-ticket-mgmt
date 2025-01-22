/**
 * 
 */
package com.finnomo.mw.dto;

import com.finnomo.mw.enums.TicketStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * @author shiv1.pandey
 *
 */
@Getter
@Setter
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class OrgAccessFunctionalities {

	private Boolean cashIn;
	private Boolean cashOut;
	private Boolean organizationRegistration;
	private Boolean customerRegistration;
	private Boolean digitalCapabilities;
	private TicketStatus ticketStatus;
	private Boolean fundTransferBoCapabilities;
	private Boolean fundTransferApiCapabilities;
}
