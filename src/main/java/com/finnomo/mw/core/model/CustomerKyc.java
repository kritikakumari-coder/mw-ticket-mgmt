package com.finnomo.mw.core.model;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

import com.finnomo.mw.core.model.CustomerProfile.UserType;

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
public class CustomerKyc implements Serializable {

	public enum KycType {
		MINI, FULL
	}

	public enum KycStatus {
		SUCCESS, PENDING, FAILURE, REJECTED, INITIATED, APPROVED;
	}

	private static final long serialVersionUID = -2873977301261638919L;

	private Long kycDetailsId;
	private Long customerId;
	private KycType kycType;
	private KycStatus kycStatus;
	private String kycTicketId;
	private String referanceId;
	private Boolean isEnabled;
	private Timestamp creationDateTime;
	private Timestamp updateTimestamp;
	private String ticketType;
	private String residentId;
	private Date ridExpiryDate;
	private boolean isDeleted;
	private UserType userType;
}
