package com.finnomo.mw.model;

/**
 * @author sagar.kalra
 */

import java.sql.Timestamp;

import com.finnomo.mw.enums.ActionType;
import com.finnomo.mw.enums.NotificationChannel;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MWRequestResponseLogger {


	private Long id;
	private String requestId;
	private String serviceType;
	private Long customerId;
	private Long agentId;
	private Timestamp requestDateTime;
	private Timestamp responseDateTime;
	private ActionType apiType;
	private String apiURL;
	private String requestBody;
	private String responseBody;
	private String responseCode;
	private String responseMessage;
	Timestamp updateTimestamp;
	private String channel;
	private String messageId;
	private String responseId;
	private String responseType;
	private String originalMessageId;
	private String originalMessageType;
	private Boolean isSuccess;
	private Long failedAttempts;
	private Boolean isPermanentlyRejected;
	private String attachmentResourcesPath;
	private String emailSubject;
	private NotificationChannel notificationChannel;
	private String notificationTo;
	private String emailFrom;
	private String clientId;
	private String participantId;
	private String requestType;
	private String txnId;
	private String deviceIdentifier;
	private String requestIp;
	private String corelationId;

}
