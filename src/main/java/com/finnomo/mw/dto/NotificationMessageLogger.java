package com.finnomo.mw.dto;

import java.sql.Timestamp;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NotificationMessageLogger {

	private Long nmId;

	private String customerId;

	private String mobile;

	private String deviceToken;

	private String title;

	private String message;

	private String type;

	private String status;

	Timestamp creationOn;

	Timestamp updateTimestamp;

	private String txnType;

	private String campain;

	private Boolean isActive;

	private Boolean isSeen;

	private String lang;

}