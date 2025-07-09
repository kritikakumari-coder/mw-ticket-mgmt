package com.finnomo.mw.core.model;

import java.sql.Timestamp;

import com.finnomo.mw.core.model.CustomerProfile.UserType;
import com.finnomo.mw.enums.Channel;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Type;

import javax.persistence.Column;

/**
 * @author sagar.kalra
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RolesAccessMapping {

	public enum TicketStatus {
		PENDING, SUCCESS, FAILED, CLOSED, APPROVED, REJECTED;
	}

	private Long id;
	private Long organizationCode;
	private Boolean isActive;
	private Long agentId;
	private Long ticketId;
	private TicketStatus ticketStatus;
	private Boolean cashIn;
	private Boolean cashOut;
	private Boolean organizationRegistration;
	private Boolean customerRegistration;
	private Timestamp creationDateTime;
	private Timestamp updatedDateTime;

	private UserType userType;

	private Channel channel;

	private Boolean isAppLoginEnabled;

	private String orgSubType;

	private String merchantSubType;

	private String roles;

	private Boolean isAllowed;

	private Boolean cashInPOS;

	private Boolean utilityPayment;

	private Boolean customerPaymentPOS;

	private Boolean fundTransferCapabilitiesBO;

	private Boolean fundTransferCapabilitiesAPI;

	private Boolean internationalRemittance;

}
