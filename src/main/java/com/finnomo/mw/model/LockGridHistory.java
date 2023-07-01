package com.finnomo.mw.model;

import java.io.Serializable;
import java.sql.Timestamp;

import com.finnomo.mw.enums.LockEventType;
import com.finnomo.mw.model.LockingGrid.AMLLock;
import com.finnomo.mw.model.LockingGrid.KYCLock;
import com.finnomo.mw.model.LockingGrid.ProfileLock;
import com.finnomo.mw.model.LockingGrid.TransactionLock;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class LockGridHistory implements Serializable {

	private static final long serialVersionUID = 3282907588229859469L;
	private Long lockingGridHistId;
	private String mobileNumber;
	private Long customerId;
	private LockEventType lockEventType;
	private ProfileLock profileLock;
	private TransactionLock txnLock;
	private KYCLock kycLock;
	private AMLLock amlLock;
	private Timestamp updateTimestamp;
	private Timestamp creationTimestamp;
}
