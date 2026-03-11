package com.finnomo.mw.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.dto.NotifyConsentDTO;
import com.finnomo.mw.dto.QueueDTO;
import com.finnomo.mw.dto.QueueDTO.NotificationChannels;
import com.finnomo.mw.utility.Utility;

/**
 * @author sagar.kalra
 */

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class Producer {

	@Value("${topic.name.producer}")
	private String topicName;
	@Value("${topic.trigger.notify.consent.update}")
	private String topicNotifyConsent;

	@Autowired
	Utility utility;

	@Autowired
	private KafkaTemplate<String, String> kafkaTemplate;

	public void sendMsgToTopic(QueueDTO queueRecord) {
		ObjectMapper objectMapper = new ObjectMapper();
		log.info("sending notification, Queue record: {}", queueRecord);
		try {
			Message<String> kafkaMessage = MessageBuilder
					.withPayload(objectMapper.writeValueAsString(queueRecord))
					.setHeader(KafkaHeaders.TOPIC, topicName)
					.setHeader(ApplicationConstants.CORRELATION_ID_FOR_LOGGING,
							utility.getCorrelationIdForNextCall(ApplicationConstants.MICROSERVICE_NAME))
					.build();
			kafkaTemplate.send(kafkaMessage);
		} catch (Exception e) {
			log.error("Error occurred in producer -> {}", e.getLocalizedMessage());
		}
	}

	public void sendMsgToNotifyConsent(NotifyConsentDTO notifyDto) {
		ObjectMapper objectMapper = new ObjectMapper();
		log.info("sending notification, Queue record: {}", notifyDto);
		try {
			Message<String> kafkaMessage = MessageBuilder
					.withPayload(objectMapper.writeValueAsString(notifyDto))
					.setHeader(KafkaHeaders.TOPIC, topicNotifyConsent)
					.setHeader(ApplicationConstants.CORRELATION_ID_FOR_LOGGING,
							utility.getCorrelationIdForNextCall(ApplicationConstants.MICROSERVICE_NAME))
					.build();
			kafkaTemplate.send(kafkaMessage);
		} catch (Exception e) {
			log.error("Error occurred in producer -> {}", e.getLocalizedMessage());
		}
	}

	@Async
	public void sendEmailAndSmsToTopic(QueueDTO queueRecord) {
		queueRecord.setNotificationChannel(NotificationChannels.EMAIL);
		sendMsgToTopic(queueRecord);

		queueRecord.setNotificationChannel(NotificationChannels.MESSAGE);
		sendMsgToTopic(queueRecord);
	}

	@Async
	public void notifyCustomerUpdate(NotifyConsentDTO notifyDto) {
		sendMsgToNotifyConsent(notifyDto);
	}

	public void sendEmailSmsInApp(QueueDTO notificationDTO) {
		log.info("Inside sendEmailSmsInApp with notificationDTO: {}", notificationDTO);

		notificationDTO.setNotificationChannel(QueueDTO.NotificationChannels.EMAIL);
		sendMsgToTopic(notificationDTO);

		notificationDTO.setNotificationChannel(QueueDTO.NotificationChannels.MESSAGE);
		sendMsgToTopic(notificationDTO);

		notificationDTO.setNotificationChannel(QueueDTO.NotificationChannels.INAPP);
		notificationDTO.setNotificationType(QueueDTO.NotificationChannels.INAPP.name());
		sendMsgToTopic(notificationDTO);
	}

}