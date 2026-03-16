package com.finnomo.mw.service;

import java.io.StringWriter;
import java.net.URI;
import java.sql.Timestamp;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.slf4j.MDC;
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
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.TransactionHistory;
import com.finnomo.mw.core.repo.CustomerProfileRepository;
import com.finnomo.mw.dto.QueueDTO;
import com.finnomo.mw.dto.QueueDTO.NotificationChannels;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.enums.NotificationType;
import com.finnomo.mw.service.impl.Producer;
import com.finnomo.mw.utility.DateUtility;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.WebClientUtility;

import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateExceptionHandler;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class NotificationService {
	@Autowired
	private Producer producer;
	@Autowired
	private CustomerProfileRepository customerProfileRepository;
	@Autowired
	private ObjectMapper objectMapper;
	@Autowired
	private WebClientUtility webClient;
	@Autowired
	private KafkaTemplate<String, String> kafkaTemplate;
	@Value("${transition.event.consumer}")
    private String transitionEventConsumer;
	@Value("${mw.notification.url1}")
    private String notificationServiceUrl;
	@Autowired
	private Utility utility;
	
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

	public void pushTransitionEvent(Long eventId, CustomerProfile customerProfile, TransactionHistory transactionHistory, Long customerId, Map<String, String> dataMap) {
		if (customerProfile == null && customerId != null) {
			customerProfile = customerProfileRepository.findByCustomerId(customerId);
		}

		Map<String, Object> dataModel = new HashMap<>();
		if (customerProfile != null) {
			dataModel.put("c", customerProfile);
		}
		if (transactionHistory != null) {
			dataModel.put("t", transactionHistory);
		}
		if (dataMap != null) {
			dataModel.put("o", dataMap);
		}
		pushTransitionEventInternal(eventId, customerProfile, dataModel);
	}

	private void pushTransitionEventInternal(Long eventId, CustomerProfile customerProfile, Map<String, Object> dataModel) {
	
		try {
			// Get transaction event attributes using WebClient
			log.info("pushing transition event for eventId: {} with dataModel: {} and customer profile: {}", eventId, dataModel, customerProfile);
			Map<String, String> eventAttributes = getTransactionEventAttributes(eventId);
			if (eventAttributes == null) {
				log.info("No event attributes found for eventId: {}", eventId);
				return;
			}
			
			String eventAttributesString = getEventAttributes(eventAttributes.get("eventAttributes"), dataModel);
			if (StringUtils.isBlank(eventAttributesString)) {
				log.info("No event attributes string found for eventId: {}", eventId);
				return;
			}

			// Build event data with all TransitionElement parameters
            // Build event data with all TransitionElement parameters
            Map<String, Object> eventData = new HashMap<>();
            eventData.put("transitionType", eventId == 0 ? "customer" : "event");
			eventData.put("customerId", customerProfile != null ? customerProfile.getCustomerId() : null);
			eventData.put("deviceId", customerProfile!=null &&StringUtils.isNotEmpty(customerProfile.getCustomerTrustedDeviceid()) ? customerProfile.getCustomerTrustedDeviceid() : Utility.getDeviceId(Utility.getRequest()));
			eventData.put("action", eventAttributes.get("eventName"));
			eventData.put("attributes", eventAttributesString);
			eventData.put("platform", Utility.getRequest().getHeader(ApplicationConstants.DEVICE_TYPE));
			eventData.put("appVersion", Utility.getRequest().getHeader(ApplicationConstants.APP_VERSION));
			eventData.put("currentTime",
					DateUtility.getDateTimeFromPattern(new Date(), DateUtility.YYYY_MM_DD_T_HHMMSS));
			eventData.put("userTimezoneOffset", ApplicationConstants.MOENGAGE_USER_TIMEZONE_OFFSET);

			// Create Kafka message
			Message<String> kafkaMessage = MessageBuilder
					.withPayload(objectMapper.writeValueAsString(eventData))
					.setHeader(KafkaHeaders.TOPIC, transitionEventConsumer)
					.setHeader(ApplicationConstants.CORRELATION_ID_FOR_LOGGING,
							utility.getCorrelationIdForNextCall("TICKETING" ))
					.build();

			kafkaTemplate.send(kafkaMessage);
			log.info("Transition event pushed successfully for eventId: {}", eventId);

		} catch (Exception e) {
			log.error("Error occurred in pushTransitionEvent -> {}", e.getLocalizedMessage());
		}
	}

	@SuppressWarnings("unchecked")
	private Map<String, String> getTransactionEventAttributes(Long eventId) {
		try {
			URI uri = new URI(notificationServiceUrl + "/findTransitionEventAttribute/" + eventId);
			log.info("Calling notification service to get event attributes for eventId: {}, uri: {}", eventId, uri);

			ResponseDTO responseDTO = webClient.callNotificationService(uri.toString());
			log.info("response from notification service : {}", responseDTO);
			if (responseDTO != null && responseDTO.getData() != null) {
				log.info("Successfully retrieved event attributes for eventId: {}", eventId);
				return (Map<String, String>) responseDTO.getData();
			} else {
				log.warn("No event attributes found for eventId: {}", eventId);
				return null;
			}

		} catch (Exception e) {
			log.error("Error getting transition event attributes for eventId: {} -> {}", eventId,
					ExceptionUtils.getStackTrace(e));
			return null;
		}
	}

	private String getEventAttributes(String templateString, Map<String, Object> dataModel) {
        try {
            Configuration cfg = new Configuration(Configuration.VERSION_2_3_30);
            cfg.setDefaultEncoding("UTF-8");
            cfg.setTemplateExceptionHandler(TemplateExceptionHandler.IGNORE_HANDLER);
    
            //Create a template from the string
            Template template = new Template("transactionTemplate", templateString, cfg);
    
            //Merge template with data model
            StringWriter out = new StringWriter();
            template.process(dataModel, out);
            
            return out.toString();

        } catch (Exception e) {
            log.error("Error getting event attributes for templateString: {} -> {}", templateString, e.getLocalizedMessage());
            return null;
        }
    }

	@Async
	public void pushDormancyEventToMoEngage(String correlationID, Long customerId, Timestamp dormancyDate,
			String status) {
		MDC.put(ApplicationConstants.CORRELATION_ID, correlationID);
		Map<String, Object> dataMap = new HashMap<>();
		dataMap.put("status", status);
		dataMap.put("dormancy_date", dormancyDate.toString());
		log.info("starting to push transition event for Account_Status_Update with customerId: {}, dataMap: {}",
				customerId, dataMap);
		CustomerProfile customerProfile = customerProfileRepository.findByCustomerId(customerId);
		pushTransitionEventInternal(ApplicationConstants.Account_Status_Update, customerProfile, dataMap);
		log.info("transition event pushed successfully for Account_Status_Update");
	}

}
