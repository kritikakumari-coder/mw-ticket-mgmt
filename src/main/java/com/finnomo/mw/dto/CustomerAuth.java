package com.finnomo.mw.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Builder(toBuilder = true)
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class CustomerAuth implements Serializable {

	private static final long serialVersionUID = -5846624721082521489L;

	public enum UsernameDetail {
		EMAIL, MOBILE;
	}

	private Long customerAuthId;
	private Long userDetailId;
	private Long customerId;
	private String username;
	private String password;
	private UsernameDetail recentlyUsedUsername;
	private Boolean isEnabled;
	private Timestamp customerLastLoginDateTime;
	private Timestamp updateTimestamp;
	private Timestamp createdOn;
	private Integer failedAttemptCounter;
	private Timestamp tempLockTimeStamp;
	private Integer tempLockCounter;
	private Timestamp permanentLockTimeStamp;
	private String accountLockType;
	private String passcodeType;
	private String registrationMode;
	private Boolean isBiometricEnabled;
	private Timestamp fisrtLoginDatetime;
	private Boolean isPasswordTemporary;
	private boolean isDeleted;
	private String customerDeviceId;
	private String ipAddress;
}
