package com.finnomo.mw.service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.dto.QueueDTO;
import com.finnomo.mw.dto.QueueDTO.NotificationChannels;
import com.finnomo.mw.enums.NotificationType;
import com.finnomo.mw.service.impl.Producer;

@Service
public class NotificationService {
	@Autowired
	private Producer producer;

	public void sendInAppNotification(Long customerId, String actionType, Map<String, Object> map, String txnType) {
		QueueDTO queueDTO = QueueDTO.builder().additionalFields(map).customerId(customerId)
				.notificationType(NotificationType.INAPP.name()).actionType(actionType)
				.notificationChannel(NotificationChannels.INAPP).txnType(txnType).build();
		producer.sendMsgToTopic(queueDTO);
	}

	public void sendInAppNotificationToAgent(Long agentId, String actionType, Map<String, Object> map, String txnType) {
		QueueDTO queueDTO = QueueDTO.builder().additionalFields(map).agentId(agentId)
				.notificationType(NotificationType.INAPP.name()).actionType(actionType)
				.notificationChannel(NotificationChannels.INAPP).txnType(txnType).build();
		producer.sendMsgToTopic(queueDTO);
	}

	public void sendEmailAndSmsToCustomer(Long customerId, String code, Map<String, Object> map) {
		QueueDTO queueDTO = QueueDTO.builder().additionalFields(map).customerId(customerId).codeConstant(code).build();
		producer.sendEmailAndSmsToTopic(queueDTO);

	}

	public void sendEmailAndSmsToAgent(Long agentId, String code, Map<String, Object> map) {
		QueueDTO queueDTO = QueueDTO.builder().additionalFields(map).agentId(agentId).codeConstant(code).build();
		producer.sendEmailAndSmsToTopic(queueDTO);

	}

	public void sendTransactionNotification(String transactionId, Long customerId, String engagementConstant,
			Map<String, Object> paramsMap) {
		QueueDTO notificationDTO = QueueDTO.builder().customerId(customerId).txnId(transactionId)
				.additionalFields(paramsMap).codeConstant(engagementConstant).build();
		producer.sendEmailAndSmsToTopic(notificationDTO);
	}

	public void sendSms(String transactionId, Long customerId, String engagementConstant,
			Map<String, Object> paramsMap) {
		QueueDTO notificationDTO = QueueDTO.builder().customerId(customerId).txnId(transactionId)
				.additionalFields(paramsMap).codeConstant(engagementConstant)
				.notificationChannel(NotificationChannels.MESSAGE).build();
		producer.sendMsgToTopic(notificationDTO);
	}

}
