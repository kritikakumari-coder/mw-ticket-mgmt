package com.finnomo.mw.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.dto.AMLRequestDTO;
import com.finnomo.mw.utility.Utility;

import lombok.extern.slf4j.Slf4j;

/**
 * @author sagar.kalra
 */

@Service
@Slf4j
public class AmlService {

	@Autowired
	private KafkaTemplate<String, String> kafkaTemplate;

	@Autowired
	Utility utility;

	@Value("${topic.trigger.aml.check}")
	private String topicAmlCheck;

	private final String className = this.getClass().getSimpleName();

	@Async
	public void sendAmlRequest(AMLRequestDTO amlRequestDTO) {
		try {
			ObjectMapper objectMapper = new ObjectMapper();

			log.info(className + " : Calling AML Check service");
			Message<String> kafkaMessage = MessageBuilder
                        .withPayload(objectMapper.writeValueAsString(amlRequestDTO))
                        .setHeader(KafkaHeaders.TOPIC, topicAmlCheck)
                        .setHeader(ApplicationConstants.CORRELATION_ID_FOR_LOGGING, 
                                utility.getCorrelationIdForNextCall(ApplicationConstants.MICROSERVICE_NAME))
                        .build();
			kafkaTemplate.send(kafkaMessage);
			log.info(className + " : Calling AML Check service done");
		} catch (JsonProcessingException e) {
			log.info(className + " : Exception in regulatoryChecks: {}", e.getMessage());
		}

	}

}