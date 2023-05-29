package com.finnomo.mw.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.finnomo.mw.dto.AMLRequestDTO;

import lombok.extern.slf4j.Slf4j;

/**
 * @author sagar.kalra
 */

@Service
@Slf4j
public class AmlService {

	@Autowired
	private KafkaTemplate<String, String> kafkaTemplate;

	@Value("${topic.trigger.aml.check}")
	private String topicAmlCheck;

	private final String className = this.getClass().getSimpleName();

	@Async
	public void sendAmlRequest(AMLRequestDTO amlRequestDTO) {
		try {
			ObjectMapper objectMapper = new ObjectMapper();

			log.info(className + " : Calling AML Check service");
			kafkaTemplate.send(topicAmlCheck, objectMapper.writeValueAsString(amlRequestDTO));
			log.info(className + " : Calling AML Check service done");
		} catch (JsonProcessingException e) {
			log.info(className + " : Exception in regulatoryChecks: {}", e.getMessage());
		}

	}

}