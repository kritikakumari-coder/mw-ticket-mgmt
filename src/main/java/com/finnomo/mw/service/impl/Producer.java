package com.finnomo.mw.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finnomo.mw.dto.QueueDTO;
import com.finnomo.mw.dto.QueueDTO.NotificationChannels;

/**
 * @author sagar.kalra
 */

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class Producer {

	@Value("${topic.name.producer}")
	private String topicName;

	@Autowired
	private KafkaTemplate<String, String> kafkaTemplate;

	public void sendMsgToTopic(QueueDTO queueRecord) {
		ObjectMapper objectMapper = new ObjectMapper();
		log.info("sending notification, Queue record: {}", queueRecord);
		try {
			kafkaTemplate.send(topicName, objectMapper.writeValueAsString(queueRecord));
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
}