package com.finnomo.mw.dto;

import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * @author sagar.kalra
 */

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QueueDTO {

	public enum NotificationChannels {
		EMAIL, MESSAGE, INAPP
	}

	private Long customerId;
	private Long agentId;

	private String txnId;
	private String txnType;
	private String lang;
	private Long requestId;

	private String codeConstant;

	private String actionType;

	private NotificationChannels notificationChannel;

	private Map<String, Object> additionalFields;

	private byte[] emailAttachment;
	private String notificationType;
	
	private String email;

}
